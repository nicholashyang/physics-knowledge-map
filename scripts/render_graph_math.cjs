// Pre-render the bundled nodes with the same offline KaTeX used for synced content.
const fs = require('node:fs')
const path = require('node:path')
const assets = path.resolve(__dirname, '../android/app/src/main/assets')
const katex = require(path.join(assets, 'katex/katex.min.js'))
const graph = require(path.join(assets, 'knowledge_graph.json'))
const output = path.join(process.argv[2], 'node_math')
fs.mkdirSync(output, {recursive: true})

function escapeText(text) {
  return text.replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;')
}

let count = 0
function render(text, reference) {
  // Parse math before removing Markdown emphasis. Stars can be part of a formula.
  return text.split(/(\$\$[\s\S]+?\$\$|\$[^$]+\$|`[^`\n]+`|\*\*.+?\*\*)/g).map((part, i) => {
    if (i % 2 === 0) {
      if (part.includes('$')) throw new Error('Unpaired math delimiter')
      return escapeText(reference ? part.replaceAll('*', '') : part)
    }
    if (part.startsWith('`')) return '<code>' + escapeText(part.slice(1, -1)) + '</code>'
    if (part.startsWith('**')) return '<strong>' + render(part.slice(2, -2), reference) + '</strong>'
    const displayMode = part.startsWith('$$')
    const delimiter = displayMode ? 2 : 1
    count++
    const math = katex.renderToString(part.slice(delimiter, -delimiter), {
      displayMode, throwOnError: true, trust: false,
    })
    return '<span>' + math + '</span>'
  }).join('')
}

for (const node of graph.nodes) {
  if (!/^[A-Z]+\d+\.\d+$/.test(node.id)) throw new Error('Invalid node ID ' + node.id)
  const fields = [node.title, ...node.coreTopics, ...Object.values(node.checkpoints),
    ...node.falseKnownTraps, ...node.references]
  const entries = Object.create(null)
  for (const text of fields) {
    if (!/\$|`|\*\*/.test(text)) continue
    try {
      entries[text] = render(text, node.references.includes(text))
    } catch (error) {
      throw new Error(node.id + ' ' + text + '\n' + error.message)
    }
  }
  fs.writeFileSync(path.join(output, node.id + '.json'), JSON.stringify(entries))
}
console.log('Typeset ' + count + ' formulas across ' + graph.nodes.length + ' nodes')
