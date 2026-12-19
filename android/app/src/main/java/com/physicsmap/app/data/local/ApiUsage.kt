package com.physicsmap.app.data.local

import androidx.room.Dao
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.physicsmap.app.data.model.TokenUsage
import kotlinx.coroutines.flow.Flow

enum class CallStatus(val label: String) {
    SUCCESS("成功"), FAILED("失败"), CANCELLED("已停止"),
}

// No keys, URLs, profile names, prompts, response bodies or raw server errors.
@Entity(tableName = "api_usage", indices = [Index("startedAt")])
data class ApiUsageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startedAt: Long,
    val provider: String,
    val model: String,
    val probe: Boolean,
    val status: CallStatus,
    @Embedded val tokens: TokenUsage?,
    val estimateNanoUsd: Long?,
)

@Dao
interface ApiUsageDao {
    @Insert
    suspend fun insert(entry: ApiUsageEntity)

    @Query("""SELECT * FROM api_usage WHERE startedAt >= :start AND startedAt < :end
        ORDER BY startedAt DESC, id DESC""")
    fun observe(start: Long, end: Long): Flow<List<ApiUsageEntity>>

    @Query("DELETE FROM api_usage")
    suspend fun clear()
}

internal val addApiUsage = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("""CREATE TABLE api_usage (
            id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
            startedAt INTEGER NOT NULL, provider TEXT NOT NULL, model TEXT NOT NULL,
            probe INTEGER NOT NULL, status TEXT NOT NULL,
            inputTokens INTEGER, outputTokens INTEGER, cachedTokens INTEGER,
            writeTokens INTEGER, longWriteTokens INTEGER, reasoningTokens INTEGER,
            estimateNanoUsd INTEGER)""")
        db.execSQL("CREATE INDEX index_api_usage_startedAt ON api_usage(startedAt)")
    }
}
