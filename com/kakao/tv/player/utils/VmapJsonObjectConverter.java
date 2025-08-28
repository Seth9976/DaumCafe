package com.kakao.tv.player.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.gson.i;
import com.kakao.tv.player.KakaoTVSDK;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/kakao/tv/player/utils/VmapJsonObjectConverter;", "", "()V", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VmapJsonObjectConverter {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000BJ3\u0010\f\u001A\u0004\u0018\u00010\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000BR\u0014\u0010\u000E\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/tv/player/utils/VmapJsonObjectConverter$Companion;", "", "<init>", "()V", "Lcom/google/gson/i;", "vmapJsonObject", "", "replayCount", "playerWidthPx", "playerHeightPx", "parseWithReplacements", "(Lcom/google/gson/i;III)Lcom/google/gson/i;", "convert", "", "NETWORK_TYPE_LTE", "Ljava/lang/String;", "NETWORK_TYPE_WIFI", "PLAYER_TYPE_ANDROID", "I", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final i convert(i i0, int v, int v1, int v2) {
            return i0 == null || i0.isJsonNull() ? null : this.parseWithReplacements(i0, v, v1, v2);
        }

        private final i parseWithReplacements(i i0, int v, int v1, int v2) {
            Context context0 = KakaoTVSDK.getApplicationContext();
            String s = JsonUtils.toJson(i0);
            Object object0 = context0.getSystemService("phone");
            String s1 = null;
            if(!(object0 instanceof TelephonyManager)) {
                object0 = null;
            }
            String s2 = ((TelephonyManager)object0) == null ? null : ((TelephonyManager)object0).getNetworkOperator();
            String s3 = s2 == null ? null : KotlinUtils.substringOrNull(s2, 0, 3);
            if(s2 != null) {
                s1 = KotlinUtils.substringOrNull$default(s2, 3, 0, 2, null);
            }
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
            Resources resources0 = context0.getResources();
            A.checkNotNullExpressionValue(resources0, "context.resources");
            float f = resources0.getDisplayMetrics().density;
            float f1 = KotlinUtils.round(((float)v1) / f, 2);
            float f2 = KotlinUtils.round(((float)v2) / f, 2);
            Resources resources1 = context0.getResources();
            A.checkNotNullExpressionValue(resources1, "context.resources");
            String s4 = resources1.getConfiguration().locale.toString();
            A.checkNotNullExpressionValue(s4, "context.resources.configuration.locale.toString()");
            String s5 = simpleDateFormat0.format(new Date());
            A.checkNotNullExpressionValue(s5, "sf.format(Date())");
            String s6 = N.replace$default(N.replace$default(N.replace$default(N.replace$default(s, "#INFO__REQ_TIME#", s5, false, 4, null), "#IMP_REQUEST__REPLAY#", String.valueOf(v), false, 4, null), "#IMP_REQUEST__PLAYER_TYPE#", "2", false, 4, null), "#IMP_REQUEST__CTRY#", s4, false, 4, null);
            String s7 = Build.BRAND;
            A.checkNotNullExpressionValue(s7, "Build.BRAND");
            String s8 = N.replace$default(s6, "#DEVICE__MAKER#", s7, false, 4, null);
            String s9 = Build.MODEL;
            A.checkNotNullExpressionValue(s9, "Build.MODEL");
            String s10 = N.replace$default(N.replace$default(N.replace$default(N.replace$default(N.replace$default(N.replace$default(s8, "#DEVICE__MODEL#", s9, false, 4, null), "#DEVICE__LOCALE#", s4, false, 4, null), "#DEVICE__OS#", "android", false, 4, null), "#DEVICE__VERSION#", String.valueOf(Build.VERSION.SDK_INT), false, 4, null), "#DEVICE__PX_RATIO#", String.valueOf(f), false, 4, null), "#DEVICE__CONNECTION_TYPE#", (NetworkUtils.Companion.is3G4G(context0) ? "lte" : "wifi"), false, 4, null);
            Resources resources2 = context0.getResources();
            A.checkNotNullExpressionValue(resources2, "context.resources");
            return resources2.getConfiguration().orientation == 1 ? JsonUtils.toJsonElement(N.replace$default(N.replace$default(N.replace$default(N.replace$default(N.replace$default(KotlinUtils.replaceIfNotNull(KotlinUtils.replaceIfNotNull(N.replace$default(s10, "#DEVICE__ORIENTATION#", "0", false, 4, null), "#DEVICE__MCC#", s3), "#DEVICE__MNC#", s1), "#DEVICE__RESOLUTION__HEIGHT#", String.valueOf(AndroidUtils.getScreenHeight(context0)), false, 4, null), "#DEVICE__RESOLUTION__WIDTH#", String.valueOf(AndroidUtils.getScreenWidth(context0)), false, 4, null), "#PLAYER__VERSION#", "3.4.1", false, 4, null), "#PLAYER__WIDTH_DP#", String.valueOf(f1), false, 4, null), "#PLAYER__HEIGHT_DP#", String.valueOf(f2), false, 4, null)) : JsonUtils.toJsonElement(N.replace$default(N.replace$default(N.replace$default(N.replace$default(N.replace$default(KotlinUtils.replaceIfNotNull(KotlinUtils.replaceIfNotNull(N.replace$default(s10, "#DEVICE__ORIENTATION#", "1", false, 4, null), "#DEVICE__MCC#", s3), "#DEVICE__MNC#", s1), "#DEVICE__RESOLUTION__HEIGHT#", String.valueOf(AndroidUtils.getScreenHeight(context0)), false, 4, null), "#DEVICE__RESOLUTION__WIDTH#", String.valueOf(AndroidUtils.getScreenWidth(context0)), false, 4, null), "#PLAYER__VERSION#", "3.4.1", false, 4, null), "#PLAYER__WIDTH_DP#", String.valueOf(f1), false, 4, null), "#PLAYER__HEIGHT_DP#", String.valueOf(f2), false, 4, null));
        }
    }

    public static final Companion Companion = null;
    private static final String NETWORK_TYPE_LTE = "lte";
    private static final String NETWORK_TYPE_WIFI = "wifi";
    private static final int PLAYER_TYPE_ANDROID = 2;

    static {
        VmapJsonObjectConverter.Companion = new Companion(null);
    }

    public VmapJsonObjectConverter() {
        super();
    }

    public static final i convert(i i0, int v, int v1, int v2) {
        return VmapJsonObjectConverter.Companion.convert(i0, v, v1, v2);
    }
}

