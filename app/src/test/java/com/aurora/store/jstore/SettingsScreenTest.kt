/*
 * SPDX-FileCopyrightText: 2026 nguoimegame
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package com.aurora.store.jstore

import android.content.ActivityNotFoundException
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class SettingsScreenTest {

    @Test
    fun `a screen the ROM does not have is reported, not thrown`() {
        val missing = ActivityNotFoundException("no such screen")
        var reported: ActivityNotFoundException? = null

        openSettingsScreen(launch = { throw missing }, onMissing = { reported = it })

        assertThat(reported).isSameInstanceAs(missing)
    }

    @Test
    fun `a screen that opens reports nothing`() {
        var opened = false

        openSettingsScreen(launch = { opened = true }, onMissing = { error("not missing") })

        assertThat(opened).isTrue()
    }
}
