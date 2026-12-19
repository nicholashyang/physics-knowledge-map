package com.physicsmap.app.data.repository

import com.physicsmap.app.data.model.KnowledgeGraph
import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.StandardCopyOption.ATOMIC_MOVE
import java.nio.file.StandardCopyOption.REPLACE_EXISTING
import java.time.Instant

/** Both the persisted copy and a new download must meet the same invariants as the bundled graph. */
internal object GraphFiles {
    const val MAX_SIZE = 16L * 1024 * 1024

    fun validate(graph: KnowledgeGraph) {
        val nodes = graph.nodes.associateBy { it.id }
        val domains = graph.domains.associateBy { it.id }
        val modules = graph.modules.associateBy { it.id }
        val stats = graph.stats
        require(domains.size == 7 && domains.size == graph.domains.size && domains.size == stats.totalDomains &&
            modules.isNotEmpty() && modules.size == graph.modules.size && modules.size == stats.totalModules &&
            nodes.isNotEmpty() && nodes.size == graph.nodes.size && nodes.size == stats.totalNodes &&
            graph.bridges.size == stats.totalBridges && graph.bridges.isNotEmpty() &&
            graph.bridges.distinctBy { it.id }.size == graph.bridges.size &&
            nodes.values.count { it.tier == "core" } == stats.coreCount &&
            nodes.values.count { it.tier == "branch" } == stats.branchCount &&
            nodes.values.count { it.tier == "interface" } == stats.interfaceCount &&
            stats.coreCount + stats.branchCount + stats.interfaceCount == nodes.size
        ) { "图谱结构不完整或存在重复编号" }
        require(graph.version.isNotBlank() && runCatching { Instant.parse(graph.generatedAt) }.isSuccess) {
            "图谱版本或生成时间无效"
        }
        require(graph.domains.all { d -> d.moduleIds.isNotEmpty() && d.moduleIds.all { modules[it]?.domainId == d.id } } &&
            graph.modules.all { m ->
                domains[m.domainId]?.moduleIds?.contains(m.id) == true && m.nodeIds.isNotEmpty() &&
                    m.nodeIds.all { nodes[it]?.moduleId == m.id }
            } && graph.bridges.all { b -> b.nodeIds.isNotEmpty() && b.nodeIds.all(nodes::containsKey) }
        ) { "图谱包含无效的领域、模块或桥梁" }
        val pending = mutableMapOf<String, Int>()
        val queue = ArrayDeque<String>()
        for (n in graph.nodes) {
            val module = modules[n.moduleId]
            require(n.id.isNotBlank() && n.title.isNotBlank() && module?.domainId == n.domainId &&
                n.id in module.nodeIds && n.checkpoints.run { l2.isNotBlank() && l3.isNotBlank() && l4.isNotBlank() }
            ) { "图谱节点 ${n.id} 的内容或自测判据不完整" }
            require(n.prerequisites.distinct().size == n.prerequisites.size &&
                n.unlocks.distinct().size == n.unlocks.size &&
                n.prerequisites.all { nodes[it]?.unlocks?.contains(n.id) == true } &&
                n.unlocks.all { nodes[it]?.prerequisites?.contains(n.id) == true }
            ) { "图谱节点 ${n.id} 的依赖关系不一致" }
            pending[n.id] = n.prerequisites.size
            if (n.prerequisites.isEmpty()) queue.addLast(n.id)
        }
        while (queue.isNotEmpty()) {
            for (next in nodes.getValue(queue.removeFirst()).unlocks) {
                val remaining = pending.getValue(next) - 1
                pending[next] = remaining
                if (remaining == 0) queue.addLast(next)
            }
        }
        require(pending.values.all { it == 0 }) { "图谱的前置依赖存在循环" }
    }

    fun readCandidate(raw: String, current: KnowledgeGraph): KnowledgeGraph {
        val candidate = GraphParser.parse(raw)
        val timestamp = runCatching { Instant.parse(candidate.generatedAt) }.getOrNull()
        require(timestamp != null) { "图谱生成时间无效" }
        require(current.generatedAt.isBlank() || !timestamp.isBefore(Instant.parse(current.generatedAt))) {
            "远端图谱较旧，已保留本地版本"
        }
        validate(candidate)
        return candidate
    }

    fun replace(target: File, raw: String) {
        val temp = File.createTempFile("graph-", ".tmp", target.parentFile)
        try {
            temp.outputStream().use {
                it.write(raw.toByteArray(Charsets.UTF_8))
                it.fd.sync()
            }
            // Unlike File.renameTo, a failed move throws, leaving the previous graph active.
            Files.move(temp.toPath(), target.toPath(), ATOMIC_MOVE, REPLACE_EXISTING)
        } catch (e: IOException) {
            throw IOException("图谱保存失败，已保留原版本", e)
        } finally {
            temp.delete()
        }
    }
}
