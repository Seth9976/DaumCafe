package com.kakao.tv.player.shared;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import com.kakao.tv.common.model.VideoProfile;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001A\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u001B\u0010\u0010\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000FR$\u0010\u0017\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00118F@@X\u0086\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001C\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00048F@@X\u0086\u000E¢\u0006\f\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR(\u0010\"\u001A\u0004\u0018\u00010\u001D2\b\u0010\u0012\u001A\u0004\u0018\u00010\u001D8F@@X\u0086\u000E¢\u0006\f\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R$\u0010%\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00048F@@X\u0086\u000E¢\u0006\f\u001A\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001B¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/shared/Preference;", "", "<init>", "()V", "", "SHARED_NAME", "Ljava/lang/String;", "SHARED_NAME_UUID", "SHARED_NAME_MOBILE_DATA_USE", "SHARED_NAME_VIDEO_PROFILE", "SHARED_NAME_PREFER_SUBTITLE_LANGUAGE", "Landroid/content/SharedPreferences;", "pref$delegate", "Lkotlin/l;", "getPref", "()Landroid/content/SharedPreferences;", "pref", "", "value", "getUseMobileData", "()Z", "setUseMobileData$kakaotv_player_release", "(Z)V", "useMobileData", "getUuid", "()Ljava/lang/String;", "setUuid$kakaotv_player_release", "(Ljava/lang/String;)V", "uuid", "Lcom/kakao/tv/common/model/VideoProfile;", "getVideoProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "setVideoProfile$kakaotv_player_release", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "videoProfile", "getPreferSubtitleLanguage", "setPreferSubtitleLanguage$kakaotv_player_release", "preferSubtitleLanguage", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Preference {
    public static final Preference INSTANCE = null;
    private static final String SHARED_NAME = "KAKAO_TV";
    private static final String SHARED_NAME_MOBILE_DATA_USE = "KAKAO_TV_MOBILE_DATA_USE";
    private static final String SHARED_NAME_PREFER_SUBTITLE_LANGUAGE = "KAKAO_TV_PREFER_SUBTITLE_LANGUAGE";
    private static final String SHARED_NAME_UUID = "KAKAO_TV_UUID";
    private static final String SHARED_NAME_VIDEO_PROFILE = "KAKAO_TV_VIDEO_PROFILE";
    private static final l pref$delegate;

    static {
        Preference.INSTANCE = new Preference();
        Preference.pref$delegate = n.lazy(Preference.pref.2.INSTANCE);
    }

    private Preference() {
        super();
    }

    private final SharedPreferences getPref() {
        return (SharedPreferences)Preference.pref$delegate.getValue();
    }

    public final String getPreferSubtitleLanguage() {
        String s = this.getPref().getString("KAKAO_TV_PREFER_SUBTITLE_LANGUAGE", "off");
        return s == null ? "off" : s;
    }

    public final boolean getUseMobileData() {
        return this.getPref().getBoolean("KAKAO_TV_MOBILE_DATA_USE", false);
    }

    public final String getUuid() {
        String s = this.getPref().getString("KAKAO_TV_UUID", "");
        return s == null ? "" : s;
    }

    public final VideoProfile getVideoProfile() {
        return (VideoProfile)b0.getOrNull(VideoProfile.values(), this.getPref().getInt("KAKAO_TV_VIDEO_PROFILE", -1));
    }

    public final void setPreferSubtitleLanguage$kakaotv_player_release(String s) {
        A.checkNotNullParameter(s, "value");
        SharedPreferences.Editor sharedPreferences$Editor0 = this.getPref().edit();
        A.checkExpressionValueIsNotNull(sharedPreferences$Editor0, "editor");
        sharedPreferences$Editor0.putString("KAKAO_TV_PREFER_SUBTITLE_LANGUAGE", s);
        sharedPreferences$Editor0.apply();
    }

    public final void setUseMobileData$kakaotv_player_release(boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.getPref().edit();
        A.checkExpressionValueIsNotNull(sharedPreferences$Editor0, "editor");
        sharedPreferences$Editor0.putBoolean("KAKAO_TV_MOBILE_DATA_USE", z);
        sharedPreferences$Editor0.apply();
    }

    public final void setUuid$kakaotv_player_release(String s) {
        A.checkNotNullParameter(s, "value");
        SharedPreferences.Editor sharedPreferences$Editor0 = this.getPref().edit();
        A.checkExpressionValueIsNotNull(sharedPreferences$Editor0, "editor");
        sharedPreferences$Editor0.putString("KAKAO_TV_UUID", s);
        sharedPreferences$Editor0.apply();
    }

    public final void setVideoProfile$kakaotv_player_release(VideoProfile videoProfile0) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.getPref().edit();
        A.checkExpressionValueIsNotNull(sharedPreferences$Editor0, "editor");
        sharedPreferences$Editor0.putInt("KAKAO_TV_VIDEO_PROFILE", (videoProfile0 == null ? -1 : videoProfile0.ordinal()));
        sharedPreferences$Editor0.apply();
    }
}

