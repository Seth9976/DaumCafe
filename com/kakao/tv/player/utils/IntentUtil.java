package com.kakao.tv.player.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import com.kakao.tv.player.KakaoTVSDK;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import v0.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0014\u001A\u00020\u00112\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001F\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\nJ\u001F\u0010\u001B\u001A\u00020\u00182\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u001AJ\u001D\u0010\u001D\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u001C\u001A\u00020\u0006¢\u0006\u0004\b\u001D\u0010\nJ\u0017\u0010 \u001A\u0004\u0018\u00010\u001F2\u0006\u0010\u001E\u001A\u00020\u0006¢\u0006\u0004\b \u0010!J\u001D\u0010\"\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u001E\u001A\u00020\u0006¢\u0006\u0004\b\"\u0010\n¨\u0006#"}, d2 = {"Lcom/kakao/tv/player/utils/IntentUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Lkotlin/L;", "sendActionView$kakaotv_player_release", "(Landroid/content/Context;Ljava/lang/String;)V", "sendActionView", "packageName", "", "isInstalledApp$kakaotv_player_release", "(Landroid/content/Context;Ljava/lang/String;)Z", "isInstalledApp", "", "getVersionCode$kakaotv_player_release", "(Landroid/content/Context;Ljava/lang/String;)J", "getVersionCode", "startGooglePlay$kakaotv_player_release", "startGooglePlay", "text", "Landroid/content/Intent;", "createSendPlanTextIntent$kakaotv_player_release", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "createSendPlanTextIntent", "linkId", "goKakaoTVLiveApp", "uuid", "Landroid/net/Uri;", "getKakaoTalkPlusFriendHomeUri", "(Ljava/lang/String;)Landroid/net/Uri;", "goKakaoTalkPlusFriendHome", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class IntentUtil {
    public static final IntentUtil INSTANCE;

    static {
        IntentUtil.INSTANCE = new IntentUtil();
    }

    private IntentUtil() {
        super();
    }

    public final Intent createSendPlanTextIntent$kakaotv_player_release(String s, String s1) {
        A.checkNotNullParameter(s, "packageName");
        A.checkNotNullParameter(s1, "text");
        Intent intent0 = new Intent("android.intent.action.SEND");
        intent0.addFlags(0x10000000);
        intent0.setPackage(s);
        intent0.setType("text/plain");
        intent0.putExtra("android.intent.extra.TEXT", s1);
        return intent0;
    }

    public final Uri getKakaoTalkPlusFriendHomeUri(String s) {
        A.checkNotNullParameter(s, "uuid");
        return Uri.parse(("kakaoplus://plusfriend/home/" + s));
    }

    public final long getVersionCode$kakaotv_player_release(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "packageName");
        try {
            return b.getLongVersionCode(context0.getPackageManager().getPackageInfo(s, 0x80));
        }
        catch(Exception unused_ex) {
            return -1L;
        }
    }

    public final void goKakaoTVLiveApp(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "linkId");
        Intent intent0 = new Intent("android.intent.action.VIEW");
        intent0.addFlags(0x10000000);
        String s1 = KakaoTVSDK.getConfig().getPhaseData().getLiveAppPackage();
        if(context0.getPackageManager().getLaunchIntentForPackage(s1) != null) {
            intent0.setData(Uri.parse((KakaoTVSDK.getConfig().getPhaseData().getLiveAppScheme() + "live?liveLinkId=" + s + "&profile=HIGH&from=player_sdk_" + KakaoTVSDK.getConfig().getService())));
            context0.startActivity(intent0);
            return;
        }
        try {
            intent0.setData(Uri.parse(("market://details?id=" + s1)));
            context0.startActivity(intent0);
        }
        catch(ActivityNotFoundException unused_ex) {
            intent0.setData(Uri.parse(("https://play.google.com/store/apps/details?id=" + s1)));
            context0.startActivity(intent0);
        }
    }

    public final void goKakaoTalkPlusFriendHome(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "uuid");
        Uri uri0 = this.getKakaoTalkPlusFriendHomeUri(s);
        if(this.isInstalledApp$kakaotv_player_release(context0, "com.kakao.talk")) {
            Intent intent0 = new Intent();
            intent0.setPackage("com.kakao.talk");
            intent0.addFlags(0x10000000);
            intent0.setAction("android.intent.action.VIEW");
            intent0.setData(uri0);
            context0.startActivity(intent0);
            return;
        }
        this.startGooglePlay$kakaotv_player_release(context0, "com.kakao.talk");
    }

    public final boolean isInstalledApp$kakaotv_player_release(Context context0, String s) {
        boolean z;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "packageName");
        try {
            ApplicationInfo applicationInfo0 = context0.getPackageManager().getApplicationInfo(s, 0x80);
            z = false;
            A.checkNotNullExpressionValue(applicationInfo0, "context.packageManager.g…ageManager.GET_META_DATA)");
            return KotlinUtils.isNotNull(applicationInfo0);
        }
        catch(Exception unused_ex) {
            return z;
        }
    }

    public final void sendActionView$kakaotv_player_release(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(s));
        intent0.addFlags(0x10000000);
        context0.startActivity(intent0);
    }

    public final void startGooglePlay$kakaotv_player_release(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "packageName");
        Intent intent0 = new Intent("android.intent.action.VIEW");
        intent0.addFlags(0x10000000);
        try {
            String s1 = String.format(Locale.US, "market://details?id=%s", Arrays.copyOf(new Object[]{s}, 1));
            A.checkNotNullExpressionValue(s1, "java.lang.String.format(locale, format, *args)");
            intent0.setData(Uri.parse(s1));
            context0.startActivity(intent0);
        }
        catch(ActivityNotFoundException unused_ex) {
            String s2 = String.format(Locale.US, "https://play.google.com/store/apps/details?id=%s", Arrays.copyOf(new Object[]{s}, 1));
            A.checkNotNullExpressionValue(s2, "java.lang.String.format(locale, format, *args)");
            intent0.setData(Uri.parse(s2));
            context0.startActivity(intent0);
        }
    }
}

