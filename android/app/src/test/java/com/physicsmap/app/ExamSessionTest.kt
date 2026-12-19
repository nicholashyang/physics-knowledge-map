package com.physicsmap.app

import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.AiStreamEvent.Completed
import com.physicsmap.app.ai.AiStreamEvent.Delta
import com.physicsmap.app.data.model.OralExamTier
import com.physicsmap.app.viewmodel.ExamSession
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import org.junit.Assert.*
import org.junit.Test

class ExamSessionTest {
    @Test fun isolatesNodeStateAndSavesOnlyCompletedReplies() = runTest {
        val first = ExamSession(this)
        val second = ExamSession(this)
        val saved = mutableListOf<String>()
        val continueReply = CompletableDeferred<Unit>()
        first.setTier(OralExamTier.L3_BOUNDARY)
        assertTrue(first.start("first", null, flow {
            emit(Delta("one"))
            continueReply.await()
            emit(Delta(" two"))
            emit(Completed)
        }) { saved += it })
        assertTrue(first.state.value.streaming)
        assertEquals("one", first.state.value.text)
        assertFalse(first.start("duplicate", null, flowOf(Completed)) { fail() })
        assertFalse(second.state.value.streaming)
        assertEquals("", second.state.value.text)
        assertEquals(OralExamTier.L1_CONCEPT, second.state.value.tier)
        second.start("second", null, flowOf(Delta("interrupted"), AiStreamEvent.Error("network"))) { fail() }
        assertEquals("network", second.state.value.error)
        assertNull(first.state.value.error)
        assertEquals("first", first.state.value.model)
        continueReply.complete(Unit)
        delay(1)
        assertEquals(listOf("one two"), saved)
        assertEquals("", first.state.value.text)
        assertFalse(first.state.value.streaming)
        assertEquals(OralExamTier.L3_BOUNDARY, first.state.value.tier)
    }

    @Test fun clearingWaitsForInFlightWritesAndStopIsScoped() = runTest {
        val a = ExamSession(this)
        val b = ExamSession(this)
        val operations = mutableListOf<String>()
        val responses = flowOf(Delta("answer"), Completed)
        a.start("a", null, responses) {
            withContext(NonCancellable) { delay(100); operations += "saved" }
        }
        b.start("b", null, flow { emit(Delta("other")); delay(100); emit(Completed) }) { fail() }
        a.clear { operations += "cleared" }
        assertFalse(a.start("new", null, responses) { fail() })
        delay(1)
        assertTrue(b.state.value.streaming)
        b.stop()
        delay(110)
        assertEquals(listOf("saved", "cleared"), operations)
        assertFalse(a.state.value.clearing)
        assertFalse(a.state.value.streaming)
        assertEquals("", b.state.value.text)
        assertNull(b.state.value.error)
    }

    @Test fun invalidConfigAndMissingCompletionNeverSave() = runTest {
        val session = ExamSession(this)
        assertFalse(session.start("a", "blocked", flow { fail() }) { fail() })
        assertEquals("blocked", session.state.value.error)
        assertTrue(session.start("a", null, flowOf(Delta("partial"))) { fail() })
        assertNotNull(session.state.value.error)
        assertFalse(session.state.value.streaming)
        session.start("a", null, flowOf(Delta("complete"), Completed)) { throw IllegalStateException() }
        assertNotNull(session.state.value.error)
        assertFalse(session.state.value.streaming)
    }
}
