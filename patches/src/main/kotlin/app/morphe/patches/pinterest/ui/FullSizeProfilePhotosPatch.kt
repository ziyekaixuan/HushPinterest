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

/** Pinterest's full-size sheet for someone else's profile photo, which its servers give only some accounts (#48). */
@Suppress("unused")
val fullSizeProfilePhotosPatch = patch(
    name = "Full-size profile photos",
    description = "在某人的个人主页上点按其头像时，以全尺寸打开它，如同 Pinterest 已为部分账号提供的那样。默认关闭。在 HushPinterest 设置 > 界面 中开启。",
) {
    category("界面")
    dependsOn(settingsPatch, pinterestExtensionPatch, experimentHookPatch)
    compatibleWith(*AppCompatibilities.pinterest())
    execute {
        requireStatusMethod("fullSizeProfilePhotos")
        requireStatusMethod("profilePhotoSheet")
        requireExperiment("Full-size profile photos", PROFILE_PHOTO_EXPERIMENT)
        enableCapability("profilePhotoSheet")
        enableStatus("fullSizeProfilePhotos")
    }
}
