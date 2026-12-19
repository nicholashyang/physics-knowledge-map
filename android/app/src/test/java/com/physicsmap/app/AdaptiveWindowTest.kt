package com.physicsmap.app

import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.physicsmap.app.ui.Fold
import com.physicsmap.app.ui.PaneSplit
import com.physicsmap.app.ui.windowLayout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AdaptiveWindowTest {
    @Test fun panesNeedRoomForTheListGapAndDetail() {
        for (width in listOf(320, 390, 599, 600, 655)) {
            assertNull(windowLayout(width.dp, 840.dp, null).split)
        }
        assertNull(windowLayout(960.dp, 479.dp, null).split)
        for ((width, expectedList) in listOf(656 to 280, 720 to 288, 840 to 336, 960 to 360)) {
            val split = windowLayout(width.dp, 480.dp, null).split!!
            assertEquals(PaneSplit(expectedList.dp, 16.dp), split)
            assertTrue(width.dp - split.listWidth - split.gap >= 360.dp)
        }
    }

    @Test fun hingeDisplacesTheGutterAndKeepsSinglePagesOnOneSide() {
        val hinge = Fold(vertical = true, start = 396.dp, end = 412.dp)
        val layout = windowLayout(840.dp, 720.dp, hinge)
        assertEquals(PaneSplit(388.dp, 32.dp, hasHinge = true), layout.split)
        assertEquals(420.dp, layout.singlePaneInsets.calculateLeftPadding(LayoutDirection.Ltr))
        assertNull(windowLayout(720.dp, 840.dp, hinge).split)
        assertNull(windowLayout(960.dp, 840.dp, Fold(true, 260.dp, 260.dp)).split)
        val tabletop = windowLayout(960.dp, 840.dp, Fold(false, 420.dp, 420.dp))
        assertNull(tabletop.split)
        assertEquals(428.dp, tabletop.singlePaneInsets.calculateBottomPadding())
    }

    @Test fun keyboardOnlyChangesTheAvailableSideOfAHorizontalFold() {
        val fold = Fold(vertical = false, start = 340.dp, end = 350.dp)
        val closed = windowLayout(840.dp, 800.dp, fold)
        assertEquals(358.dp, closed.singlePaneInsets.calculateTopPadding())
        val open = windowLayout(840.dp, 800.dp, fold, keyboard = 360.dp)
        assertEquals(468.dp, open.singlePaneInsets.calculateBottomPadding())
        assertEquals(windowLayout(720.dp, 640.dp, null), windowLayout(720.dp, 640.dp, null, 320.dp))
    }
}
