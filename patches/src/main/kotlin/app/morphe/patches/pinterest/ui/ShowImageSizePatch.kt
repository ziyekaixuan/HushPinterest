/*
 * Original HushPinterest implementation, 2026.
 * Copyright 2026 HushPinterest contributors
 * https://github.com/SysAdminDoc/HushPinterest
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.pinterest.ui

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.pinterest.misc.extension.EXTENSION_PACKAGE
import app.morphe.patches.pinterest.misc.extension.enableCapability
import app.morphe.patches.pinterest.misc.extension.enableStatus
import app.morphe.patches.pinterest.misc.extension.pinterestExtensionPatch
import app.morphe.patches.pinterest.misc.extension.requireStatusMethod
import app.morphe.patches.pinterest.misc.settings.settingsPatch
import app.morphe.patches.shared.compat.AppCompatibilities

internal const val IMAGE_SIZE_HOOK = "$EXTENSION_PACKAGE/ui/PostedDate;->showSize(Landroid/view/View;Ljava/lang/Object;)V"

@Suppress("unused")
val showImageSizePatch = patch(
    name = "Show image size",
    description = "当你打开 Pin 时，在图片下方显示其宽度和高度、文件大小或两者，并附带文件类型；当发布日期开启时，显示在其旁边。这些数据针对 Pinterest 发送给应用的最大副本，当该副本为原始上传时标有「原图」。改为选择下载所保存的原图，它会读取该文件的开头，即 Pinterest 媒体主机上存有的原图。文件大小需要对 Pinterest 的媒体主机为每个 Pin 发出一次 HEAD 请求，原图则需要几次 HEAD 请求和一次部分下载。视频不显示任何内容。默认关闭。在 HushPinterest 设置 > 界面 中开启。",
) {
    category("Pin 页面")
    dependsOn(settingsPatch, pinterestExtensionPatch)
    compatibleWith(*AppCompatibilities.pinterest())
    execute {
        requireStatusMethod("showImageSize")
        requireStatusMethod("imageSize")
        // The same title module and spot as the posted date, which shares the line this adds to.
        mutable(titleModuleUpdate()).addInstructions(0, "invoke-static/range { p0 .. p1 }, $IMAGE_SIZE_HOOK")
        enableCapability("imageSize")
        enableStatus("showImageSize")
    }
}
