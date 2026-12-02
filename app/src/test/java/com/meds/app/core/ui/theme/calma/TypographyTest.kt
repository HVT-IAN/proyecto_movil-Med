package com.meds.app.core.ui.theme.calma

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.meds.app.core.ui.theme.LemonMilk
import com.meds.app.core.ui.theme.Manrope
import com.meds.app.core.ui.theme.MedsTypography
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class TypographyTest {

    @Test
    fun `calma display and screen titles use lemon milk`() {
        assertSame(LemonMilk, CalmaTypography.displayLarge.fontFamily)
        assertSame(LemonMilk, CalmaTypography.displayMedium.fontFamily)
        assertSame(LemonMilk, CalmaTypography.displaySmall.fontFamily)
        assertSame(LemonMilk, CalmaTypography.headlineLarge.fontFamily)
    }

    @Test
    fun `calma content styles use manrope`() {
        assertSame(Manrope, CalmaTypography.headlineMedium.fontFamily)
        assertSame(Manrope, CalmaTypography.headlineSmall.fontFamily)
        assertSame(Manrope, CalmaTypography.titleLarge.fontFamily)
        assertSame(Manrope, CalmaTypography.bodyMedium.fontFamily)
        assertSame(Manrope, CalmaTypography.labelLarge.fontFamily)
    }

    @Test
    fun `headline sizes are safe for 360 dp`() {
        assertEquals(22.sp, CalmaTypography.headlineLarge.fontSize)
        assertEquals(28.sp, CalmaTypography.displaySmall.fontSize)
        assertEquals(FontWeight.Bold, CalmaTypography.headlineLarge.fontWeight)
    }

    @Test
    fun `meds theme uses the same hierarchy`() {
        assertSame(LemonMilk, MedsTypography.displaySmall.fontFamily)
        assertSame(LemonMilk, MedsTypography.headlineLarge.fontFamily)
        assertSame(Manrope, MedsTypography.headlineMedium.fontFamily)
        assertSame(Manrope, MedsTypography.bodyMedium.fontFamily)
    }
}
