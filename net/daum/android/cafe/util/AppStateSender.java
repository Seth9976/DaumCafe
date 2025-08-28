package net.daum.android.cafe.util;

import Hb.e;
import Yb.h;
import android.os.Build.VERSION;
import android.os.Build;
import android.text.format.DateUtils;
import com.google.common.base.z;
import java.util.HashMap;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.etc.DisplayInfo;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.setting.UserDataStoreManager;

public final class AppStateSender {
    public static final int $stable = 0;
    public static final AppStateSender INSTANCE = null;
    public static final String LAST_SENT_TIME_EMPTY_TOKEN = "LAST_SENT_TIME_EMPTY_TOKEN";
    public static final String LAST_SENT_TIME_SETTING_LOG = "LAST_SENT_TIME_SETTING_LOG";
    public static final RetrofitManager a;
    public static final e b;

    static {
        AppStateSender.INSTANCE = new AppStateSender();  // 初始化器: Ljava/lang/Object;-><init>()V
        AppStateSender.a = new RetrofitManager();
        AppStateSender.b = v.getCafeApi();
        AppStateSender.$stable = 8;
    }

    public final Object a(d d0) {
        AppStateSender.checkSentSettingLogToday.1 appStateSender$checkSentSettingLogToday$10;
        if(d0 instanceof AppStateSender.checkSentSettingLogToday.1) {
            appStateSender$checkSentSettingLogToday$10 = (AppStateSender.checkSentSettingLogToday.1)d0;
            int v = appStateSender$checkSentSettingLogToday$10.label;
            if((v & 0x80000000) == 0) {
                appStateSender$checkSentSettingLogToday$10 = new AppStateSender.checkSentSettingLogToday.1(this, d0);
            }
            else {
                appStateSender$checkSentSettingLogToday$10.label = v ^ 0x80000000;
            }
        }
        else {
            appStateSender$checkSentSettingLogToday$10 = new AppStateSender.checkSentSettingLogToday.1(this, d0);
        }
        Object object0 = appStateSender$checkSentSettingLogToday$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appStateSender$checkSentSettingLogToday$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appStateSender$checkSentSettingLogToday$10.label = 1;
                object0 = UserDataStoreManager.getLong("LAST_SENT_TIME_SETTING_LOG", 0L, appStateSender$checkSentSettingLogToday$10);
                return object0 == object1 ? object1 : O7.a.boxBoolean(DateUtils.isToday(((Number)object0).longValue()));
            }
            case 1: {
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(DateUtils.isToday(((Number)object0).longValue()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object access$checkSentSettingLogToday(AppStateSender appStateSender0, d d0) {
        return appStateSender0.a(d0);
    }

    public static String b() {
        return B.e.o("deviceId:", L.INSTANCE.getUUID(), "|");
    }

    public static void c(String s, String s1, String s2) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("type", s);
        hashMap0.put("model", Build.MODEL);
        hashMap0.put("osver", Build.VERSION.RELEASE);
        hashMap0.put("appver", "6.5.1(" + 6050101 + ")");
        hashMap0.put("api", "");
        hashMap0.put("key", s1);
        hashMap0.put("msg", s2);
        new RetrofitManager().subscribe(v.getCafeAppCommonApi().sendLogToApi(hashMap0));
    }

    public static final void sendDownloadError(Exception exception0, String s) {
        A.checkNotNullParameter(s, "downloadInfo");
        AppStateSender.INSTANCE.getClass();
        AppStateSender.c("error", "DownloadFail", "result:" + ((exception0 == null ? "Exception is Null" : exception0.getClass().getCanonicalName() + "(" + exception0.getMessage() + ")") + "|info=" + s));
    }

    public final void sendEmoticonSdkError(String s) {
        A.checkNotNullParameter(s, "info");
        AppStateSender.c("error", "EmoticonSdkError", s);
    }

    public final void sendFailureLog(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "message");
        AppStateSender.c("error", s, AppStateSender.b() + s1);
    }

    public final void sendGooglePlayNotAvailable(int v, String s) {
        A.checkNotNullParameter(s, "errorMessage");
        AppStateSender.c("error", "SelfPushTestGooglePlayError", AppStateSender.b() + "errorCode:" + v + "|errorMessage:" + s);
    }

    public final void sendGrantedPermissionsLog(String s) {
        A.checkNotNullParameter(s, "path");
        String s1 = AppStateSender.b();
        String s2 = j0.INSTANCE.getDaumAppVersion();
        String s3 = j0.INSTANCE.getKakaoMapAppVersion();
        String s4 = k0.INSTANCE.getGrantedPermissions().toString();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s1);
        stringBuilder0.append("|daumAppVersion:");
        stringBuilder0.append(s2);
        stringBuilder0.append("|kakaoMapAppVersion:");
        stringBuilder0.append(s3);
        AppStateSender.c("info", "GrantedPermissionsLog", androidx.compose.ui.contentcapture.a.t(stringBuilder0, "|path:", s, "|permissions:", s4));
    }

