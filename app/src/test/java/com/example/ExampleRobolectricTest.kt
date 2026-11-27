package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.Language
import com.example.model.PortalMode
import com.example.viewmodel.PortalViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app_name string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("মোগলবাসা স্কুল", appName)
    }

    @Test
    fun `portal viewmodel switches language mode and edits stats`() {
        val vm = PortalViewModel()
        assertEquals(Language.BN, vm.uiState.value.language)
        vm.toggleLanguage()
        assertEquals(Language.EN, vm.uiState.value.language)

        vm.selectPortalMode(PortalMode.TEACHER)
        assertEquals(PortalMode.TEACHER, vm.uiState.value.portalMode)

        vm.updateStats("1,650+", "55+", "100%", "55 শতক")
        assertEquals("1,650+", vm.uiState.value.stats.students)
        assertEquals("55+", vm.uiState.value.stats.teachers)

        vm.payFee("f2")
        assertTrue(vm.uiState.value.feeRecords.first { it.id == "f2" }.isPaid)
    }
}
