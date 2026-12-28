/*
 * Original HushPinterest implementation, 2026.
 * Copyright 2026 HushPinterest contributors
 * https://github.com/SysAdminDoc/HushPinterest
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.pinterest.ui

import app.morphe.patcher.patch.patch
import app.morphe.patches.pinterest.misc.extension.EXTENSION_PACKAGE
import app.morphe.patches.pinterest.misc.extension.enableCapability
import app.morphe.patches.pinterest.misc.extension.enableStatus
import app.morphe.patches.pinterest.misc.extension.pinterestExtensionPatch
import app.morphe.patches.pinterest.misc.extension.requireStatusMethod
import app.morphe.patches.pinterest.misc.settings.settingsPatch
import app.morphe.patches.shared.compat.AppCompatibilities

private const val AUTHOR_PATCH = "Hide pin author"

internal const val PIN_AUTHOR_HOOK = "$EXTENSION_PACKAGE/ui/PinPageSections;->author(Landroid/view/View;I)I"

@Suppress("unused")
val hidePinAuthorPatch = patch(
    name = AUTHOR_PATCH,
    description = "从你打开的 Pin 下方移除创作者的整行，包括头像和名称。默认关闭。在 HushPinterest 设置 > 界面 中开启。",
) {
    category("Pin 页面")
    dependsOn(settingsPatch, pinterestExtensionPatch)
    compatibleWith(*AppCompatibilities.pinterest())
    execute {
        requireStatusMethod("hidePinAuthor")
        requireStatusMethod("pinAuthor")
        addCloseupGate(AUTHOR_PATCH, PIN_AUTHOR_HOOK)
        enableCapability("pinAuthor")
        enableStatus("hidePinAuthor")
    }
}
