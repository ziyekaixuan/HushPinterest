> **汉化版（ziyekaixuan fork）**：基于上游 [SysAdminDoc/HushPinterest](https://github.com/SysAdminDoc/HushPinterest) v0.0.17 主分支，设置界面与补丁说明完整简体中文。
> 在 Morphe Manager 里添加补丁源：`github.com/ziyekaixuan/HushPinterest`，或点 [一键添加](https://morphe.software/add-source?github=ziyekaixuan%2FHushPinterest)。
> 针对 Pinterest 14.47.0，需要 Morphe Manager 2.12.0 或更新。以下为上游原文。

![HushPinterest. Keep the pins. Lose the ads.](assets/readme-hero.png)

<p>
  <img src="https://img.shields.io/badge/version-0.0.18-E60023" alt="Version 0.0.18">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL--3.0-blue" alt="License GPL-3.0"></a>
  <img src="https://img.shields.io/badge/platform-Android%2010%2B-3DDC84" alt="Platform Android 10+">
  <img src="https://img.shields.io/badge/Pinterest-14.47.0-E60023" alt="Pinterest 14.47.0">
  <img src="https://img.shields.io/badge/for-Morphe%20Manager%202.12.0%2B-8A2BE2" alt="For Morphe Manager 2.12.0 or newer">
</p>

<p>
  <a href="https://ko-fi.com/X8K126YVER">
    <img height="42" src="https://storage.ko-fi.com/cdn/kofi2.png?v=3" alt="Buy me a coffee on Ko-fi" />
  </a>
</p>

<p>
  <sub><em>If HushPinterest makes Pinterest better for you, a coffee helps me keep testing patches and maintaining them as Pinterest changes.</em></sub>
</p>

# <img src="assets/icon.png" width="36" alt=""> HushPinterest

HushPinterest is a set of [Morphe](https://morphe.software) patches for Pinterest on Android. It takes promoted pins out of your feed and can hide the pins Pinterest labels as AI. It also adds pin and board downloads, your own browser and share sheet, privacy switches and a long list of small interface fixes, all controlled from a settings page inside Pinterest.

Hide ads, Disable analytics, Strip link tracking, Hide advertising ID and Fix push notifications start on. Every other switch starts off, so a freshly patched Pinterest looks like stock until you turn something on. What changed in each version is in the [changelog](CHANGELOG.md).

The latest release is [v0.0.17](https://github.com/SysAdminDoc/HushPinterest/releases/tag/v0.0.17), with 59 patches. Add this repo to Morphe Manager as a patch source and it'll offer each new release when it comes out.

**[Add HushPinterest to Morphe Manager](https://morphe.software/add-source?github=SysAdminDoc%2FHushPinterest)**

> [!IMPORTANT]
> Keep your signing key. Morphe Manager signs the patched Pinterest with a key it makes on your phone, and Android only installs an update over it when the update carries that same key. Right after your first patch, open **Settings > System > Import & export > Signing key** in Manager and tap **Export**. Keep the `Morphe.keystore` file somewhere private, since anyone who has it can sign an APK your phone accepts as an update. On a new phone, import it before you patch anything.

## Install

1. Install [Morphe Manager](https://github.com/MorpheApp/morphe-manager) 2.12.0 or newer.
2. Add HushPinterest as a patch source with the link above. Or in Manager open **Sources**, tap **+**, choose **Remote** and enter `github.com/SysAdminDoc/HushPinterest`.
3. Get Pinterest 14.47.0. APKMirror has two builds of it, version codes 14478020 and 14478010, both plain APKs for Android 10 or newer, so there's nothing to merge. Either one works. Pick that file in Manager.
4. Patch it with the default selection. It holds every switch, so you don't need Expert mode. GmsCore support, Spoof signature for Google sign-in and Change package name are left out. If you want one, turn on **Settings > Advanced > Expert mode** in Manager and pick it before you patch.

A patched Pinterest can't install over the stock app, because Android only accepts an update signed with the same key. Save anything local you need, uninstall stock Pinterest, then install the patched one. Your boards and pins come back when you sign in. Local settings and drafts don't. If you'd rather keep stock Pinterest, patch with Change package name and the patched app installs beside it as a separate app with its own sign-in.

In Brazil, Indonesia, Singapore and Thailand, Android has been checking who made the apps people install from the big app stores since September 30, 2026, and [Google plans](https://developer.android.com/developer-verification/guides) to check every install on certified phones in 2027. A patched Pinterest is signed with your own key, which no registered developer owns, so once those checks reach Manager's installs you'll need Android's advanced flow first (turn on developer mode, wait a day, then allow apps from unverified developers).

There are Hush patch sources for other apps too: [Hushfacebook](https://github.com/SysAdminDoc/HushFacebook) for Facebook, [HushGram](https://github.com/SysAdminDoc/HushGram) for Instagram, [HushMessenger](https://github.com/SysAdminDoc/HushMessenger) for Messenger, [HushPine](https://github.com/SysAdminDoc/HushPine) for PineDrama, [HushTelegram](https://github.com/SysAdminDoc/HushTelegram) for Telegram, [HushThreads](https://github.com/SysAdminDoc/HushThreads) for Threads, [Hushfeed](https://github.com/SysAdminDoc/HushFeed) for TikTok and [HushTumblr](https://github.com/SysAdminDoc/HushTumblr) for Tumblr. Each one is a separate source in Manager, so add only the ones for apps you patch.

### Signing in

Sign in with your email and a Pinterest password. Google's sign-in button checks the [app's signing certificate](https://developers.google.com/android/guides/client-auth), and a patched Pinterest carries your key instead of Pinterest's, so it won't work.

If you joined through Google or Facebook, or don't know your Pinterest password, tap **Forgot your password?** on Pinterest's login page, enter the email on your account and set a password from the reset link. It's separate from your Google password, and you don't need to unlink Google. [Pinterest's password help](https://help.pinterest.com/en/article/reset-your-password) has the steps.

With [microG-RE](https://github.com/MorpheApp/MicroG-RE) on your phone, Google sign-in can go through it instead. Patch with GmsCore support (it brings Spoof signature for Google sign-in along) and add your Google account in microG-RE's settings. MicroG 8 has a new package name and installs beside MicroG 7, and a patched build only talks to one of them, so pick yours in the patch's MicroG version option. It's set to MicroG 7. Leave GmsCore support out if you use Google Play services, because it moves Google sign-in and push notifications over to microG-RE.

Spoof signature for Google sign-in on its own is for the XSpoofSignatures LSPosed module. Stock Google Play services never reads what it adds.

### Opening Pinterest links

Android hands a pinterest.com or pin.it link to the Pinterest app only when the app proves it belongs to Pinterest's sites, and a re-signed app can't. To open those links in the patched app, go to its App info page, tap **Open by default**, then **Add link**, and select the Pinterest sites. The Links page in HushPinterest settings has a button that goes straight there.

## Settings

Open Pinterest's settings and tap **HushPinterest**. You can also long-press the Pinterest logo at the top of your home feed, or the Home button in the bottom bar. From your home screen, long-press the Pinterest icon and tap **HushPinterest**. Pinterest's App info page has it too, under **Additional settings in the app** (Samsung calls it **Configure in Pinterest**).

Switches take effect without patching again. A screen that's already open may need reopening, and a few switches need Pinterest to restart. When you flip one of those, a green **Tap to apply changes** button shows up under the page, and tapping it reopens Pinterest on the same settings page. **About your account** sits at the top of the main page until you tap **Got it**, with a short note on what Pinterest allows and what it can see. The main page groups its categories on cards under five headings, and two rows near the bottom show them as a grid or put every setting on one long list. On a category page, tap the **?** after a switch's name to read what it does. When it changes how Pinterest looks, two small pictures show it off and on. **Reset to defaults** at the bottom puts that page back the way it started, with an Undo. Switches with a red **!** change what the app tells Pinterest, so Pinterest can see when they're on. **Switches Pinterest can see** on the Privacy page lists them with whether each is on, and **Turn them all off** there turns them off in one tap, with an Undo. **If your account gets suspended**, near the bottom too, says what to do and how to appeal, with a link to Pinterest's help page. **Pause** turns every switch back to Pinterest's own behavior without forgetting your choices. Changes made to the app itself stay in place while it's on. GmsCore support still sends Google sign-in and push notifications to microG-RE, Remove ad tracking permissions keeps those permissions out, Change package name keeps the copy separate, and Disable analytics leaves Firebase's collection flags off in the manifest. To undo those, patch again without them. You can export your switches to a file and import them later, with a preview of every change and one Undo. Or turn on **Keep a backup file** and pick a file once, and HushPinterest saves your settings to it again whenever you change one. The file holds settings only, never your account, media or signing key. **Setup and backup guide** under About explains all of this, and the **Pinterest's own settings** page says where Pinterest keeps the options HushPinterest leaves alone.

<p>
  <img src="assets/screenshots/settings-home.png" width="240" alt="Settings home with a Pause button below its status summary">
  <img src="assets/screenshots/settings-feed.png" width="240" alt="Feed switches on separate navy cards">
  <img src="assets/screenshots/download-visible-pins.png" width="240" alt="Visible-pin picker with All, Images and Videos filters and two pins chosen">
</p>

### Downloads

**Download pins** adds a Download row to a pin's menu. For an image it saves the original when Pinterest's media host has one, or the largest size when it doesn't. For a video it saves the largest version Pinterest supplies, and when that's a stream it joins the parts into one MP4. On a pin with several pictures it asks whether you want the one on screen or all of them. Files go to your Download folder. Turn on **Save in Pinterest's folder** to keep them in Pictures/100PINT/Pins, or use **Pick a download folder**.

From a feed, search or board grid, **Download visible pins** in a pin's menu lets you pick up to 32 pins already on screen. **Download board** scrolls the board to its end for you, up to 5,000 pins, then lets you choose what to save and skips the ones already in Download history. You can stop the loading early and take what's there. Pins inside a board's sections are included once you've opened the section. Turn on **Board folders** to put each board's pins in a folder with the board's name, inside your download folder. If two boards share a name, the second folder gets a number. **Shuffle boards** adds Shuffle to the same menu. It mixes up the pins loaded so far, and the row then reads Original order to put them back. Nothing is sent to Pinterest, and the board's saved order stays as it was. Both pickers can also save the chosen pins' links with **Save list**, as a bookmarks file you can import into a browser or bookmark app, or as a JSON file. Firefox takes each pin's link and title but drops the line under it with the pin's source link, and importing the same file again gives you a second folder. linkding keeps that line as the bookmark's description and updates pins it already has instead of adding them twice. When a batch is over, finished or stopped, **Save results** on its progress dialog writes a JSON file with each pin's id, title and what happened to it. Queued there means Android's download manager took the download, not that the file arrived, so Download history is where to check how each one ended. **Long-press download** adds a Download button to the round menu you get when you hold a pin in a grid, and **Long-press view** adds a View button there that opens the picture full screen, with pinch and double-tap zoom. It opens on the picture the grid already shows and sharpens when the full-size one arrives. Swipe sideways for the pin before or after it in the grid, swipe up or down to close, or tap Open pin to go to the pin itself. **Arrows in View** adds arrow buttons for the same moves. **Long-press copy** adds a Copy button that puts the full-size picture on the clipboard, ready to paste into another app. **Long-press delete** adds a last button to pins of yours: Delete on one you made, Unsave Pin on one you saved. It opens the same question Pinterest's edit screen asks, and nothing is removed until you tap Delete there. **Keep the long-press menu open** leaves the round menu up when you lift your finger without choosing a button, so you can tap one. Tap outside it or press Back to close it.

**Download history** under Pin actions shows Android's status for each download, with Retry, Open file, Share file and, for images, Set as wallpaper. Open pin takes you to the pin, and Back brings the list up again. Two more switches there hold downloads to unmetered networks or keep them off while you roam.

## Patches

There are 60 patches. Where a patch has a switch, its description names the settings page that holds it.

| Patch | What it does |
|---|---|
| `AMOLED black` | 在深色模式下将底栏涂成纯黑，与 Pinterest 在 OLED 屏幕上的黑色页面相匹配。评论面板、Pin 菜单、列出你的画板的「保存到」面板、其他菜单和面板、画板与个人主页上的按钮、Pinterest 的弹出消息、灰色按钮，以及手势条后方的条带，也可以变黑，各有独立开关。浅色模式保持不变。另一个开关可让页面透过手势条后方显示，如同 Pinterest 已为部分账号提供的那样；还有一个开关对状态栏后方做同样的处理。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Best video quality` | 以 Pinterest 提供的最大尺寸播放视频，而不是限制画质，如同 Pinterest 已为部分账号提供的那样。会消耗更多流量。默认关闭。在 HushPinterest 设置 > 界面 中开启。Pinterest 能察觉到这一项。 |
| `Board order when saving` | 在「保存到」面板中按你的个人主页显示画板的顺序列出画板（包括自定义顺序），而不是按 A 到 Z 排序。第二个开关会为每次 Pinterest 原本直接保存到个人主页的「保存」都打开「保存到」面板。两者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Change package name` | 为打补丁后的 Pinterest 设置其专属包名和应用名称（除非你另选，否则为 HushPinterest），使其与你已有的 Pinterest 并排安装，而不是覆盖它。它是一个独立应用，有自己的登录状态。默认不选中。打补丁后即刻生效，无开关。 |
| `Custom font` | 以你选择的字体文件（.ttf 或 .otf）或手机的系统字体显示 Pinterest 的文字。图标保持原有外观。默认关闭。在 HushPinterest 设置 > 界面 中用「字体文件」选择一个字体，它会为你打开开关，然后重启 Pinterest。 |
| `Custom save sound` | 保存 Pin 时播放你在手机上选择的声音文件，代替 Pinterest 的提示音；对于画板标签页上的一键保存（Pinterest 在那里不播放提示音）也同样播放。保存到画板时的第二个声音和音量为可选，声音可跟随你的媒体音量或通知音量，由你选择。每次保存只播放一个声音。它有自己的开关「保存时无点按音」，可关闭你在点「保存」和选择画板时听到的轻柔点按声。Pinterest 的其他声音保持不变。默认关闭。在 HushPinterest 设置 > 界面 中用「选择保存音效」挑选声音，它会为你打开开关。 |
| `Custom splash logo` | 在 Pinterest 启动时看到的画面上显示你选择的标志，代替 Pinterest 的标志及其节日动画。打补丁时在补丁的「标志」选项中选择图片。所选图片会被内置到启动画面中，因此即使开关关闭，Android 12 及更早版本、以及强制停止后的首次启动也会显示它。留空则使用 HushPinterest 的标志，在 Android 13 及更新版本上显示。它有自己的开关「隐藏节日动画」，仅跳过季节性动画并保留 Pinterest 的标志。两者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Customize board tabs` | 整理主页上画板标签页的顶部。你可以隐藏「查看画板」按钮和「更多灵感：」一行，并移动画板名称。你还可以阻止图片变化：保留原图，或选择一个 Pin、手机中的照片或纯黑，并减淡 Pinterest 覆盖其上的阴影。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Disable analytics` | 阻止 Pinterest 向外部公司发送使用报告、崩溃报告和广告追踪数据，并关闭应用内 Google 的分析功能。如果你希望少分享一些数据，这很有用。默认开启。在 HushPinterest 设置 > 隐私 中关闭。Pinterest 能察觉到这一项。 |
| `Disable update nag` | 阻止 Pinterest 弹出要求你从 Play 商店更新的提示。你仍可自行更新 Pinterest。如果你觉得这些提醒很烦，这很有用。默认关闭。在 HushPinterest 设置 > 更新 中开启。 |
| `Download board` | 在画板菜单中添加「下载画板」。它会为你加载画板的其余内容，然后保存其多达 5,000 个 Pin，并跳过已在「下载记录」中的 Pin，这样你无需逐个挑选即可保留整个画板。还需要同时开启「下载 Pin」。第二个开关「画板文件夹」会将每个画板的 Pin 放入以画板名称命名的文件夹。第三个开关「打乱画板」会在同一菜单中添加「打乱顺序」，打乱已加载的 Pin，而「原始顺序」可将其恢复。三者均默认关闭。在 HushPinterest 设置 > Pin 操作 中开启。 |
| `Download pins` | 为单个 Pin 或你在网格中选择的多个 Pin 添加下载功能。将原图或 Pinterest 提供的最高画质视频保存到你的手机。保存图片时，Pinterest 自带的「下载图片」一行会被隐藏。下载内容会存入 Download 文件夹。开启「保存到 Pinterest 文件夹」可将它们与 Pinterest 自带的保存内容一起存放在 Pictures/100PINT/Pins 中，或使用「选择下载文件夹」在 Pictures、DCIM、Download 或 Documents 内任选一个文件夹。默认关闭。「复制图片」会将图片 Pin 的全尺寸图片放入剪贴板，「分享图片」则通过 Android 的分享菜单发送它。两者各有独立开关，同样默认关闭。「下载的 Pin 同时保存」还会将你下载的 Pin 保存到你的个人主页，「保存的 Pin 同时下载」则会下载你保存的 Pin。这两者也默认关闭。在 HushPinterest 设置 > Pin 操作 中开启。 |
| `Expand board list` | 保存 Pin 时将「保存到」面板完全展开，这样无需拖动即可显示更多画板。「画板列表高度」可选择全屏、刚好容纳你的画板的高度，或 Pinterest 自带的高度。「立即保存」开关可跳过你点按画板后 Pinterest 的短暂停顿。当你的画板超过 10 个时，「画板搜索框」会调出 Pinterest 自带的搜索框。三个开关均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Filter feed` | 让你可以从主页信息流、搜索、相关 Pin 和他人的画板中移除视频 Pin（照片和 GIF 保留）、提及你屏蔽词语的 Pin、来自你屏蔽网站的 Pin 以及你已拉黑的人的 Pin；从主页信息流、搜索和「更多探索」中移除你已保存的 Pin；从主页信息流和搜索中移除你已看过的 Pin；并从主页信息流中移除 Pinterest 的推荐行。被屏蔽的 Pin 和被拉黑者的 Pin 也可以改为留在原处，模糊显示，直到你点按其中一个。它还可以让你的画板以「全部保存」打开，而不是 Pinterest 的推荐。默认关闭。在 HushPinterest 设置 > 信息流 中设置。 |
| `Filter pin menu` | 让你可以隐藏 Pin 菜单中的「添加到拼贴」、「混搭拼贴」、「搜索图片」和「推广 Pin」，各有独立开关。另一个开关可从列表中移除你挑选的行，包括 HushPinterest 添加的行。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Fix push notifications` | 让打补丁后的应用能够注册推送通知。Google 的 Firebase 服务仅在请求指明 Pinterest 原始签名时才为其注册，因此本补丁会发送该签名的指纹，且不更改请求中的其他内容。默认开启。在 HushPinterest 设置 > 通知 中关闭。 |
| `Fold related pins` | 在你打开的 Pin 下方放置一个箭头。相关 Pin 保持折叠且不会加载，直到你点按它；再次点按则将其折叠。你的上次选择会被保留。两者同时开启时，「隐藏相关 Pin」优先。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Full-size profile photos` | 在某人的个人主页上点按其头像时，以全尺寸打开它，如同 Pinterest 已为部分账号提供的那样。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `GmsCore support` | 让 Google 登录和推送通知通过 microG-RE 进行，而不是 Google Play 服务。仅当你的手机上有 microG-RE 时才选择它。没有 microG-RE 时，打补丁后应用中的 Google 登录和推送通知将停止工作。MicroG 8 以另一个名称与 MicroG 7 并排安装，因此请在补丁的「MicroG 版本」选项中选择你拥有的那一个。它会附带「为 Google 登录伪造签名」。默认不选中。打补丁后即刻生效，无开关。 |
| `Hide AI-labeled pins` | 从你的主页信息流、搜索、相关 Pin 和他人的画板中移除 Pinterest 标记为由 AI 制作或修改的 Pin。第二个开关还会移除未标记、但标题或描述称其为 AI 艺术，或来自 AI 图片网站的 Pin。其他 AI 图片仍会显示。第三个开关让这些 Pin 留在原处并模糊显示，直到你点按其中一个。三者均默认关闭。在 HushPinterest 设置 > 信息流 中开启；在那里你还可以让带标记的 Pin 只显示「AI」或不显示标记，并让标记在 Pin 打开时立即显示，而不是等其点赞加载后再显示。 |
| `Hide ads` | 从你的主页信息流、搜索、相关 Pin 和画板中移除推广 Pin，并隐藏仅容纳广告的面板。让信息流更干净。默认开启。在 HushPinterest 设置 > 信息流 中关闭。 |
| `Hide advertising ID` | Pinterest 看到的是一个空的广告 ID，且广告追踪受限，就如同你在 Android 中删除了广告 ID 一样。Pinterest 还会停止将其浏览器 ID 保存在 Google 的 Block Store 中，因此重新安装不会带回旧的 ID。有助于防止广告跟踪你。默认开启。在 HushPinterest 设置 > 隐私 中关闭。Pinterest 能察觉到这一项。 |
| `Hide Assistant` | 从搜索、画板和 Pin 中移除 Pinterest 的 AI 助手，这样你不会看到它的按钮或推荐行。常规搜索仍可正常使用。第二个开关会省略 Pinterest 的 AI 在某些 Pin 上撰写的标有「AI 提示」的框。两者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide blue highlight ring` | 阻止 Pinterest 在「保存」等按钮上绘制粗蓝圈来突出某个功能。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide closeup buttons` | 让你可以隐藏打开的 Pin 上的按钮，各有独立开关。包括悬浮在图片上方的返回箭头和视觉搜索（镜头）按钮、图片下方的点赞、评论、分享和更多按钮、「混搭」按钮、「访问网站」按钮、「用 Shuffles 制作」标签，以及混搭 Pin 下方的「混搭自」一行。另一个开关保留镜头，但去掉它的光晕，以及 Pinterest 每天在你最初几个 Pin 上为其添加的「搜索图片」标签。另有两行可将红色「保存」按钮画得更小，或涂成你选择的颜色；还有一行可让 Pinterest 的其他红色按钮（如「关注」）也使用该颜色。你手机的返回手势仍可离开该 Pin，Pin 菜单中的「搜索图片」也仍可使用。它们均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide comments` | 折叠 Pin 下方的评论和评论预览。它不会改变谁可以评论你的 Pin。让 Pin 页面更安静。独立开关「隐藏评论预览」仅隐藏预览和评论照片，因此评论框和进入全部评论的入口保留。另一个开关隐藏评论框旁的推荐回复。三者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide creator name on pins` | 隐藏你打开的 Pin 下方创作者的名称和徽章，并保留其头像，点按头像仍可打开其个人主页。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide header buttons` | 隐藏顶栏末端的小图标按钮。返回按钮、文字按钮和账号控件保留。让顶栏更干净。第二个开关会将「创作者中心」按钮和画板推荐从你的个人主页上移除。两者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide Inbox updates` | 将「动态」部分从你的收件箱中省略，使其不加载。Pinterest 放在那里的 Pin 灵感会被移除，该部分中的活动动态也一样。你的消息保留。默认关闭。在 HushPinterest 设置 > 通知 中开启。 |
| `Hide navigation buttons` | 让你可以隐藏底栏中的「创建」、「通知」和「搜索」按钮，各有独立开关。「创建」和「通知」开关也涵盖主页顶部的这些按钮。「主页」和「个人主页」保留。另有两个开关可移除主页顶部的标签行，并让第二次按「搜索」时打开键盘。另一个开关隐藏「通知」上的红点，一行颜色设置可为该红点显示时涂色。还有一个开关在栏末添加「消息」标签页，打开 Pinterest 的对话列表。最后一个开关可为 Pinterest 已将搜索栏移到底部的账号将其放回顶部。「启动标签页」一行可选择从图标启动 Pinterest 时打开的标签页，「启动画板」一行可指定主页打开的画板标签页，而不是「全部」。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide pin author` | 从你打开的 Pin 下方移除创作者的整行，包括头像和名称。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide pin title and description` | 移除你打开的 Pin 下方的标题和描述。点赞与评论栏保留，开启时的发布日期和图片尺寸也保留。另有两个开关可移除主页、搜索、画板和相关 Pin 中 Pin 上的标题和「...」按钮。长按 Pin 仍可打开其菜单。它们均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide pop-up banners` | 以其 X 按钮的方式关闭「选购推荐商家」等弹出横幅，这样 Pinterest 会记录你已将其关闭。第二个开关隐藏顶部提示你已离线、随后又恢复在线的栏。第三个开关会拒绝 Pinterest 的操作提示、它再次显示的首次使用引导，以及保存后的「邀请协作者」弹窗。第四个开关仅拒绝「保存」按钮上的稍后保存提示。全部默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide recent apps preview` | 让 Pinterest 的画面不出现在 Android 的最近应用屏幕上，这样你打开过的画板和搜索不会在那里显示。截图仍可正常使用。需要 Android 13 或更新版本。默认关闭。在 HushPinterest 设置 > 隐私 中开启。 |
| `Hide related pins` | 将相关 Pin 网格从你打开的 Pin 下方省略，使其不加载。该 Pin、其评论和按钮保留。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide save toasts` | 阻止 Pinterest 在你保存 Pin 后显示的弹窗，例如「已保存到你的画板」消息或关注创作者的建议。该 Pin 仍会被保存。第二个开关对下载后的消息做同样的处理。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide search history` | 隐藏这部手机搜索界面上的最近搜索。它不会删除你账号的搜索记录。第二个开关让搜索页面只保留搜索栏，第三个开关隐藏搜索结果中搜索栏下方的彩色推荐搜索。全部默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide shopping and product pins` | 隐藏可购物 Pin、购物故事、他人的购物画板、Pin 下方的「选购同款」部分，以及主页上的「优惠画板」标签页。你自己的画板保留。第二个开关隐藏标有「付费链接」的 Pin。如果你想浏览灵感而非商品，这很有用。两者均默认关闭。在 HushPinterest 设置 > 信息流 中开启。 |
| `Hide suggested boards` | 当你保存 Pin 时，隐藏 Pinterest 在你自己的画板下方推荐的画板，例如它提议为你创建的画板。你的画板和个人主页保留。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide survey prompts` | 在 Pinterest 的「有空吗？」问卷邀请弹出之前将其拒绝，方式与点按「稍后再说」相同，因此同一问卷不会再出现。广告商赞助的投票也不会弹出。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide topic suggestions` | 隐藏 Pin 下方「你可能喜欢的灵感」一行主题气泡，不留空隙。评论和相关 Pin 保留。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Hide visual search thumbnails` | 让 Pin 的镜头按钮保持简洁，不带 Pinterest 放在其上的那一小叠裁剪图片。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `HushPinterest settings` | 在 Pinterest 中添加一个 HushPinterest 页面，你可以在那里开启或关闭功能、暂停 HushPinterest、备份你的设置并阅读许可证。从 Pinterest 的设置中打开它，或长按主页信息流顶部的 Pinterest 标志、底栏中的「主页」按钮，或 Pinterest 的应用图标。打补丁后即刻生效，无开关。 |
| `Keep Home feed` | 当你返回 Pinterest 或主页标签页时，让你的主页信息流停留在你离开的位置，而不是自行加载新 Pin。随时下拉刷新以获取新 Pin。第二个开关让你在已向下滚动的主页上按返回即可离开 Pinterest，而不会先跳到顶部；第三个开关隐藏你在离开一段时间后出现的提供新 Pin 的胶囊按钮。全部默认关闭。在 HushPinterest 设置 > 信息流 中开启。 |
| `Let the screen sleep` | 当 Pin 打开时，让屏幕在手机的常规超时后熄灭。只要视频在屏幕上，无论是否播放，Pinterest 都会让屏幕保持亮起。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Like and comment history` | 在你的手机上保留一份你点赞的 Pin 以及你发表的评论和回复的列表。在 HushPinterest 设置 > 隐私 中的「你的点赞与评论」下找到它，在那里你可以只显示点赞或只显示评论。点按一条点赞会打开其 Pin，点按一条评论或回复会打开该 Pin 及其评论。从该 Pin 返回时，列表会重新打开到你离开的位置。取消点赞会将该 Pin 从列表中移除。你之前点赞过的 Pin 会在你下次打开它时加入列表。默认关闭。在 HushPinterest 设置 > 隐私 中开启。 |
| `Long-press download` | 在网格中长按 Pin 时出现的菜单（圆形菜单和较新的列表菜单）中添加「下载」按钮，这样你无需打开 Pin 即可保存它。还需要同时开启「下载 Pin」。另有五个开关可从该菜单中移除 Pinterest 的「保存」、「发送」、「搜索图片」、「用应用发送」或「查看更多」与「查看更少」按钮；一个选项可选择 Pinterest 的圆形菜单或其列表菜单；还有三个开关添加按钮：「查看」，全屏显示 Pin 的图片，另一个开关可添加指向下一个 Pin 的箭头按钮；「复制」，将全尺寸图片放入剪贴板；以及「删除」，仅出现在你自己的 Pin 上，在移除任何内容之前会打开 Pinterest 自带的确认询问。开启「保持长按菜单打开」后，当你未做选择就抬起手指时，圆形菜单会保持打开，以便你点按按钮。全部默认关闭。在 HushPinterest 设置 > Pin 操作 中开启。 |
| `No screenshot share menu` | 阻止 Pinterest 在你截图后弹出分享建议。截图仍可照常使用。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Open links in your browser` | 在你的网页浏览器中打开 Pin 的「访问」链接和个人主页网站。Pinterest 链接和登录照常工作。如果你更喜欢自己的浏览器，这很有用。默认关闭。在 HushPinterest 设置 > 链接 中开启。 |
| `Original-quality images` | 为每个 Pin 和拼贴加载原图，而不是大尺寸图。图片看起来更清晰，但会消耗更多流量。默认关闭。在 HushPinterest 设置 > 界面 中开启。Pinterest 能察觉到这一项。 |
| `Pin video playback` | 让你打开或滑动到的 Pin 上的视频等待你点按播放，并以静音开始。两个开关，均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Pinch to zoom only` | 双指捏合 Pin 的图片会将其全屏打开以便缩放和拖动，尺寸和位置与你手指离开时一致，而不是加载与之相似的 Pin。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Quiet email reminders` | 关闭确认你的电子邮箱的可选提醒。账号检查和登录仍照常工作。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Remove ad tracking permissions` | 从 Pinterest 中移除 Google 的广告 ID 权限和 Android 的 Privacy Sandbox 广告服务，使其无法使用它们。Google Play 服务随后会以零作答。打补丁后即刻生效，无开关。 |
| `Show image size` | 当你打开 Pin 时，在图片下方显示其宽度和高度、文件大小或两者，并附带文件类型；当发布日期开启时，显示在其旁边。这些数据针对 Pinterest 发送给应用的最大副本，当该副本为原始上传时标有「原图」。改为选择下载所保存的原图，它会读取该文件的开头，即 Pinterest 媒体主机上存有的原图。文件大小需要对 Pinterest 的媒体主机为每个 Pin 发出一次 HEAD 请求，原图则需要几次 HEAD 请求和一次部分下载。视频不显示任何内容。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Show posted date` | 当你打开 Pin 时，在其标题下方显示该 Pin 发布的日期。Pinterest 随每个 Pin 发送该日期，但从不显示它。默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `Spoof signature for Google sign-in` | 通过指明 Pinterest 的原始包名和签名，帮助 Google 登录在打补丁后的应用中工作。它仅对 microG-RE 或 XSpoofSignatures 模块有帮助。电子邮箱登录不需要它。默认不选中。打补丁后即刻生效，无开关。 |
| `Strip link tracking` | 移除你从 Pinterest 复制或分享的链接中的追踪标签。链接仍指向同一位置。它的「纯净 Pin 链接」开关还会将短 pin.it 链接转换为该 Pin 自身的 pinterest.com 链接，这样它们不会显示是谁分享的。「移除链接追踪」默认开启，「纯净 Pin 链接」默认关闭。两者均在 HushPinterest 设置 > 隐私 中。 |
| `Swipe down to close pins` | 让你通过向下拉动来关闭已打开的 Pin，这是 Pinterest 已内置但仅提供给部分账号的手势。它还可以为 Pin 页面添加指向前后 Pin 的箭头（你可以将其拖到任意位置），以及一个全屏显示 Pin 图片的按钮。音量键可以在那里移动到下一个或上一个 Pin，每侧可以预备更多 Pin 以便快速滑动时无需等待，并且对于 Pinterest 取消了 Pin 间滑动的账号，可以恢复该功能。返回和返回箭头照常工作。六者均默认关闭。在 HushPinterest 设置 > 界面 中开启。 |
| `System share sheet` | 分享 Pin 链接时使用 Android 自带的分享菜单。截图和下载操作照常工作。如果你想使用你惯常的分享目标，这很有用。默认关闭。在 HushPinterest 设置 > Pin 操作 中开启。 |

Every patch but GmsCore support, Spoof signature for Google sign-in and Change package name is in Manager's default selection, and the feature patches need the settings patch. Remove ad tracking permissions has no switch, so its manifest change stays until you patch again without it. The [patch reference](docs/pinterest-14.39.0-patch-reference.md) goes deeper into what each one touches.

## Help

- **Can't find the settings.** Open Pinterest's settings and tap **HushPinterest**, or long-press the Pinterest logo at the top of your home feed, the Home button in the bottom bar or the app icon. If the entries are missing, refresh the source in Manager and patch again.
- **A switch does nothing.** Check that **Pause** is off, then reopen the screen you're looking at. Pin menu changes show on the next menu you open.
- **HushPinterest paused itself.** If Pinterest crashes or freezes within a minute of starting, three times in a row, HushPinterest pauses and every switch but Debug logging acts as if it were off. Your settings stay as they are. Turn off whatever you changed last, then tap the **HushPinterest is paused** card at the top of the settings. It's back on from the next start.
- **Pinterest won't open far enough to reach the settings.** Put an empty file named `hushpinterest-safe-mode` in `Android/data/com.pinterest/files` (a computer over USB is the easy way, and the folder carries your own package name if you changed it). HushPinterest stays paused while the file is there. Fix the switch, delete the file and tap the card.
- **Android won't install the patched app.** Where you're installing it tells you which case it is.
  - Over stock Pinterest it fails, since a patched copy can't replace the stock app. Uninstall stock Pinterest first.
  - Over your own patched copy, it fails when the new build was signed with a different key, usually after reinstalling Manager or moving to a new phone. Restore your old key under **Settings > System > Import & export > Signing key** in Manager and patch again, or uninstall the patched copy first (its settings go with it, unless you exported them or keep a backup file). Back that key up once and every later update installs over the top.
  - If Android says it isn't allowed to install unknown apps from this source, it's asking once for whichever app opened the APK. Tap **Settings** on that prompt and allow Morphe Manager, or the file manager you used.
  - For any other message, open an issue with the exact wording plus your phone model and Android version.
- **Manager rejects the APK, or a patch fails.** Use Pinterest 14.47.0, version code 14478020 or 14478010, unmodified. Each patch finds its code by what it does in that build, and Pinterest renames almost everything between releases, so a patch that can't find its spot stops instead of patching the wrong place.
- **Google sign-in fails.** Use your email and a Pinterest password. See [Signing in](#signing-in).

### Reporting a problem

Open an [issue](https://github.com/SysAdminDoc/HushPinterest/issues) and say what you did and what you saw. **Report a problem** near the bottom of the settings home opens the form with your versions, phone and switches already filled in. A diagnostic report helps a lot. In HushPinterest settings tap **Export diagnostic report**, then **Copy quick report** or **Save full report**, which goes to the shared `Download/Morphe` folder. It carries Pinterest's version, your Android version and what each patch did. HushPinterest takes out the account, pin and board IDs it recognizes, but give it a read before you share it. Nothing is sent anywhere unless you paste or attach it yourself.

## Privacy

HushPinterest doesn't collect anything and has no server. Its own code only reaches these hosts:

- `api.github.com`, for the release check. It's off until you turn it on under Updates. Then it asks for the newest release at most once a day when Pinterest starts, and whenever you tap **Check now**.
- `pinimg.com`, Pinterest's media host, when you download a pin. Looking for an original image adds up to four HEAD requests to that host, and **Check the file** in Media details reads the first 64 KB of a file, only when you tap it. **Copy image** and **Share image** fetch the whole picture from that host when you tap them, up to 64 MB and 30 seconds. With **Image size shows** set to a file size, opening a picture pin sends one HEAD request for the copy the pin page shows and reads only its length, once per picture. They keep it in Pinterest's cache so the app you paste or share into can read it. Copy image keeps only the newest picture, and Share image keeps its last three. Choosing a pin as a board tab's picture sends one HEAD request for that picture's 1200 pixel wide copy, so the tab can show it sharp.
- `pin.it` and `api.pinterest.com`, only with **Plain pin links** on, to find out which pin a copied short link points to. It reads where they redirect and nothing else.

Shared pin links use `www.pinterest.com`. The About, Licenses and setup guide screens link to `github.com`, `gitlab.com`, `www.gnu.org`, `help.pinterest.com` and `ko-fi.com`, which open in your browser only when you tap one. **Report a problem** opens a new issue form on `github.com` with your versions, phone model and the switches you have on filled in, and nothing is sent until you submit it there. Browser discovery asks Android which apps handle `example.com` without ever loading it.

Disable analytics stops Pinterest's usage uploads, the AppsFlyer and Bugsnag transports and Google's Engage publishing, and turns off Firebase Analytics, Crashlytics and Performance collection in the manifest. Hide advertising ID gives Pinterest an empty ad ID with tracking limited. It doesn't touch the ad ID other apps see. Like and comment history keeps its list in Pinterest's app data on your phone. It never leaves the phone, and settings exports don't include it. Hide pins from people you've blocked keeps the IDs and usernames of up to 1,000 accounts you've blocked there too, learned from blocks you make and from Pinterest's own Blocked accounts list. It asks Pinterest for nothing extra, and settings exports leave the list out. Fix push notifications only swaps the certificate fingerprint in Firebase's own sign-up request and opens no connection itself.

## Supported Pinterest build

| Field | Value |
| --- | --- |
| Package | `com.pinterest` |
| Version | Pinterest 14.47.0 |
| Version codes | `14478020` and `14478010` |
| APK | APKMirror's universal APK (`.apk`) |
| Minimum Android version | Android 10 |

Each release patches its own Pinterest version only, so an older Pinterest is refused. SHA-256 of the stock APKs the patches were checked against:

```text
14478020  2f67987c31c334b007d348fdd56bcfd935af5ce9da8e980c2fba0ea6cbbb0ab8
14478010  5f0c7946e115de0ee1a6915a91760c03bcdff90f5e34600855da67d47e8cf17c
```

On Windows, compare yours with `Get-FileHash -Algorithm SHA256 .\pinterest.apk`. Other Pinterest versions aren't supported.

## Verify a release download

Every release's `SHA256SUMS.txt` is signed with the HushPinterest release key. Its fingerprint is `FCE5 ECE3 182A 647B 3AF2  C5ED 2DC3 5E8D 5C00 E8A6`, and the public key is [keys/hushpinterest-release.asc](keys/hushpinterest-release.asc) in this repository and on [keys.openpgp.org](https://keys.openpgp.org/search?q=FCE5ECE3182A647B3AF2C5ED2DC35E8D5C00E8A6). Compare the fingerprint from both places before you trust it. A key downloaded beside the bundle doesn't prove anything on its own.

Download `SHA256SUMS.txt` and `SHA256SUMS.txt.asc` from the same release and, with GnuPG installed, run:

```text
gpg --import hushpinterest-release.asc
gpg --verify SHA256SUMS.txt.asc SHA256SUMS.txt
```

Then compare your bundle's SHA-256 with its line in `SHA256SUMS.txt`. Or let the repo's script do both in a fresh keyring:

```powershell
& ./scripts/verify-release-checksums.ps1 `
    -AssetDirectory ./download `
    -ChecksumsPath ./download/SHA256SUMS.txt `
    -SignaturePath ./download/SHA256SUMS.txt.asc `
    -TrustedPublicKeyPath ./trusted/release-public-key.asc `
    -TrustedFingerprint '<complete independently verified fingerprint>'
```

Morphe Manager and Morphe Desktop don't check this signature, so checking it is up to you. If the key ever changes, verify the new fingerprint through both places before you trust it. A download that fails the check is a reason to stop, not to swap keys.

Releases from v0.0.14 on also carry a Morphe signature, and that one Morphe Manager does check. Manager shows the signer when you add or update the source, and it should read `46a2 ea94 21d7 b269`. From then on it remembers that key and refuses an update signed by any other key, or by none. The full public key is in [`morphe-signing.pub`](morphe-signing.pub).

## Building from source

You need JDK 21 and the Android SDK. No GitHub token.

```bash
./gradlew :patches:generatePatchesList
./gradlew :patches:buildAndroid
```

The bundle lands in `patches/build/release/patches-<version>.mpp`, beside its SHA-256 and a CycloneDX SBOM. Run `generatePatchesList` before `buildAndroid`, or the bundle loses its Android payload. `./gradlew :patches:test :extensions:pinterest:test` runs the quick tests. The ones that open real Pinterest APKs are `./gradlew :patches:fixtureTest`, and they need `HUSHPINTEREST_FIXTURE_DIR` set to a folder holding every APK named in `AppCompatibilities.kt`.

Where things live:

- `patches/src/main/kotlin/app/morphe/patches/pinterest/` holds the patches, grouped as ads, actions, privacy, ui, notifications and misc. `patches/src/main/kotlin/app/morphe/patches/shared/compat/AppCompatibilities.kt` names the supported build.
- `extensions/pinterest/` is the Java code that runs inside Pinterest: the settings screen, downloads and the helpers behind each switch. `extensions/shared/library/` has the shared settings code, and its `src/main/l10n/` folder holds one `.tsv` file per translation. The build turns those into code and stops with the file and line if a row is broken.
- `buildSrc/` is the build's own code: the translation tables above, and the date stamp, signature and list of libraries that go with each bundle.
- `patches-list.json` is the generated patch catalog, and this README's patch table has to match it. `patches-bundle.json` is the index Morphe Manager reads, and it only changes at release time.
- `docs/` has the maintainer notes on Pinterest 14.39.0, starting from the [app map](docs/pinterest-14.39.0-factory-map.md) and the [factory app audit](docs/pinterest-14.39.0-audit.md).
- `scripts/` has the push checks, the device helpers and the release scripts in `scripts/release/`.

## Where the patches come from

| Source | What came from it |
|---|---|
| [SysAdminDoc/HushTelegram](https://github.com/SysAdminDoc/HushTelegram) at `8c54a1d` | The Gradle build, the shared extension library with its settings screen, diagnostics, pause and backup, the bytecode helpers, and the checks that apply every patch to a real APK before a release. Most of that came to HushTelegram from [HushThreads](https://github.com/SysAdminDoc/HushThreads) and [Hushfacebook](https://github.com/SysAdminDoc/Hushfacebook). |
| [Morphe](https://github.com/MorpheApp) and [ReVanced](https://gitlab.com/ReVanced/revanced-patches) | The patcher and the patch template. Everything above grew from their code. |

The Pinterest patches were written for this project by reading Pinterest itself. Every source file says where it came from in its header, and [provenance.json](provenance.json) maps each file to the project and commit it came from, with its license. The [source ledger](sources/pinterest-sources.json) records the other Pinterest projects reviewed for research. None of their Pinterest code has been adopted.

## License

[GPL-3.0](LICENSE), with the Morphe section 7 notices carried in [NOTICE](NOTICE). Pinterest is a trademark of Pinterest, Inc. HushPinterest isn't made by or connected with Pinterest.
