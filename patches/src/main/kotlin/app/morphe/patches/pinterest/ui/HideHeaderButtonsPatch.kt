/*
 * Original HushPinterest implementation, 2026.
 * Copyright 2026 HushPinterest contributors
 * https://github.com/SysAdminDoc/HushPinterest
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.pinterest.ui

import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patches.pinterest.misc.extension.enableCapability
import app.morphe.patches.pinterest.misc.extension.enableStatus
import app.morphe.patches.pinterest.misc.extension.pinterestExtensionPatch
import app.morphe.patches.pinterest.misc.extension.requireStatusMethod
import app.morphe.patches.pinterest.misc.settings.settingsPatch
import app.morphe.patches.shared.compat.AppCompatibilities

private const val PATCH = "Hide header buttons"

/**
 * Resource entry names distinguish optional trailing icons from back and primary text actions.
 *
 * Hide Creator Hub and board suggestions (#62) is a second switch here, since it also takes buttons
 * off a header, your profile's. The Creator Hub button's add goes to the extension on the same list
 * and button, and the board suggestions card's view folds to zero. Both are found before either is
 * changed, and a build without one of them keeps the rest of the patch.
 */
@Suppress("unused")
val hideHeaderButtonsPatch = patch(
    name = PATCH,
    description = "隐藏顶栏末端的小图标按钮。返回按钮、文字按钮和账号控件保留。让顶栏更干净。第二个开关会将「创作者中心」按钮和画板推荐从你的个人主页上移除。两者均默认关闭。在 HushPinterest 设置 > 界面 中开启。",
) {
    category("导航")
    dependsOn(settingsPatch, pinterestExtensionPatch)
    compatibleWith(*AppCompatibilities.pinterest())
    execute {
        requireStatusMethod("hideHeaderButtons")
        requireStatusMethod("headerButtons")
        requireStatusMethod("creatorHub")
        val header = mutableClassDefBy(HEADER_BAR)
        val ids = header.methods.flatMap { it.fields() }.map { it.name }.toSet()
        if (!ids.containsAll(listOf("start_container_icon_bt", "end_container_icon_bt", "end_container_icon_buttons"))) {
            throw PatchException("Header no longer distinguishes leading and trailing icon action containers")
        }
        refreshOnMeasure(header, "headerButtons")
        enableCapability("headerButtons")
        optionalTarget(PATCH, "Creator Hub and board suggestions") {
            val add = creatorHubAdd(PATCH)
            val card = mutableClassDefBy(boardSuggestionsCard(PATCH).type)
            requireOverride(card, "setVisibility", listOf("I"))
            requireOverride(card, "onMeasure", listOf("I", "I"))
            mutable(add.method).replaceInstruction(add.index, "invoke-static { v${add.list}, v${add.button} }, $CREATOR_HUB_HOOK")
            collapseView(card, "boardSuggestions")
            enableCapability("creatorHub")
        }
        enableStatus("hideHeaderButtons")
    }
}
