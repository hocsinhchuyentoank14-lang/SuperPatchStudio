package io.superpatch.studio.sample

/**
 * Target Meta applications supported by SuperPatch Studio v2.0.10.
 */
enum class TargetApp(val id: String, val packageName: String, val displayName: String) {
    FACEBOOK("facebook", "com.facebook.katana", "Facebook"),
    MESSENGER("messenger", "com.facebook.orca", "Messenger"),
    INSTAGRAM("instagram", "com.instagram.android", "Instagram"),
    THREADS("threads", "com.instagram.barcelona", "Threads")
}

/**
 * Hardware/device spoof profiles used to unlock tablet & foldable layouts cleanly.
 */
enum class DeviceProfile(val id: String, val label: String) {
    TAB_S10_ULTRA("tabs10u", "Galaxy Tab S10 Ultra"),
    Z_FOLD7("fold7", "Galaxy Z Fold7"),
    NONE("none", "Keep Original")
}

/**
 * Output packaging & installation strategies supported in Studio.
 */
enum class InstallMode {
    STANDALONE_APK,
    SPLIT_XAPK,
    SPLIT_APKS,
    ROOT_MOUNT
}

/**
 * 1-tap curated layout presets.
 */
enum class QuickPreset(val id: String) {
    TABLET_OPTIMAL("tablet_optimal"),
    COMPACT_FLAT("compact_flat"),
    Z_FOLD7("z_fold7"),
    CUSTOM("custom")
}

/**
 * Unified, immutable patch configuration state for all 4 Meta apps.
 *
 * v2.0.10 defaults:
 * - [forceDynamicDexScan] defaults to `true` so Studio automatically adapts to newer builds.
 * - Hardware Keyboard Enter-to-Send is enabled across all 4 apps (`Shift+Enter` keeps newline).
 */
