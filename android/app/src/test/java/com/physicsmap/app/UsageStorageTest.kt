package com.physicsmap.app

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.physicsmap.app.data.local.ApiUsageEntity
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.CallStatus
import com.physicsmap.app.data.local.addApiUsage
import com.physicsmap.app.data.model.TokenUsage
import com.physicsmap.app.viewmodel.UsageHistory
import com.physicsmap.app.viewmodel.UsagePeriod
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class UsageStorageTest {
    @Test fun upgradesV1WithoutTouchingProgressOrMessagesAndPersistsMissingUsage() = runBlocking(Dispatchers.IO) {
        val app = RuntimeEnvironment.getApplication()
        val name = "migrate_ledger.db"
        app.openOrCreateDatabase(name, Context.MODE_PRIVATE, null).use { db ->
            db.execSQL("""CREATE TABLE node_progress (nodeId TEXT NOT NULL, masteryCode TEXT NOT NULL,
                isBlockingGap INTEGER NOT NULL, isFalseKnown INTEGER NOT NULL, falseKnownNote TEXT NOT NULL,
                blockingGapNote TEXT NOT NULL, lastCalibratedAt INTEGER NOT NULL, lastSummary TEXT NOT NULL,
                PRIMARY KEY(nodeId))""")
            db.execSQL("""CREATE TABLE exam_messages (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                nodeId TEXT NOT NULL, role TEXT NOT NULL, content TEXT NOT NULL, imageUri TEXT, tierCode TEXT NOT NULL,
                gradingJson TEXT, gradingApplied INTEGER NOT NULL, timestamp INTEGER NOT NULL)""")
            db.execSQL("INSERT INTO node_progress VALUES ('F1.4','L3',0,0,'','',100,'summary')")
            db.execSQL("INSERT INTO exam_messages VALUES (1,'F1.4','user','answer',NULL,'L2',NULL,0,100)")
            db.version = 1
        }
        suspend fun withDatabase(block: suspend (AppDatabase) -> Unit) {
            val db = Room.databaseBuilder(app, AppDatabase::class.java, name).addMigrations(addApiUsage).build()
            try {
                block(db)
            } finally {
                db.close()
            }
        }
        val record = ApiUsageEntity(startedAt = 100, provider = "OpenAI", model = "gpt-6-luna",
            status = CallStatus.SUCCESS, probe = false, tokens = TokenUsage(7, 2), estimateNanoUsd = 1700)
        val failed = record.copy(startedAt = 200, status = CallStatus.FAILED, probe = true, tokens = null, estimateNanoUsd = null)
        withDatabase { db ->
            db.apiUsageDao().insert(record)
            db.apiUsageDao().insert(failed)
        }
        withDatabase { db ->
            val dao = db.apiUsageDao()
            assertEquals(listOf(record.copy(id = 1)), dao.observe(100, 200).first())
            val history = UsageHistory(dao, this)
            val report = withTimeout(5000) { history.observe(UsagePeriod.ALL).first() }
            assertEquals(listOf(failed.copy(id = 2), record.copy(id = 1)), report.calls)
            assertEquals(1, report.total.failed)
            assertEquals(1, report.total.missingUsage)
            assertEquals(1700L, report.total.nanoUsd)
            dao.clear()
            assertTrue(dao.observe(0, Long.MAX_VALUE).first().isEmpty())
            assertEquals("L3", db.nodeProgressDao().getById("F1.4")?.masteryCode)
            assertEquals("answer", db.examMessageDao().getAll().single().content)
        }
    }
}
