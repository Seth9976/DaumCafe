package net.daum.android.cafe.util.setting;

import B.e;
import com.google.gson.JsonSyntaxException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class SettingManager {
    public static final int $stable;
    public static final SettingManager INSTANCE;

    static {
        SettingManager.INSTANCE = new SettingManager();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final Object clearInitInfoObject(d d0) {
        DataStoreManager.removeString("initInfo");
        return L.INSTANCE;
    }

    public final Object completeMigrationForKey(String s, d d0) {
        Object object0 = DataStoreManager.INSTANCE.put(r.INSTANCE + ".SEARCH_MIGRATION_KEYWORD_" + s, true, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    // 去混淆评级： 低(20)
    public final String customizeFileFontPathOrEmpty() {
        return SettingManager.isUseCustomizeFont() ? e.o("file://", V.getUserFontDir().getAbsolutePath(), "/") : "";
    }

    public final Object firstTokenOfOcafeMainFeed(d d0) {
        net.daum.android.cafe.util.setting.SettingManager.firstTokenOfOcafeMainFeed.1 settingManager$firstTokenOfOcafeMainFeed$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.SettingManager.firstTokenOfOcafeMainFeed.1) {
            settingManager$firstTokenOfOcafeMainFeed$10 = (net.daum.android.cafe.util.setting.SettingManager.firstTokenOfOcafeMainFeed.1)d0;
            int v = settingManager$firstTokenOfOcafeMainFeed$10.label;
            if((v & 0x80000000) == 0) {
                settingManager$firstTokenOfOcafeMainFeed$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SettingManager.this = settingManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SettingManager.this.firstTokenOfOcafeMainFeed(this);
                    }
                };
            }
            else {
                settingManager$firstTokenOfOcafeMainFeed$10.label = v ^ 0x80000000;
            }
        }
        else {
            settingManager$firstTokenOfOcafeMainFeed$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SettingManager.this = settingManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SettingManager.this.firstTokenOfOcafeMainFeed(this);
                }
            };
        }
        Object object0 = settingManager$firstTokenOfOcafeMainFeed$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(settingManager$firstTokenOfOcafeMainFeed$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                settingManager$firstTokenOfOcafeMainFeed$10.label = 1;
                object0 = DataStoreManager.INSTANCE.getString("firstTokenOfOcafeMainFeed", "", settingManager$firstTokenOfOcafeMainFeed$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return ((CharSequence)object0).length() == 0 ? null : ((CharSequence)object0);
    }

    public static final int getAppLatestVersionCode() {
        return DataStoreManager.getIntSync("appLatestVersionCode", 6050101);
    }

    public static void getAppLatestVersionCode$annotations() {
    }

    public static final int getArticleFontSizeSetting() {
        return UserDataStoreManager.getIntSync("articleFontSize", 1);
    }

    public static void getArticleFontSizeSetting$annotations() {
    }

    public static final int getArticleImageSize() {
        return UserDataStoreManager.getIntSync("articleImageSize", 1);
    }

    public static void getArticleImageSize$annotations() {
    }

    public static final int getArticleTitleFontSizeSP() {
        return 17 - SettingManager.getArticleTitleFontSizeSetting();
    }

    public static void getArticleTitleFontSizeSP$annotations() {
    }

    public static final int getArticleTitleFontSizeSetting() {
        return UserDataStoreManager.getIntSync("articleTitleFontSize", 1);
    }

    public static void getArticleTitleFontSizeSetting$annotations() {
    }

    public static final int getCommentFontSizeSetting() {
        return UserDataStoreManager.getIntSync("commentFontSize", 1);
    }

    public static void getCommentFontSizeSetting$annotations() {
    }

    public static final String getCustomFontName() {
        return DataStoreManager.getStringSync("useCustomizeFontName", "");
    }

    public static void getCustomFontName$annotations() {
    }

    public static final String getCustomiseFontPath() {
        return DataStoreManager.getStringSync("useCustomizeFontPath", "");
    }

    public static void getCustomiseFontPath$annotations() {
    }

    public final DevMode getDevMode() {
        String s = DataStoreManager.getStringSync("devMode", DevMode.Companion.default().toString());
        return DevMode.Companion.valueOfOrDefault(s, DevMode.PRODUCTION);
    }

    public static final String getFirstFeedId() {
        return UserDataStoreManager.INSTANCE.getStringSync("FIRST_FEED_ID", "");
    }

    public final Object getFirstFeedId(d d0) {
        return UserDataStoreManager.INSTANCE.getString("FIRST_FEED_ID", "", d0);
    }

    @f
    public static void getFirstFeedId$annotations() {
    }

    public static final String getHomeAnimationEffectSync() {
        return DataStoreManager.getStringSync("homeAnimationEffect", "");
    }

    public static final InitInfo getInitInfoObjectSync() {
        try {
            return (InitInfo)new com.google.gson.d().fromJson(DataStoreManager.getStringSync("initInfo", ""), InitInfo.class);
        }
        catch(JsonSyntaxException unused_ex) {
            return null;
        }
    }

    public static final String getLastReceivedNoticeGroup() {
        return UserDataStoreManager.INSTANCE.getStringSync("tabLastReceivedMyNoticeGroup", "CAFE");
    }

    @f
    public static void getLastReceivedNoticeGroup$annotations() {
    }

    public final String getLastReceivedNoticeType() {
        return UserDataStoreManager.INSTANCE.getStringSync("tabLastReceivedMyNoticeType", "UNDEFINED");
    }

    public static final String getLatestNoticeURL() {
        return DataStoreManager.getStringSync("appLatestNoticeURL");
    }

    public static void getLatestNoticeURL$annotations() {
    }

    public static final String getLockScreenEncryptedPassword() {
        return DataStoreManager.getStringSync("lockScreenEncryptedPw");
    }

    public static void getLockScreenEncryptedPassword$annotations() {
    }

    // 去混淆评级： 低(20)
    public final MainTab getMainStartTab() {
        return LoginFacade.INSTANCE.isLoggedIn() ? MainTab.Companion.valueOfOrDefault(DataStoreManager.getStringSync("homeMainStartTab", MainTab.HOME.toString()), MainTab.HOME) : MainTab.Companion.valueOfOrDefault(MainTab.HOME.toString(), MainTab.HOME);
    }

    public final MyCafeTab getMyCafeDefaultTab() {
        String s = DataStoreManager.getStringSync("myCafeDefaultTabString", MyCafeTab.CAFE.toString());
        return MyCafeTab.Companion.valueOfOrDefault(s, MyCafeTab.CAFE);
    }

    public static final int getMyFeedDefaultTab() {
        return DataStoreManager.getIntSync("isMyFeedDefaultTabSetting", MyFeedTab.SUBSCRIBE.ordinal());
    }

    public static void getMyFeedDefaultTab$annotations() {
    }

    public static final int getNightMode() {
        SettingManager.INSTANCE.getClass();
        return DataStoreManager.getIntSync("nightMode", !h0.INSTANCE.isSupportSystemNightMode());
    }

    public static void getNightMode$annotations() {
    }

    public static final int getNoticeCafeActionCount() {
        return DataStoreManager.getIntSync("noticeCafeActionCount", 0);
    }

    public static void getNoticeCafeActionCount$annotations() {
    }

    public static final int getNoticeChatCount() {
        return DataStoreManager.getIntSync("noticeChatCount", 0);
    }

    public static void getNoticeChatCount$annotations() {
    }

    public static final int getNoticeOcafeActionCount() {
        return DataStoreManager.getIntSync("noticeOcafeActionCount", 0);
    }

    public static void getNoticeOcafeActionCount$annotations() {
    }

    public static final boolean getUseHistory() {
        return DataStoreManager.getBooleanSync("useHistorySetting", true);
    }

    public static void getUseHistory$annotations() {
    }

    public static final boolean getUseMockServerDummyData() {
        return DataStoreManager.getBooleanSync("useDummyData", false);
    }

    public static void getUseMockServerDummyData$annotations() {
    }

    public static final PhotoSize getWriteAttachImageSetting() {
        SettingManager.INSTANCE.getClass();
        String s = UserDataStoreManager.INSTANCE.getStringSync("writeAttachImageString", PhotoSize.STANDARD.toString());
        return PhotoSize.Companion.valueOfOrDefault(s, PhotoSize.STANDARD);
    }

    public static void getWriteAttachImageSetting$annotations() {
    }

    public static final boolean isAllowPreviewSetting() {
        return UserDataStoreManager.getBooleanSync("isReadAllowPreviewSetting", true);
    }

    public static void isAllowPreviewSetting$annotations() {
    }

    public static final boolean isBoldFontSetting() {
        return UserDataStoreManager.getBooleanSync("articleFontBold", false);
    }

    public static void isBoldFontSetting$annotations() {
    }

    public static final boolean isContentOnlySetting() {
        return UserDataStoreManager.getBooleanSync("contentOnly", false);
    }

    public static void isContentOnlySetting$annotations() {
    }

    public static final boolean isFirstFingerprintAuth() {
        return DataStoreManager.getBooleanSync("isLockFingerPrintFirstTimeSetting", true);
    }

    public static void isFirstFingerprintAuth$annotations() {
    }

    public static final boolean isFirstPrivateSetting() {
        return DataStoreManager.getBooleanSync("isFirstUsePrivate", true);
    }

    public static void isFirstPrivateSetting$annotations() {
    }

    public static final boolean isHideNoticeSetting() {
        return UserDataStoreManager.getBooleanSync("isHideNoticeSetting", false);
    }

    public static void isHideNoticeSetting$annotations() {
    }

    public static final boolean isHideRecentBoardSetting() {
        return UserDataStoreManager.getBooleanSync("isHideRecentBoard", false);
    }

    public static void isHideRecentBoardSetting$annotations() {
    }

    public static final boolean isHotplyTutorialClosed() {
        return UserDataStoreManager.getBooleanSync("hotplyAlimTutial", false);
    }

    public static void isHotplyTutorialClosed$annotations() {
    }

    public static final boolean isLockScreenSetting() {
        return DataStoreManager.getBooleanSync("isLockScreenSetting", false);
    }

    public static void isLockScreenSetting$annotations() {
    }

    public static final boolean isLockScreenUseFingerPrint() {
        return DataStoreManager.getBooleanSync("isLockFingerPrintSetting", false);
    }

    public static void isLockScreenUseFingerPrint$annotations() {
    }

    public static final boolean isMemoLongPressTutorialClosed() {
        return UserDataStoreManager.getBooleanSync("memoLongPressTutorial", false);
    }

    public static void isMemoLongPressTutorialClosed$annotations() {
    }

    public final Object isMigrationCompleteForKey(String s, d d0) {
        return DataStoreManager.getBoolean((r.INSTANCE + ".SEARCH_MIGRATION_KEYWORD_" + s), false, d0);
    }

    public static final boolean isNotiPreviewSetting() {
        return UserDataStoreManager.getBooleanSync("previewNotice", true);
    }

    public static void isNotiPreviewSetting$annotations() {
    }

    public static final boolean isNotiWakeLockSetting() {
        return UserDataStoreManager.getBooleanSync("wakelockNotice", true);
    }

    public static void isNotiWakeLockSetting$annotations() {
    }

    public static final boolean isOriginalImageSetting() {
        return UserDataStoreManager.getBooleanSync("isOriginalImageSettinf", true);
    }

    public static void isOriginalImageSetting$annotations() {
    }

    public static final boolean isPushBbsAlim() {
        return UserDataStoreManager.getBooleanSync("pushBbsAlim", true);
    }

    public static void isPushBbsAlim$annotations() {
    }

    public static final boolean isPushBbsFeed() {
        return UserDataStoreManager.getBooleanSync("pushBbsFeed", true);
    }

    public static void isPushBbsFeed$annotations() {
    }

    public static final boolean isPushHotply() {
        return UserDataStoreManager.getBooleanSync("hotplyAlim", true);
    }

    public static void isPushHotply$annotations() {
    }

    public static final boolean isPushInterestFeed() {
        return UserDataStoreManager.getBooleanSync("pushInterestFeed", true);
    }

    public static void isPushInterestFeed$annotations() {
    }

    public static final boolean isPushKeywordFeed() {
        return UserDataStoreManager.getBooleanSync("pushKeywordFeed", true);
    }

    public static void isPushKeywordFeed$annotations() {
    }

    public static final boolean isPushOtableNewPost() {
        return UserDataStoreManager.getBooleanSync("pushOtableNewPost", true);
    }

    public static void isPushOtableNewPost$annotations() {
    }

    public static final boolean isPushSetting() {
        return UserDataStoreManager.getBooleanSync("isPushSetting", true);
    }

    public static void isPushSetting$annotations() {
    }

    public static final boolean isPushUserAlim() {
        return UserDataStoreManager.getBooleanSync("pushUserAlim", true);
    }

    public static void isPushUserAlim$annotations() {
    }

    public static final boolean isPushUserFeed() {
        return UserDataStoreManager.getBooleanSync("pushUserFeed", true);
    }

    public static void isPushUserFeed$annotations() {
    }

    public static final boolean isReadRolecodeSetting() {
        return UserDataStoreManager.getBooleanSync("isReadRolecodeSetting", false);
    }

    public static void isReadRolecodeSetting$annotations() {
    }

    public static final boolean isReduceTitleSizeSetting() {
        return UserDataStoreManager.getBooleanSync("articleTitleReduce", false);
    }

    public static void isReduceTitleSizeSetting$annotations() {
    }

    public static final boolean isSearchRecentKeywordOn() {
        return DataStoreManager.getBooleanSync("searchRecentKeywordsIsOn", true);
    }

    public static void isSearchRecentKeywordOn$annotations() {
    }

    public static final boolean isSettingBadgeOn() {
        return DataStoreManager.getBooleanSync("tabSettingBadgeIsOn", false);
    }

    public static void isSettingBadgeOn$annotations() {
    }

    public static final boolean isSlideArticleSetting() {
        return UserDataStoreManager.getBooleanSync("isSlideArticleSetting", true);
    }

    public static void isSlideArticleSetting$annotations() {
    }

    public static final boolean isUseCustomizeFont() {
        return !A.areEqual(SettingManager.getCustomiseFontPath(), "");
    }

    public static void isUseCustomizeFont$annotations() {
    }

    public static final boolean isUseHomeAnimation() {
        return DataStoreManager.getBooleanSync("homeAnimationSetting", true);
    }

    public static void isUseHomeAnimation$annotations() {
    }

    public static final boolean isUsingSearchHistory() {
        return UserDataStoreManager.getBooleanSync("isUsingSearchHistory", true);
    }

    public static void isUsingSearchHistory$annotations() {
    }

    public static final boolean isWriteCopySetting() {
        return UserDataStoreManager.getBooleanSync("isWriteCopySetting", true);
    }

    public static void isWriteCopySetting$annotations() {
    }

    public static final boolean isWriteScrapSetting() {
        return UserDataStoreManager.getBooleanSync("isWriteScrapSetting", true);
    }

    public static void isWriteScrapSetting$annotations() {
    }

    public final Object postsTypeOfOcafeMainFeed(d d0) {
        net.daum.android.cafe.util.setting.SettingManager.postsTypeOfOcafeMainFeed.1 settingManager$postsTypeOfOcafeMainFeed$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.SettingManager.postsTypeOfOcafeMainFeed.1) {
            settingManager$postsTypeOfOcafeMainFeed$10 = (net.daum.android.cafe.util.setting.SettingManager.postsTypeOfOcafeMainFeed.1)d0;
            int v = settingManager$postsTypeOfOcafeMainFeed$10.label;
            if((v & 0x80000000) == 0) {
                settingManager$postsTypeOfOcafeMainFeed$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        SettingManager.this = settingManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SettingManager.this.postsTypeOfOcafeMainFeed(this);
                    }
                };
            }
            else {
                settingManager$postsTypeOfOcafeMainFeed$10.label = v ^ 0x80000000;
            }
        }
        else {
            settingManager$postsTypeOfOcafeMainFeed$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    SettingManager.this = settingManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SettingManager.this.postsTypeOfOcafeMainFeed(this);
                }
            };
        }
        Object object0 = settingManager$postsTypeOfOcafeMainFeed$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(settingManager$postsTypeOfOcafeMainFeed$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                settingManager$postsTypeOfOcafeMainFeed$10.label = 1;
                object0 = DataStoreManager.INSTANCE.getString("postsTypeOfOcafeMainFeed", "", settingManager$postsTypeOfOcafeMainFeed$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return ((CharSequence)object0).length() == 0 ? null : ((CharSequence)object0);
    }

    public static final void reset() {
        DataStoreManager.clear();
        UserDataStoreManager.INSTANCE.clear();
    }

    public static final void setAllowPreviewSetting(boolean z) {
        UserDataStoreManager.putSync("isReadAllowPreviewSetting", z);
    }

    public static final void setAppLatestVersionCode(int v) {
        DataStoreManager.putSync("appLatestVersionCode", v);
    }

    public static final void setArticleFontSizeSetting(int v) {
        UserDataStoreManager.putSync("articleFontSize", v);
    }

    public static final void setArticleImageSize(int v) {
        UserDataStoreManager.putSync("articleImageSize", v);
    }

    public static final void setArticleTitleFontSizeSetting(int v) {
        UserDataStoreManager.putSync("articleTitleFontSize", v);
    }

    public static final void setBoldFontSetting(boolean z) {
        UserDataStoreManager.putSync("articleFontBold", z);
    }

    public static final void setClosedFirstFingerprintAuth() {
        DataStoreManager.putSync("isLockFingerPrintFirstTimeSetting", false);
    }

    public static final void setCommentFontSizeSetting(int v) {
        UserDataStoreManager.putSync("commentFontSize", v);
    }

    public static final void setContentOnlySetting(boolean z) {
        UserDataStoreManager.putSync("contentOnly", z);
    }

    public static final void setCustomFontName(String s) {
        A.checkNotNullParameter(s, "value");
        DataStoreManager.putSync("useCustomizeFontName", s);
    }

    public static final void setCustomiseFontPath(String s) {
        A.checkNotNullParameter(s, "value");
        DataStoreManager.putSync("useCustomizeFontPath", s);
    }

    public static final void setDetailedSearchTooltipHide() {
        DataStoreManager.putSync("showDetailedSearchTooltipOnce", false);
    }

    public final void setDevMode(DevMode devMode0) {
        A.checkNotNullParameter(devMode0, "value");
        DataStoreManager.putSync("devMode", devMode0.toString());
    }

    public static final void setFirstFeedId(String s) {
        A.checkNotNullParameter(s, "value");
        UserDataStoreManager.putSync("FIRST_FEED_ID", s);
    }

    public final void setFirstFeedIdSync(String s) {
        A.checkNotNullParameter(s, "id");
        UserDataStoreManager.putSync("FIRST_FEED_ID", s);
    }

    public static final void setFirstPrivateSetting(boolean z) {
        DataStoreManager.putSync("isFirstUsePrivate", z);
    }

    public final Object setFirstTokenOfOcafeMainFeed(String s, d d0) {
        DataStoreManager dataStoreManager0 = DataStoreManager.INSTANCE;
        if(s == null) {
            s = "";
        }
        Object object0 = dataStoreManager0.put("firstTokenOfOcafeMainFeed", s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final void setHideNoticeSetting(boolean z) {
        UserDataStoreManager.putSync("isHideNoticeSetting", z);
    }

    public static final void setHideRecentBoardSetting(boolean z) {
        UserDataStoreManager.putSync("isHideRecentBoard", z);
    }

    public final Object setHomeAnimationEffect(String s, d d0) {
        Object object0 = DataStoreManager.INSTANCE.put("homeAnimationEffect", s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final void setHotplyTutorialClosed(boolean z) {
        UserDataStoreManager.putSync("hotplyAlimTutial", z);
    }

    public final Object setInitInfoObject(InitInfo initInfo0, d d0) {
        String s = new com.google.gson.d().toJson(initInfo0);
        A.checkNotNullExpressionValue(s, "toJson(...)");
        Object object0 = DataStoreManager.INSTANCE.put("initInfo", s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final void setLastReceivedNoticeGroup(String s) {
        A.checkNotNullParameter(s, "pushGroup");
        UserDataStoreManager.putSync("tabLastReceivedMyNoticeGroup", s);
    }

    public final void setLastReceivedNoticeType(String s) {
        A.checkNotNullParameter(s, "pushType");
        UserDataStoreManager.putSync("tabLastReceivedMyNoticeType", s);
    }

    public static final void setLatestNoticeURL(String s) {
        A.checkNotNullParameter(s, "value");
        DataStoreManager.putSync("appLatestNoticeURL", s);
    }

    public static final void setLockScreenEncryptedPassword(String s) {
        A.checkNotNullParameter(s, "value");
        DataStoreManager.putSync("lockScreenEncryptedPw", s);
    }

    public static final void setLockScreenSetting(boolean z) {
        DataStoreManager.putSync("isLockScreenSetting", z);
    }

    public static final void setLockScreenUseFingerPrint(boolean z) {
        DataStoreManager.putSync("isLockFingerPrintSetting", z);
    }

    public final void setMainStartTab(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "value");
        DataStoreManager.putSync("homeMainStartTab", mainTab0.toString());
    }

    public static final void setMemoLongPressTutorialClosed(boolean z) {
        UserDataStoreManager.putSync("memoLongPressTutorial", z);
    }

    public final void setMyCafeDefaultTab(MyCafeTab myCafeTab0) {
        A.checkNotNullParameter(myCafeTab0, "value");
        DataStoreManager.putSync("myCafeDefaultTabString", myCafeTab0.toString());
    }

    public static final void setMyFeedDefaultTab(int v) {
        DataStoreManager.putSync("isMyFeedDefaultTabSetting", v);
    }

    public static final void setNightMode(int v) {
        DataStoreManager.putSync("nightMode", v);
    }

    public static final void setNotiPreviewSetting(boolean z) {
        UserDataStoreManager.putSync("previewNotice", z);
    }

    public static final void setNotiWakeLockSetting(boolean z) {
        UserDataStoreManager.putSync("wakelockNotice", z);
    }

    public static final void setNoticeCafeActionCount(int v) {
        DataStoreManager.putSync("noticeCafeActionCount", v);
    }

    public static final void setNoticeChatCount(int v) {
        DataStoreManager.putSync("noticeChatCount", v);
    }

    public static final void setNoticeOcafeActionCount(int v) {
        DataStoreManager.putSync("noticeOcafeActionCount", v);
    }

    public static final void setOriginalImageSetting(boolean z) {
        UserDataStoreManager.putSync("isOriginalImageSettinf", z);
    }

    public final Object setPostsTypeOfOcafeMainFeed(String s, d d0) {
        DataStoreManager dataStoreManager0 = DataStoreManager.INSTANCE;
        if(s == null) {
            s = "";
        }
        Object object0 = dataStoreManager0.put("postsTypeOfOcafeMainFeed", s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final void setPushBbsAlim(boolean z) {
        UserDataStoreManager.putSync("pushBbsAlim", z);
    }

    public static final void setPushBbsFeed(boolean z) {
        UserDataStoreManager.putSync("pushBbsFeed", z);
    }

    public static final void setPushHotply(boolean z) {
        UserDataStoreManager.putSync("hotplyAlim", z);
    }

    public static final void setPushInterestFeed(boolean z) {
        UserDataStoreManager.putSync("pushInterestFeed", z);
    }

    public static final void setPushKeywordFeed(boolean z) {
        UserDataStoreManager.putSync("pushKeywordFeed", z);
    }

    public static final void setPushOtableNewPost(boolean z) {
        UserDataStoreManager.putSync("pushOtableNewPost", z);
    }

    public static final void setPushSetting(boolean z) {
        UserDataStoreManager.putSync("isPushSetting", z);
    }

    public static final void setPushUserAlim(boolean z) {
        UserDataStoreManager.putSync("pushUserAlim", z);
    }

    public static final void setPushUserFeed(boolean z) {
        UserDataStoreManager.putSync("pushUserFeed", z);
    }

    public static final void setReadRolecodeSetting(boolean z) {
        UserDataStoreManager.putSync("isReadRolecodeSetting", z);
    }

    public static final void setReduceTitleSizeSetting(boolean z) {
        UserDataStoreManager.putSync("articleTitleReduce", z);
    }

    public static final void setSearchRecentKeywordOn(boolean z) {
        DataStoreManager.putSync("searchRecentKeywordsIsOn", z);
    }

    public static final void setSettingBadgeOn(boolean z) {
        DataStoreManager.putSync("tabSettingBadgeIsOn", z);
    }

    public static final void setSlideArticleSetting(boolean z) {
        UserDataStoreManager.putSync("isSlideArticleSetting", z);
    }

    public static final void setUseHistory(boolean z) {
        DataStoreManager.putSync("useHistorySetting", z);
    }

    public static final void setUseHomeAnimation(boolean z) {
        DataStoreManager.putSync("homeAnimationSetting", z);
    }

    public static final void setUseMockServerDummyData(boolean z) {
        DataStoreManager.putSync("useDummyData", z);
    }

    public static final void setUsingSearchHistory(boolean z) {
        UserDataStoreManager.putSync("isUsingSearchHistory", z);
    }

    public static final void setWriteAttachImageSetting(PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "value");
        SettingManager.INSTANCE.getClass();
        UserDataStoreManager.putSync("writeAttachImageString", photoSize0.toString());
    }

    public static final void setWriteCopySetting(boolean z) {
        UserDataStoreManager.putSync("isWriteCopySetting", z);
    }

    public static final void setWriteScrapSetting(boolean z) {
        UserDataStoreManager.putSync("isWriteScrapSetting", z);
    }

    public static final boolean showDetailedSearchTooltipBeforeUse() {
        return DataStoreManager.getBooleanSync("showDetailedSearchTooltipOnce", true);
    }
}

