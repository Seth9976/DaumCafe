package com.kakao.tv.player.phase;

import androidx.compose.animation.j0;
import com.kakao.tv.player.KakaoTVSDK.Phase;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000B\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u000F\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\u0011\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u000ER\u0011\u0010\u0013\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u000ER\u0011\u0010\u0015\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u000ER\u0011\u0010\u0017\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u000ER\u0011\u0010\u0019\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u000ER\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001B\u001A\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u000ER\u0014\u0010\u001D\u001A\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u000E¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/player/phase/PhaseData;", "", "phase", "Lcom/kakao/tv/player/KakaoTVSDK$Phase;", "(Lcom/kakao/tv/player/KakaoTVSDK$Phase;)V", "extraCode", "", "getExtraCode", "()I", "setExtraCode", "(I)V", "kakaoLinkAppKey", "", "getKakaoLinkAppKey", "()Ljava/lang/String;", "kakaoOAuthApiHost", "getKakaoOAuthApiHost", "kakaoTVWebHost", "getKakaoTVWebHost", "katzHost", "getKatzHost", "klimtHost", "getKlimtHost", "liveAppPackage", "getLiveAppPackage", "liveAppScheme", "getLiveAppScheme", "serverNumber", "getServerNumber", "serverSubDomain", "getServerSubDomain", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PhaseData {
    private int extraCode;
    private final Phase phase;

    public PhaseData(Phase kakaoTVSDK$Phase0) {
        A.checkNotNullParameter(kakaoTVSDK$Phase0, "phase");
        super();
        this.phase = kakaoTVSDK$Phase0;
        this.extraCode = 1;
    }

    public final int getExtraCode() {
        return this.extraCode;
    }

    public final String getKakaoLinkAppKey() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$5[this.phase.ordinal()]) {
            case 1: {
                return "27da720737bed1addecdb708a8486b07";
            }
            case 3: {
                return "c7c6053fd91c7951ee7c5af2863a36b1";
            }
            default: {
                return "ee9acc4a22a285875995bfa49969ef25";
            }
        }
    }

    public final String getKakaoOAuthApiHost() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$1[this.phase.ordinal()]) {
            case 1: {
                return "alpha-auth.kakao.com";
            }
            case 2: {
                return "beta-auth.kakao.com";
            }
            case 3: {
                return "sandbox-auth.kakao.com";
            }
            default: {
                return "auth.kakao.com";
            }
        }
    }

    public final String getKakaoTVWebHost() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$2[this.phase.ordinal()]) {
            case 1: {
                StringBuilder stringBuilder0 = new StringBuilder("https://alpha");
                stringBuilder0.append(this.getServerNumber());
                stringBuilder0.append("-tv.");
                return j0.r(stringBuilder0, this.getServerSubDomain(), "kakao.com");
            }
            case 2: {
                return j0.r(new StringBuilder("https://beta"), this.getServerNumber(), "-tv.kakao.com");
            }
            case 3: {
                StringBuilder stringBuilder1 = new StringBuilder("https://sandbox");
                stringBuilder1.append(this.getServerNumber());
                stringBuilder1.append("-tv.");
                return j0.r(stringBuilder1, this.getServerSubDomain(), "kakao.com");
            }
            default: {
                return "https://tv.kakao.com";
            }
        }
    }

    public final String getKatzHost() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$6[this.phase.ordinal()]) {
            case 1: {
                StringBuilder stringBuilder0 = new StringBuilder("http://alpha");
                stringBuilder0.append(this.getServerNumber());
                stringBuilder0.append("-tv.");
                return j0.r(stringBuilder0, this.getServerSubDomain(), "kakao.com");
            }
            case 2: {
                return j0.r(new StringBuilder("https://beta"), this.getServerNumber(), "-tv.kakao.com");
            }
            case 3: {
                StringBuilder stringBuilder1 = new StringBuilder("https://sandbox");
                stringBuilder1.append(this.getServerNumber());
                stringBuilder1.append("-tv.");
                return j0.r(stringBuilder1, this.getServerSubDomain(), "kakao.com");
            }
            default: {
                return "https://tv.kakao.com";
            }
        }
    }

    public final String getKlimtHost() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$0[this.phase.ordinal()]) {
            case 1: {
                StringBuilder stringBuilder0 = new StringBuilder("https://alpha");
                stringBuilder0.append(this.getServerNumber());
                stringBuilder0.append("-tv.");
                return j0.r(stringBuilder0, this.getServerSubDomain(), "kakao.com");
            }
            case 2: {
                return j0.r(new StringBuilder("https://beta"), this.getServerNumber(), "-tv.kakao.com");
            }
            case 3: {
                StringBuilder stringBuilder1 = new StringBuilder("https://sandbox");
                stringBuilder1.append(this.getServerNumber());
                stringBuilder1.append("-tv.");
                return j0.r(stringBuilder1, this.getServerSubDomain(), "kakao.com");
            }
            default: {
                return "https://sdk-tv.kakao.com";
            }
        }
    }

    public final String getLiveAppPackage() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$3[this.phase.ordinal()]) {
            case 1: {
                return "com.kakao.playball.alpha";
            }
            case 2: {
                return "com.kakao.playball.beta";
            }
            case 3: {
                return "com.kakao.playball.sandbox";
            }
            default: {
                return "com.kakao.playball";
            }
        }
    }

    public final String getLiveAppScheme() {
        switch(PhaseData.WhenMappings.$EnumSwitchMapping$4[this.phase.ordinal()]) {
            case 1: {
                return "kakaotvlivealpha://";
            }
            case 2: {
                return "kakaotvlivebeta://";
            }
            case 3: {
                return "kakaotvlivesandbox://";
            }
            default: {
                return "kakaotvlive://";
            }
        }
    }

    private final String getServerNumber() {
        int v = this.extraCode;
        if(v == 1) {
            return "";
        }
        return v >= 10 ? String.valueOf(v) : "0" + this.extraCode;
    }

    private final String getServerSubDomain() {
        return this.extraCode >= 6 ? "devel." : "";
    }

    public final void setExtraCode(int v) {
        this.extraCode = v;
    }
}

