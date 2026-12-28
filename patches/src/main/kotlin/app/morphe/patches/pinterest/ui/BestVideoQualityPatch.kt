/*
 * Original HushPinterest implementation, 2026.
 * Copyright 2026 HushPinterest contributors
 * https://github.com/SysAdminDoc/HushPinterest
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.pinterest.ui

import app.morphe.patcher.patch.patch
import app.morphe.patches.pinterest.misc.extension.enableCapability
import app.morphe.patches.pinterest.misc.extension.enableStatus
import app.morphe.patches.pinterest.misc.extension.pinterestExtensionPatch
import app.morphe.patches.pinterest.misc.extension.requireStatusMethod
import app.morphe.patches.pinterest.misc.settings.settingsPatch
import app.morphe.patches.shared.compat.AppCompatibilities

/**
 * Pinterest's own lift of the cap it puts on a video's size, which its servers give only some
 * accounts (#48). Without it Pinterest's player picks from video sizes up to 720, or 540 in the grid,
 * and with it up to 7680.
 */
@Suppress("unused")
val bestVideoQualityPatch = patch(
    name = "Best video quality",
    description = "以 Pinterest 提供的最大尺寸播放视频，而不是限制画质，如同 Pinterest 已为部分账号提供的那样。会消耗更多流量。默认关闭。在 HushPinterest 设置 > 界面 中开启。Pinterest 能察觉到这一项。",
) {
    category("Pin 页面")
    dependsOn(settingsPatch, pinterestExtensionPatch, experimentHookPatch)
    compatibleWith(*AppCompatibilities.pinterest())
    execute {
        requireStatusMethod("bestVideoQuality")
        requireStatusMethod("videoSizeCap")
        requireExperiment("Best video quality", VIDEO_SIZE_EXPERIMENT)
        enableCapability("videoSizeCap")
        enableStatus("bestVideoQuality")
    }
}
