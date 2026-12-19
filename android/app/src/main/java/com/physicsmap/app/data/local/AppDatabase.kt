package com.physicsmap.app.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "node_progress")
data class NodeProgressEntity(
    @PrimaryKey val nodeId: String,
    val masteryCode: String = "UNTESTED",
    val isBlockingGap: Boolean = false,
    val isFalseKnown: Boolean = false,
    val falseKnownNote: String = "",
    val blockingGapNote: String = "",
    val lastCalibratedAt: Long = 0L,
    val lastSummary: String = "",
)

@Entity(tableName = "exam_messages")
data class ExamMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val nodeId: String,
    val role: String, // "user" or "assistant"
    val content: String,
    val imageUri: String? = null,
    val tierCode: String = "L1",
    val gradingJson: String? = null,
    val gradingApplied: Boolean = false,
    val timestamp: Long = System.currentTimeMillis(),
)

@Dao
interface NodeProgressDao {
    @Query("SELECT * FROM node_progress")
    fun observeAll(): Flow<List<NodeProgressEntity>>

    @Query("SELECT * FROM node_progress")
    suspend fun getAll(): List<NodeProgressEntity>

    @Query("SELECT * FROM node_progress WHERE nodeId = :nodeId LIMIT 1")
    suspend fun getById(nodeId: String): NodeProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: NodeProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(entities: List<NodeProgressEntity>)
}

@Dao
interface ExamMessageDao {
    @Query("SELECT * FROM exam_messages ORDER BY timestamp ASC, id ASC")
    suspend fun getAll(): List<ExamMessageEntity>

    @Query("SELECT * FROM exam_messages WHERE nodeId = :nodeId ORDER BY timestamp DESC, id DESC LIMIT 11")
    suspend fun getRecent(nodeId: String): List<ExamMessageEntity>

    @Query("SELECT * FROM exam_messages WHERE nodeId = :nodeId ORDER BY timestamp ASC, id ASC")
    fun observeForNode(nodeId: String): Flow<List<ExamMessageEntity>>

    @Query("SELECT * FROM exam_messages WHERE nodeId = :nodeId ORDER BY timestamp ASC, id ASC")
    suspend fun getForNode(nodeId: String): List<ExamMessageEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: ExamMessageEntity): Long

    @Query("UPDATE exam_messages SET gradingApplied = 1 WHERE id = :messageId AND nodeId = :nodeId AND gradingJson IS NOT NULL AND gradingApplied = 0")
    suspend fun markGradingApplied(messageId: Long, nodeId: String): Int

    @Query("DELETE FROM exam_messages WHERE nodeId = :nodeId")
    suspend fun clearForNode(nodeId: String)
}

@Database(
    entities = [NodeProgressEntity::class, ExamMessageEntity::class, ApiUsageEntity::class],
    version = 2,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun nodeProgressDao(): NodeProgressDao
    abstract fun examMessageDao(): ExamMessageDao
    abstract fun apiUsageDao(): ApiUsageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "physics_knowledge_map.db",
                ).addMigrations(addApiUsage).build().also { INSTANCE = it }
            }
        }
    }
}
