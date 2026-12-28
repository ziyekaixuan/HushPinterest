/*
 * Original HushPinterest implementation, 2026.
 * Copyright 2026 HushPinterest contributors
 * https://github.com/SysAdminDoc/HushPinterest
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.pinterest.privacy

import app.morphe.patcher.patch.patch
import app.morphe.patches.pinterest.misc.extension.enableStatus
import app.morphe.patches.pinterest.misc.extension.pinterestExtensionPatch
import app.morphe.patches.pinterest.misc.extension.requireStatusMethod
import app.morphe.patches.pinterest.misc.settings.settingsPatch
import app.morphe.patches.shared.compat.AppCompatibilities

/**
 * Android 13's recent apps screen keeps a picture of every app's last screen. The extension asks
 * Android to leave Pinterest's out, screen by screen, from the activity watch the settings patch's
 * application hook already starts, so none of Pinterest's own code changes here. Pinterest never
 * makes that call itself, which the fixture test holds for each declared build.
 */
@Suppress("unused")
val hideRecentsPreviewPatch = patch(
    name = "Hide recent apps preview",
    description = "让 Pinterest 的画面不出现在 Android 的最近应用屏幕上，这样你打开过的画板和搜索不会在那里显示。截图仍可正常使用。需要 Android 13 或更新版本。默认关闭。在 HushPinterest 设置 > 隐私 中开启。",
) {
    category("隐私")
    dependsOn(settingsPatch, pinterestExtensionPatch)
    compatibleWith(*AppCompatibilities.pinterest())

    execute {
        requireStatusMethod("hideRecentsPreview")
        enableStatus("hideRecentsPreview")
    }
}
