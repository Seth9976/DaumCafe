package net.daum.android.cafe.util.setting;

import java.util.Set;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;

public final class j {
    public static final int $stable;
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String[] getBooleanNamesFromMigrateBy(String s) {
        A.checkNotNullParameter(s, "userId");
        return new String[]{"isPushSetting_" + s, "pushKeywordFeed_" + s, "hotplyAlim_" + s, "hotplyAlimTutial_" + s, "pushBbsFeed_" + s, "pushUserFeed_" + s, "pushBbsAlim_" + s, "pushUserAlim_" + s, "pushInterestFeed_" + s, "previewNotice_" + s, "wakelockNotice_" + s, "isWriteScrapSetting_" + s, "isWriteCopySetting_" + s, "isOriginalImageSettinf_" + s, "isSlideArticleSetting" + s, "articleFontBold" + s, "articleTitleReduce" + s, "contentOnly" + s, "autoFlashPlaySetting" + s, "isReadAllowPreviewSetting_" + s, "isHideNoticeSetting_" + s, "isReadRolecodeSetting_" + s, "isHideRecentBoard" + s, "memoLongPressTutorial_" + s, "isUpdateApp" + s, "isUsingSearchHistory" + s, "tabMyFeedBadgeIsOn" + s, "tabMyNoticeBadgeIsOn" + s, "notiWakeLockMigrateSettingIs" + s, "JOINED_ANY_CAFE_" + s};
    }

    public final String[] getBooleanNamesToMigrate() {
        return new String[]{"isPushSetting", "pushKeywordFeed", "hotplyAlim", "hotplyAlimTutial", "pushBbsFeed", "pushUserFeed", "pushBbsAlim", "pushUserAlim", "pushInterestFeed", "previewNotice", "wakelockNotice", "isWriteScrapSetting", "isWriteCopySetting", "isOriginalImageSettinf", "isSlideArticleSetting", "articleFontBold", "articleTitleReduce", "contentOnly", "autoFlashPlaySetting", "isReadAllowPreviewSetting", "isHideNoticeSetting", "isReadRolecodeSetting", "isHideRecentBoard", "memoLongPressTutorial", "isUpdateApp", "isUsingSearchHistory", "tabMyFeedBadgeIsOn", "tabMyNoticeBadgeIsOn", "notiWakeLockMigrateSettingIs", "JOINED_ANY_CAFE"};
    }

    public final String[] getIntNamesFromMigrateBy(String s) {
        A.checkNotNullParameter(s, "userId");
        return new String[]{"isWriteAttachImageSetting_" + s, "articleImageSize" + s, "articleFontSize" + s, "commentFontSize" + s, "articleTitleFontSize" + s, "apphomeJsonVersion" + s};
    }

    public final String[] getIntNamesToMigrate() {
        return new String[]{"isWriteAttachImageSetting", "articleImageSize", "articleFontSize", "commentFontSize", "articleTitleFontSize", "apphomeJsonVersion"};
    }

    public final Set getKeysToMigrateBy(String s) {
        A.checkNotNullParameter(s, "userId");
        return s.length() == 0 ? T0.setOf(new String[]{"isMyCafeDefaultTabSetting", "nightMode", "isLockScreenSetting", "lockScreenEncryptedPw", "isFirstUsePrivate", "isLockFingerPrintSetting", "isLockFingerPrintFirstTimeSetting", "useCustomizeFontPath", "useCustomizeFontName", "homeAnimationSetting", "homeAnimationEffect", "appLatestNoticeURL", "popularListModeCurrentState", "noticeCafeActionCount", "noticeNewArticleCount", "noticeChatCount", "initInfo", "appHomeDefaultImageSize", "appHomeDefaultImageId", "tabHomeBadgeIsOn", "tabMyCafeBadgeIsOn", "tabPopularBadgeIsOn", "tabSettingBadgeIsOn", "appLatestVersionCode", "searchRecentKeywordsIsOn", "fanCafeFirstCheerupIs", "FIRST_FEED_ID", "isLockScreenActive", "appDisplayLanguage", "appUpdateVersionCode", "closeEventToday", "closeEventToday", "gcmTokenString", "POPULAR_LIST_SHOWN", "appHomePopularTabShowed", "myProfileArticleClosed", "settingNewIconHide", "SF_DOWNLOAD_PATH_MIGRATION_KEY"}) : T0.setOf(new String[]{"isPushSetting_" + s, "pushKeywordFeed_" + s, "hotplyAlim_" + s, "hotplyAlimTutial_" + s, "pushBbsFeed_" + s, "pushUserFeed_" + s, "pushBbsAlim_" + s, "pushUserAlim_" + s, "pushInterestFeed_" + s, "previewNotice_" + s, "wakelockNotice_" + s, "isWriteScrapSetting_" + s, "isWriteCopySetting_" + s, "isWriteAttachImageSetting_" + s, "isOriginalImageSettinf_" + s, "articleImageSize" + s, "isSlideArticleSetting" + s, "articleFontBold" + s, "articleTitleReduce" + s, "articleFontSize" + s, "commentFontSize" + s, "contentOnly" + s, "autoFlashPlaySetting" + s, "isReadAllowPreviewSetting_" + s, "isHideNoticeSetting_" + s, "isReadRolecodeSetting_" + s, "articleTitleFontSize" + s, "isHideRecentBoard" + s, "memoLongPressTutorial_" + s, "isUpdateApp" + s, "isUsingSearchHistory" + s, "tabMyFeedBadgeIsOn" + s, "tabMyNoticeBadgeIsOn" + s, "notiWakeLockMigrateSettingIs" + s, "JOINED_ANY_CAFE_" + s, "apphomeJsonVersion" + s, "apphomeJsonString" + s, "LAST_SENT_TIME_SETTING_LOG" + s, "LAST_SENT_TIME_EMPTY_TOKEN" + s});
    }

    public final String[] getLongNamesFromMigrateBy(String s) {
        A.checkNotNullParameter(s, "userId");
        return new String[]{"LAST_SENT_TIME_SETTING_LOG" + s, "LAST_SENT_TIME_EMPTY_TOKEN" + s};
    }

    public final String[] getLongNamesToMigrate() {
        return new String[]{"LAST_SENT_TIME_SETTING_LOG", "LAST_SENT_TIME_EMPTY_TOKEN"};
    }

    public final String[] getStringNamesFromMigrateBy(String s) {
        A.checkNotNullParameter(s, "userId");
        return new String[]{"apphomeJsonString" + s};
    }

    public final String[] getStringNamesToMigrate() {
        return new String[]{"apphomeJsonString"};
    }
}