data class AppPatchConfig(
    val preset: QuickPreset = QuickPreset.TABLET_OPTIMAL,
    val deviceProfile: DeviceProfile = DeviceProfile.TAB_S10_ULTRA,
    val installMode: InstallMode = InstallMode.STANDALONE_APK,
    val forceDynamicDexScan: Boolean = true,

    // Facebook Tablet & Side-Sheet options
    val fbEnableTabletUi: Boolean = true,
    val fbFeedWidthDp: Int = 620,
    val fbEnableMessengerSidePane: Boolean = true,
    val fbSidePaneBreakpointDp: Int = 840,
    val fbSidePaneWidthDp: Int = 360,
    val fbSidePaneDefaultExpanded: Boolean = true,
    val fbEnableResizableSidePane: Boolean = true,
    val fbEnableCompactSearch: Boolean = true,
    val fbSearchModalWidthDp: Int = 600,
    val fbEnableCompactComposer: Boolean = true,
    val fbComposerModalWidthDp: Int = 600,
    val fbEnableSharePopover: Boolean = true,
    val fbSharePopoverWidthDp: Int = 480,
    val fbSharePopoverMaxHeightDp: Int = 700,
    val fbEnableCompactPost: Boolean = true,
    val fbPostModalWidthDp: Int = 680,
    val fbEnableBorderlessNewPost: Boolean = true,
    val fbEnableWideStoriesTray: Boolean = true,
    val fbEnableEnterToSend: Boolean = true,

    // Messenger 2-Pane options
    val msgrEnableTwoPane: Boolean = true,
    val msgrBreakpointDp: Int = 720,
    val msgrLeftPanePercent: Int = 35,
    val msgrMinLeftPaneDp: Int = 320,
    val msgrMaxLeftPaneDp: Int = 420,
    val msgrCustomDpi: Int = 0,
    val msgrFontScalePercent: Int = 100,
    val msgrEnableActiveHighlight: Boolean = true,
    val msgrUnlockPortrait: Boolean = true,
    val msgrEnableSmartIme: Boolean = true,
    val msgrEnableEnterToSend: Boolean = true,

    // Instagram Large Screen & Direct Panel options
    val igEnableLargeScreen: Boolean = true,
    val igEnableChatPanel: Boolean = true,
    val igChatPanelDefaultCollapsed: Boolean = false,
    val igEnableReelsStoriesFraming: Boolean = true,
    val igDpiScalePercent: Int = 87,
    val igFeedMaxWidthDp: Int = 560,
    val igChatPanelWidthDp: Int = 360,
    val igGridColsLandscape: Int = 5,
    val igGridColsPortrait: Int = 4,
    val igEnableEnterToSend: Boolean = true,

    // Threads Tablet UI options
    val thEnableTabletUi: Boolean = true,
    val thSidebarBreakpointDp: Int = 600,
    val thFeedWidthDp: Int = 640,
    val thEnableCompactSheets: Boolean = true,
    val thSheetWidthDp: Int = 560,
    val thEnableEnterToSend: Boolean = true
) {
    /**
     * Returns a safely bounded copy guaranteeing valid dp/percentage ranges.
     */
    fun validated(): AppPatchConfig {
        val minLeft = msgrMinLeftPaneDp.coerceIn(260, 380)
        val maxLeft = msgrMaxLeftPaneDp.coerceIn(maxOf(360, minLeft), 520)
        return copy(
            fbFeedWidthDp = fbFeedWidthDp.coerceIn(420, 900),
            fbSidePaneBreakpointDp = fbSidePaneBreakpointDp.coerceIn(600, 1200),
            fbSidePaneWidthDp = fbSidePaneWidthDp.coerceIn(260, 520),
            fbSearchModalWidthDp = fbSearchModalWidthDp.coerceIn(460, 760),
            fbComposerModalWidthDp = fbComposerModalWidthDp.coerceIn(460, 760),
            fbSharePopoverWidthDp = fbSharePopoverWidthDp.coerceIn(360, 640),
            fbSharePopoverMaxHeightDp = fbSharePopoverMaxHeightDp.coerceIn(480, 860),
            fbPostModalWidthDp = fbPostModalWidthDp.coerceIn(520, 900),

            msgrBreakpointDp = msgrBreakpointDp.coerceIn(500, 1000),
            msgrLeftPanePercent = msgrLeftPanePercent.coerceIn(25, 50),
            msgrMinLeftPaneDp = minLeft,
            msgrMaxLeftPaneDp = maxLeft,
            msgrCustomDpi = if (msgrCustomDpi <= 0) 0 else msgrCustomDpi.coerceIn(200, 480),
            msgrFontScalePercent = msgrFontScalePercent.coerceIn(85, 130),

            igDpiScalePercent = igDpiScalePercent.coerceIn(75, 100),
            igFeedMaxWidthDp = igFeedMaxWidthDp.coerceIn(480, 760),
            igChatPanelWidthDp = igChatPanelWidthDp.coerceIn(300, 480),
            igGridColsLandscape = igGridColsLandscape.coerceIn(3, 6),
            igGridColsPortrait = igGridColsPortrait.coerceIn(3, 5),

            thSidebarBreakpointDp = thSidebarBreakpointDp.coerceIn(540, 960),
            thFeedWidthDp = thFeedWidthDp.coerceIn(480, 900),
            thSheetWidthDp = thSheetWidthDp.coerceIn(420, 760)
        )
    }

    /**
     * Applies a 1-tap curated preset tuned for a specific [TargetApp].
     */
    fun applyPreset(app: TargetApp, targetPreset: QuickPreset): AppPatchConfig {
        if (targetPreset == QuickPreset.CUSTOM) return copy(preset = QuickPreset.CUSTOM)
        return when (app) {
            TargetApp.FACEBOOK -> when (targetPreset) {
                QuickPreset.TABLET_OPTIMAL -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    fbFeedWidthDp = 620,
                    fbSidePaneBreakpointDp = 840,
                    fbSidePaneWidthDp = 360,
                    fbSidePaneDefaultExpanded = true,
                    fbSharePopoverWidthDp = 480,
                    fbSharePopoverMaxHeightDp = 700,
                    fbEnableEnterToSend = true
                )
                QuickPreset.COMPACT_FLAT -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    fbFeedWidthDp = 560,
                    fbSidePaneBreakpointDp = 800,
                    fbSidePaneWidthDp = 340,
                    fbSidePaneDefaultExpanded = false,
                    fbSharePopoverWidthDp = 440,
                    fbSharePopoverMaxHeightDp = 620,
                    fbEnableEnterToSend = true
                )
                QuickPreset.Z_FOLD7 -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.Z_FOLD7,
                    fbFeedWidthDp = 560,
                    fbSidePaneBreakpointDp = 640,
                    fbSidePaneWidthDp = 310,
                    fbSidePaneDefaultExpanded = false,
                    fbSharePopoverWidthDp = 420,
                    fbSharePopoverMaxHeightDp = 600,
                    fbEnableEnterToSend = true
                )
                QuickPreset.CUSTOM -> this
            }

            TargetApp.MESSENGER -> when (targetPreset) {
                QuickPreset.TABLET_OPTIMAL -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    msgrBreakpointDp = 720,
                    msgrLeftPanePercent = 35,
                    msgrMinLeftPaneDp = 320,
                    msgrMaxLeftPaneDp = 420,
                    msgrCustomDpi = 0,
                    msgrFontScalePercent = 100,
                    msgrEnableEnterToSend = true
                )
                QuickPreset.COMPACT_FLAT -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    msgrBreakpointDp = 640,
                    msgrLeftPanePercent = 32,
                    msgrMinLeftPaneDp = 280,
                    msgrMaxLeftPaneDp = 380,
                    msgrCustomDpi = 280,
                    msgrFontScalePercent = 95,
                    msgrEnableEnterToSend = true
                )
                QuickPreset.Z_FOLD7 -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.Z_FOLD7,
                    msgrBreakpointDp = 580,
                    msgrLeftPanePercent = 38,
                    msgrMinLeftPaneDp = 270,
                    msgrMaxLeftPaneDp = 380,
                    msgrCustomDpi = 0,
                    msgrFontScalePercent = 100,
                    msgrEnableEnterToSend = true
                )
                QuickPreset.CUSTOM -> this
            }

            TargetApp.INSTAGRAM -> when (targetPreset) {
                QuickPreset.TABLET_OPTIMAL -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    igChatPanelDefaultCollapsed = false,
                    igDpiScalePercent = 87,
                    igFeedMaxWidthDp = 560,
                    igChatPanelWidthDp = 360,
                    igGridColsLandscape = 5,
                    igGridColsPortrait = 4,
                    igEnableEnterToSend = true
                )
                QuickPreset.COMPACT_FLAT -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    igChatPanelDefaultCollapsed = true,
                    igDpiScalePercent = 85,
                    igFeedMaxWidthDp = 520,
                    igChatPanelWidthDp = 330,
                    igGridColsLandscape = 5,
                    igGridColsPortrait = 3,
                    igEnableEnterToSend = true
                )
                QuickPreset.Z_FOLD7 -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.Z_FOLD7,
                    igChatPanelDefaultCollapsed = true,
                    igDpiScalePercent = 90,
                    igFeedMaxWidthDp = 520,
                    igChatPanelWidthDp = 320,
                    igGridColsLandscape = 4,
                    igGridColsPortrait = 3,
                    igEnableEnterToSend = true
                )
                QuickPreset.CUSTOM -> this
            }

            TargetApp.THREADS -> when (targetPreset) {
                QuickPreset.TABLET_OPTIMAL -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    thSidebarBreakpointDp = 600,
                    thFeedWidthDp = 640,
                    thSheetWidthDp = 560,
                    thEnableEnterToSend = true
                )
                QuickPreset.COMPACT_FLAT -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.TAB_S10_ULTRA,
                    thSidebarBreakpointDp = 580,
                    thFeedWidthDp = 560,
                    thSheetWidthDp = 480,
                    thEnableEnterToSend = true
                )
                QuickPreset.Z_FOLD7 -> copy(
                    preset = targetPreset,
                    deviceProfile = DeviceProfile.Z_FOLD7,
                    thSidebarBreakpointDp = 560,
                    thFeedWidthDp = 560,
                    thSheetWidthDp = 500,
                    thEnableEnterToSend = true
                )
                QuickPreset.CUSTOM -> this
            }
        }.validated()
    }
}