    public static final void sendLog(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "content");
        AppStateSender.INSTANCE.getClass();
        AppStateSender.c("info", s, AppStateSender.b() + "result:" + s1);
    }

    public final void sendLoginSdkError(h h0) {
        A.checkNotNullParameter(h0, "error");
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("errorCode:", h0.getErrorCode(), "|message:", h0.getMessage(), "|cause:");
        stringBuilder0.append(h0.getCause());
        AppStateSender.c("error", "LoginSdkError", AppStateSender.b() + stringBuilder0.toString());
    }

    public final void sendSettingChangeLog(String s, String s1) {
        A.checkNotNullParameter(s, "actionType");
        A.checkNotNullParameter(s1, "changeValue");
        AppStateSender.c("info", "AppSettingChangeLog", AppStateSender.b() + s + ":" + s1);
    }

    public final void sendSettingChangeLog(String s, boolean z) {
        A.checkNotNullParameter(s, "actionType");
        AppStateSender.c("info", "AppSettingChangeLog", AppStateSender.b() + s + ":" + (z ? "Y" : "N"));
    }

    public final Object sendSettingsOnceADay(d d0) {
        String s11;
        net.daum.android.cafe.util.AppStateSender.sendSettingsOnceADay.1 appStateSender$sendSettingsOnceADay$10;
        if(d0 instanceof net.daum.android.cafe.util.AppStateSender.sendSettingsOnceADay.1) {
            appStateSender$sendSettingsOnceADay$10 = (net.daum.android.cafe.util.AppStateSender.sendSettingsOnceADay.1)d0;
            int v = appStateSender$sendSettingsOnceADay$10.label;
            if((v & 0x80000000) == 0) {
                appStateSender$sendSettingsOnceADay$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AppStateSender.this = appStateSender0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppStateSender.this.sendSettingsOnceADay(this);
                    }
                };
            }
            else {
                appStateSender$sendSettingsOnceADay$10.label = v ^ 0x80000000;
            }
        }
        else {
            appStateSender$sendSettingsOnceADay$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AppStateSender.this = appStateSender0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppStateSender.this.sendSettingsOnceADay(this);
                }
            };
        }
        Object object0 = appStateSender$sendSettingsOnceADay$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appStateSender$sendSettingsOnceADay$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appStateSender$sendSettingsOnceADay$10.label = 1;
                object0 = this.a(appStateSender$sendSettingsOnceADay$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return kotlin.L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Boolean)object0).booleanValue()) {
            return kotlin.L.INSTANCE;
        }
        String s = AppStateSender.b();
        String s1 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushSetting());
        String s2 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushBbsAlim());
        String s3 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushUserAlim());
        String s4 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushOtableNewPost());
        String s5 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushBbsFeed());
        String s6 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushUserFeed());
        String s7 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushKeywordFeed());
        String s8 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isPushInterestFeed());
        String s9 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isNotiPreviewSetting());
        String s10 = SettingManager.getWriteAttachImageSetting().getSizeString();
        switch(SettingManager.getArticleTitleFontSizeSP()) {
            case 15: {
                s11 = "15S";
                break;
            }
            case 17: {
                s11 = "17L";
                break;
            }
            default: {
                s11 = "16M";
            }
        }
        String s12 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isBoldFontSetting());
        String s13 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isAllowPreviewSetting());
        String s14 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isHideNoticeSetting());
        String s15 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isReadRolecodeSetting());
        String s16 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isOriginalImageSetting());
        int v1 = SettingManager.getArticleImageSize();
        String s17 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isSlideArticleSetting());
        String s18 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isContentOnlySetting());
        String s19 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isLockScreenSetting());
        String s20 = h0.INSTANCE.getDisplayMode();
        String s21 = net.daum.android.cafe.util.setting.r.getSettingYN(SettingManager.isUseCustomizeFont());
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("push:", s1, "|bbsAlim:", s2, "|userAlim:");
        z.z(stringBuilder0, s3, "|otableNewPost:", s4, "|bbsFeed:");
        z.z(stringBuilder0, s5, "|userFeed:", s6, "|keywordFeed:");
        z.z(stringBuilder0, s7, "|interestFeed:", s8, "|notipreview:");
        z.z(stringBuilder0, s9, "|photosize:", s10, "|titleFontSize:");
        z.z(stringBuilder0, s11, "|fontBold:", s12, "|boardImagePrev:");
        z.z(stringBuilder0, s13, "|hideBoardNoti:", s14, "|showBoardByLevel:");
        z.z(stringBuilder0, s15, "|originImage:", s16, "|articleImage:");
        androidx.compose.animation.j0.y(v1, "|pager:", s17, "|contentOnly:", stringBuilder0);
        z.z(stringBuilder0, s18, "|lock:", s19, "|display_mode:");
        AppStateSender.c("info", "AppSettingLog", s + androidx.compose.ui.contentcapture.a.s(stringBuilder0, s20, "|customFont:", s21));
        DisplayInfo displayInfo0 = new DisplayInfo(h0.INSTANCE.getSystemMode(), h0.INSTANCE.getDisplayMode(), h0.INSTANCE.getDisplayNightMode());
        v7.a a0 = AppStateSender.b.sendDisplayInfoLog(displayInfo0);
        A.checkNotNullExpressionValue(a0, "sendDisplayInfoLog(...)");
        AppStateSender.a.subscribe(a0);
        appStateSender$sendSettingsOnceADay$10.label = 2;
        return DataStoreManager.INSTANCE.put("LAST_SENT_TIME_SETTING_LOG", System.currentTimeMillis(), appStateSender$sendSettingsOnceADay$10) == object1 ? object1 : kotlin.L.INSTANCE;
    }

    public static final void sendUploadError(String s) {
        A.checkNotNullParameter(s, "msg");
        AppStateSender.INSTANCE.getClass();
        AppStateSender.c("error", "UploadFail", "result:" + s);
    }

    public final void sendVideoUploadError(String s) {
        A.checkNotNullParameter(s, "msg");
        AppStateSender.c("error", "VideoUploadFail", "result:" + s);
    }
}

