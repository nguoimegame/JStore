/*
 * SPDX-FileCopyrightText: 2026 nguoimegame
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package com.aurora.store.jstore

import android.content.ActivityNotFoundException

/**
 * Head unit ROMs ship without some of Android's settings screens (all-files access on the J7 and J5):
 * opening one throws, which crashes the app when it happens in an activity-result callback.
 */
fun openSettingsScreen(launch: () -> Unit, onMissing: (ActivityNotFoundException) -> Unit) {
    try {
        launch()
    } catch (e: ActivityNotFoundException) {
        onMissing(e)
    }
}
