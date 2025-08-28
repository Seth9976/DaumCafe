package com.kakao.tv.player;

import B.e;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.player.cookie.KTVCookieManager;
import com.kakao.tv.player.external.ExternalImageLoader.Factory;
import com.kakao.tv.player.network.request.http.UserAgent;
import com.kakao.tv.player.phase.PhaseData;
import com.kakao.tv.player.player.source.DefaultMediaSourceFactory;
import com.kakao.tv.player.player.source.PlayerMediaSourceFactory;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00C6\u0002\u0018\u00002\u00020\u0001:\u0002WXB\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0006\u001A\u00020\u0004H\u0000\u00A2\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\f\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0000\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\rH\u0007\u00A2\u0006\u0004\b\u000F\u0010\u0010J\'\u0010\u000F\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\u0011H\u0007\u00A2\u0006\u0004\b\u000F\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u00042\u0006\u0010\u0016\u001A\u00020\u0015H\u0007\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001A\u001A\u00020\u00042\u0006\u0010\u0019\u001A\u00020\tH\u0007\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0019\u0010\u001D\u001A\u00020\u00042\b\u0010\u001C\u001A\u0004\u0018\u00010\u0011H\u0007\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001F\u0010!\u001A\u00020\u00042\u0006\u0010\u001F\u001A\u00020\u00112\u0006\u0010 \u001A\u00020\tH\u0007\u00A2\u0006\u0004\b!\u0010\"J!\u0010$\u001A\u0004\u0018\u00010\u00112\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010#\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b$\u0010%J\u0017\u0010\'\u001A\u00020\u00042\u0006\u0010&\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\'\u0010\u0010J\u001F\u0010)\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020(H\u0002\u00A2\u0006\u0004\b)\u0010*J\u001B\u0010,\u001A\u00020\u00112\n\b\u0002\u0010+\u001A\u0004\u0018\u00010\u0011H\u0002\u00A2\u0006\u0004\b,\u0010-J\u001B\u0010/\u001A\u00020(2\n\b\u0002\u0010.\u001A\u0004\u0018\u00010\u0011H\u0002\u00A2\u0006\u0004\b/\u00100J\u0017\u00101\u001A\u00020(2\u0006\u0010\u0013\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b1\u00100R*\u0010&\u001A\u00020\r2\u0006\u00102\u001A\u00020\r8\u0006@BX\u0087.\u00A2\u0006\u0012\n\u0004\b&\u00103\u0012\u0004\b6\u0010\u0003\u001A\u0004\b4\u00105R*\u00108\u001A\u0002072\u0006\u00102\u001A\u0002078\u0006@BX\u0087.\u00A2\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010\u0003\u001A\u0004\b:\u0010;R(\u0010\u001C\u001A\u0004\u0018\u00010\u00112\b\u00102\u001A\u0004\u0018\u00010\u00118\u0006@BX\u0087\u000E\u00A2\u0006\f\n\u0004\b\u001C\u0010=\u001A\u0004\b>\u0010?R*\u0010\u001F\u001A\u00020\u00112\u0006\u00102\u001A\u00020\u00118\u0000@BX\u0081\u000E\u00A2\u0006\u0012\n\u0004\b\u001F\u0010=\u0012\u0004\bA\u0010\u0003\u001A\u0004\b@\u0010?R*\u0010 \u001A\u00020\t2\u0006\u00102\u001A\u00020\t8\u0000@BX\u0081\u000E\u00A2\u0006\u0012\n\u0004\b \u0010B\u0012\u0004\bE\u0010\u0003\u001A\u0004\bC\u0010DR$\u0010G\u001A\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bG\u0010H\u001A\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001A\u00020M8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bN\u0010O\u001A\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0018\u0010U\u001A\u0004\u0018\u00010T8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0006\n\u0004\bU\u0010V\u00A8\u0006Y"}, d2 = {"Lcom/kakao/tv/player/KakaoTVSDK;", "", "<init>", "()V", "Lkotlin/L;", "checkInitOrThrow$kakaotv_player_release", "checkInitOrThrow", "Lcom/kakao/tv/common/model/ContentType;", "contentType", "", "isAvailableContentType$kakaotv_player_release", "(Lcom/kakao/tv/common/model/ContentType;)Z", "isAvailableContentType", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "", "service", "phase", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "extraCode", "setExtraCode", "(I)V", "enable", "setEnableCookie", "(Z)V", "authToken", "setAuthToken", "(Ljava/lang/String;)V", "adId", "isLimitAdTrackingEnabled", "setAdId", "(Ljava/lang/String;Z)V", "key", "getMetadata", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "applicationContext", "initApplicationContext", "Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "initConfig", "(Ljava/lang/String;Lcom/kakao/tv/player/KakaoTVSDK$Phase;)V", "initialService", "getCorrectService", "(Ljava/lang/String;)Ljava/lang/String;", "initialPhase", "getCorrectPhase", "(Ljava/lang/String;)Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "convertPhaseString", "<set-?>", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "getApplicationContext$annotations", "Lcom/kakao/tv/player/KakaoTVSDK$Config;", "config", "Lcom/kakao/tv/player/KakaoTVSDK$Config;", "getConfig", "()Lcom/kakao/tv/player/KakaoTVSDK$Config;", "getConfig$annotations", "Ljava/lang/String;", "getAuthToken", "()Ljava/lang/String;", "getAdId$kakaotv_player_release", "getAdId$kakaotv_player_release$annotations", "Z", "isLimitAdTrackingEnabled$kakaotv_player_release", "()Z", "isLimitAdTrackingEnabled$kakaotv_player_release$annotations", "Lcom/kakao/tv/player/external/ExternalImageLoader$Factory;", "externalImageLoaderFactory", "Lcom/kakao/tv/player/external/ExternalImageLoader$Factory;", "getExternalImageLoaderFactory", "()Lcom/kakao/tv/player/external/ExternalImageLoader$Factory;", "setExternalImageLoaderFactory", "(Lcom/kakao/tv/player/external/ExternalImageLoader$Factory;)V", "Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;", "playerMediaSourceFactory", "Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;", "getPlayerMediaSourceFactory", "()Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;", "setPlayerMediaSourceFactory", "(Lcom/kakao/tv/player/player/source/PlayerMediaSourceFactory;)V", "Lcom/kakao/tv/player/external/ExternalTiaraTracker$Factory;", "externalTrackerFactory", "Lcom/kakao/tv/player/external/ExternalTiaraTracker$Factory;", "Config", "Phase", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVSDK {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001A\u00020\tHÆ\u0003J1\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001D\u001A\u00020\tHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\b\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/player/KakaoTVSDK$Config;", "", "service", "", "phase", "Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "phaseData", "Lcom/kakao/tv/player/phase/PhaseData;", "extraCode", "", "(Ljava/lang/String;Lcom/kakao/tv/player/KakaoTVSDK$Phase;Lcom/kakao/tv/player/phase/PhaseData;I)V", "getExtraCode", "()I", "setExtraCode", "(I)V", "getPhase", "()Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "getPhaseData", "()Lcom/kakao/tv/player/phase/PhaseData;", "getService", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Config {
        private int extraCode;
        private final Phase phase;
        private final PhaseData phaseData;
        private final String service;

        public Config(String s, Phase kakaoTVSDK$Phase0, PhaseData phaseData0, int v) {
            A.checkNotNullParameter(s, "service");
            A.checkNotNullParameter(kakaoTVSDK$Phase0, "phase");
            A.checkNotNullParameter(phaseData0, "phaseData");
            super();
            this.service = s;
            this.phase = kakaoTVSDK$Phase0;
            this.phaseData = phaseData0;
            this.extraCode = v;
        }

        public Config(String s, Phase kakaoTVSDK$Phase0, PhaseData phaseData0, int v, int v1, s s1) {
            if((v1 & 8) != 0) {
                v = 1;
            }
            this(s, kakaoTVSDK$Phase0, phaseData0, v);
        }

        public final String component1() {
            return this.service;
        }

        public final Phase component2() {
            return this.phase;
        }

        public final PhaseData component3() {
            return this.phaseData;
        }

        public final int component4() {
            return this.extraCode;
        }

        public final Config copy(String s, Phase kakaoTVSDK$Phase0, PhaseData phaseData0, int v) {
            A.checkNotNullParameter(s, "service");
            A.checkNotNullParameter(kakaoTVSDK$Phase0, "phase");
            A.checkNotNullParameter(phaseData0, "phaseData");
            return new Config(s, kakaoTVSDK$Phase0, phaseData0, v);
        }

        public static Config copy$default(Config kakaoTVSDK$Config0, String s, Phase kakaoTVSDK$Phase0, PhaseData phaseData0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = kakaoTVSDK$Config0.service;
            }
            if((v1 & 2) != 0) {
                kakaoTVSDK$Phase0 = kakaoTVSDK$Config0.phase;
            }
            if((v1 & 4) != 0) {
                phaseData0 = kakaoTVSDK$Config0.phaseData;
            }
            if((v1 & 8) != 0) {
                v = kakaoTVSDK$Config0.extraCode;
            }
            return kakaoTVSDK$Config0.copy(s, kakaoTVSDK$Phase0, phaseData0, v);
        }

        // 去混淆评级： 低(40)
        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof Config && A.areEqual(this.service, ((Config)object0).service) && A.areEqual(this.phase, ((Config)object0).phase) && A.areEqual(this.phaseData, ((Config)object0).phaseData) && this.extraCode == ((Config)object0).extraCode;
        }

        public final int getExtraCode() {
            return this.extraCode;
        }

        public final Phase getPhase() {
            return this.phase;
        }

        public final PhaseData getPhaseData() {
            return this.phaseData;
        }

        public final String getService() {
            return this.service;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.service == null ? 0 : this.service.hashCode();
            int v2 = this.phase == null ? 0 : this.phase.hashCode();
            PhaseData phaseData0 = this.phaseData;
            if(phaseData0 != null) {
                v = phaseData0.hashCode();
            }
            return this.extraCode + ((v1 * 0x1F + v2) * 0x1F + v) * 0x1F;
        }

        public final void setExtraCode(int v) {
            this.extraCode = v;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Config(service=");
            stringBuilder0.append(this.service);
            stringBuilder0.append(", phase=");
            stringBuilder0.append(this.phase);
            stringBuilder0.append(", phaseData=");
            stringBuilder0.append(this.phaseData);
            stringBuilder0.append(", extraCode=");
            return e.l(this.extraCode, ")", stringBuilder0);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "Real", "Beta", "Sandbox", "Alpha", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Phase extends Enum {
        private static final Phase[] $VALUES;
        public static final enum Phase Alpha;
        public static final enum Phase Beta;
        public static final enum Phase Real;
        public static final enum Phase Sandbox;
        private final String code;

        static {
            Phase.Real = new Phase("Real", 0, "real");
            Phase.Beta = new Phase("Beta", 1, "beta");
            Phase.Sandbox = new Phase("Sandbox", 2, "sandbox");
            Phase.Alpha = new Phase("Alpha", 3, "alpha");
            Phase.$VALUES = new Phase[]{Phase.Real, Phase.Beta, Phase.Sandbox, Phase.Alpha};
        }

        private Phase(String s, int v, String s1) {
            super(s, v);
            this.code = s1;
        }

        public final String getCode() {
            return this.code;
        }

        public static Phase valueOf(String s) {
            return (Phase)Enum.valueOf(Phase.class, s);
        }

        public static Phase[] values() {
            return (Phase[])Phase.$VALUES.clone();
        }
    }

    public static final KakaoTVSDK INSTANCE;
    private static String adId;
    private static Context applicationContext;
    private static String authToken;
    private static Config config;
    private static Factory externalImageLoaderFactory;
    public static com.kakao.tv.player.external.ExternalTiaraTracker.Factory externalTrackerFactory;
    private static boolean isLimitAdTrackingEnabled;
    private static PlayerMediaSourceFactory playerMediaSourceFactory;

    static {
        KakaoTVSDK.INSTANCE = new KakaoTVSDK();
        KakaoTVSDK.adId = "";
        KakaoTVSDK.playerMediaSourceFactory = new DefaultMediaSourceFactory();
    }

    private KakaoTVSDK() {
        super();
    }

    public static final Context access$getApplicationContext$p() {
        Context context0 = KakaoTVSDK.applicationContext;
        if(context0 == null) {
            A.throwUninitializedPropertyAccessException("applicationContext");
        }
        return context0;
    }

    public static final Config access$getConfig$p() {
        Config kakaoTVSDK$Config0 = KakaoTVSDK.config;
        if(kakaoTVSDK$Config0 == null) {
            A.throwUninitializedPropertyAccessException("config");
        }
        return kakaoTVSDK$Config0;
    }

    public static final void access$setApplicationContext$p(Context context0) {
        KakaoTVSDK.applicationContext = context0;
    }

    public static final void access$setConfig$p(Config kakaoTVSDK$Config0) {
        KakaoTVSDK.config = kakaoTVSDK$Config0;
    }

    public final void checkInitOrThrow$kakaotv_player_release() {
        if(KakaoTVSDK.applicationContext == null || KakaoTVSDK.config == null) {
            throw new Exception("Call KakaoTVSDK.init() first");
        }
    }

    private final Phase convertPhaseString(String s) {
        Locale locale0 = Locale.getDefault();
        A.checkNotNullExpressionValue(locale0, "Locale.getDefault()");
        if(s != null) {
            String s1 = s.toLowerCase(locale0);
            A.checkNotNullExpressionValue(s1, "(this as java.lang.String).toLowerCase(locale)");
            switch(s1) {
                case "alpha": {
                    return Phase.Alpha;
                }
                case "beta": {
                    return Phase.Beta;
                }
                case "sandbox": {
                    return Phase.Sandbox;
                }
                default: {
                    return Phase.Real;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final String getAdId$kakaotv_player_release() {
        return KakaoTVSDK.adId;
    }

    public static void getAdId$kakaotv_player_release$annotations() {
    }

    public static final Context getApplicationContext() {
        Context context0 = KakaoTVSDK.applicationContext;
        if(context0 == null) {
            A.throwUninitializedPropertyAccessException("applicationContext");
        }
        return context0;
    }

    public static void getApplicationContext$annotations() {
    }

    public final String getAuthToken() {
        return KakaoTVSDK.authToken;
    }

    public static final Config getConfig() {
        Config kakaoTVSDK$Config0 = KakaoTVSDK.config;
        if(kakaoTVSDK$Config0 == null) {
            A.throwUninitializedPropertyAccessException("config");
        }
        return kakaoTVSDK$Config0;
    }

    public static void getConfig$annotations() {
    }

    private final Phase getCorrectPhase(String s) {
        if(s == null || s.length() == 0) {
            Context context0 = KakaoTVSDK.applicationContext;
            if(context0 == null) {
                A.throwUninitializedPropertyAccessException("applicationContext");
            }
            s = this.getMetadata(context0, "com.kakao.tv.phase");
            if(s == null) {
                s = "";
            }
        }
        return this.convertPhaseString(s);
    }

    public static Phase getCorrectPhase$default(KakaoTVSDK kakaoTVSDK0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return kakaoTVSDK0.getCorrectPhase(s);
    }

    private final String getCorrectService(String s) {
        if(s != null && s.length() != 0) {
            return s;
        }
        Context context0 = KakaoTVSDK.applicationContext;
        if(context0 == null) {
            A.throwUninitializedPropertyAccessException("applicationContext");
        }
        String s1 = this.getMetadata(context0, "com.kakao.tv.service");
        return s1 == null ? "" : s1;
    }

    public static String getCorrectService$default(KakaoTVSDK kakaoTVSDK0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return kakaoTVSDK0.getCorrectService(s);
    }

    public final Factory getExternalImageLoaderFactory() {
        return KakaoTVSDK.externalImageLoaderFactory;
    }

    private final String getMetadata(Context context0, String s) {
        try {
            ApplicationInfo applicationInfo0 = context0.getPackageManager().getApplicationInfo(context0.getPackageName(), 0x80);
            A.checkNotNullExpressionValue(applicationInfo0, "context.packageManager.g…T_META_DATA\n            )");
            return applicationInfo0.metaData == null ? null : applicationInfo0.metaData.getString(s);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return null;
    }

    public final PlayerMediaSourceFactory getPlayerMediaSourceFactory() {
        return KakaoTVSDK.playerMediaSourceFactory;
    }

    public static final void init(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        KakaoTVSDK.INSTANCE.initApplicationContext(context1);
        String s = KakaoTVSDK.getCorrectService$default(KakaoTVSDK.INSTANCE, null, 1, null);
        Phase kakaoTVSDK$Phase0 = KakaoTVSDK.getCorrectPhase$default(KakaoTVSDK.INSTANCE, null, 1, null);
        KakaoTVSDK.INSTANCE.initConfig(s, kakaoTVSDK$Phase0);
    }

    public static final void init(Context context0, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "service");
        A.checkNotNullParameter(s1, "phase");
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        KakaoTVSDK.INSTANCE.initApplicationContext(context1);
        String s2 = KakaoTVSDK.INSTANCE.getCorrectService(s);
        Phase kakaoTVSDK$Phase0 = KakaoTVSDK.INSTANCE.getCorrectPhase(s1);
        KakaoTVSDK.INSTANCE.initConfig(s2, kakaoTVSDK$Phase0);
    }

    private final void initApplicationContext(Context context0) {
        KakaoTVSDK.applicationContext = context0;
        UserAgent.build(context0);
    }

    private final void initConfig(String s, Phase kakaoTVSDK$Phase0) {
        if(s.length() == 0) {
            throw new Exception("Service is empty");
        }
        KakaoTVSDK.config = new Config(s, kakaoTVSDK$Phase0, new PhaseData(kakaoTVSDK$Phase0), 0, 8, null);
    }

    public final boolean isAvailableContentType$kakaotv_player_release(ContentType contentType0) {
        A.checkNotNullParameter(contentType0, "contentType");
        return KakaoTVSDK.playerMediaSourceFactory.isAvailableContentType(contentType0);
    }

    public static final boolean isLimitAdTrackingEnabled$kakaotv_player_release() {
        return KakaoTVSDK.isLimitAdTrackingEnabled;
    }

    public static void isLimitAdTrackingEnabled$kakaotv_player_release$annotations() {
    }

    public static final void setAdId(String s, boolean z) {
        A.checkNotNullParameter(s, "adId");
        KakaoTVSDK.adId = s;
        KakaoTVSDK.isLimitAdTrackingEnabled = z;
    }

    public static final void setAuthToken(String s) {
        KakaoTVSDK.authToken = s;
    }

    public static final void setEnableCookie(boolean z) {
        KakaoTVSDK.INSTANCE.checkInitOrThrow$kakaotv_player_release();
        KTVCookieManager.INSTANCE.setEnable(z);
    }

    public final void setExternalImageLoaderFactory(Factory externalImageLoader$Factory0) {
        KakaoTVSDK.externalImageLoaderFactory = externalImageLoader$Factory0;
    }

    public static final void setExtraCode(int v) {
        Config kakaoTVSDK$Config0 = KakaoTVSDK.config;
        if(kakaoTVSDK$Config0 == null) {
            A.throwUninitializedPropertyAccessException("config");
        }
        kakaoTVSDK$Config0.setExtraCode(v);
        Config kakaoTVSDK$Config1 = KakaoTVSDK.config;
        if(kakaoTVSDK$Config1 == null) {
            A.throwUninitializedPropertyAccessException("config");
        }
        kakaoTVSDK$Config1.getPhaseData().setExtraCode(v);
    }

    public final void setPlayerMediaSourceFactory(PlayerMediaSourceFactory playerMediaSourceFactory0) {
        A.checkNotNullParameter(playerMediaSourceFactory0, "<set-?>");
        KakaoTVSDK.playerMediaSourceFactory = playerMediaSourceFactory0;
    }
}

