package com.kakao.tv.player.develop;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/develop/PreRollType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "LINEAR_WITH_BANNER", "MID_TEXT_BANNER", "NON_SKIPP_ABLE_LINEAR", "REMIND_BANNER", "SKIPP_ABLE_LINEAR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PreRollType extends Enum {
    private static final PreRollType[] $VALUES;
    public static final enum PreRollType LINEAR_WITH_BANNER;
    public static final enum PreRollType MID_TEXT_BANNER;
    public static final enum PreRollType NON_SKIPP_ABLE_LINEAR;
    public static final enum PreRollType REMIND_BANNER;
    public static final enum PreRollType SKIPP_ABLE_LINEAR;
    private final String code;

    static {
        PreRollType.LINEAR_WITH_BANNER = new PreRollType("LINEAR_WITH_BANNER", 0, "linearWithBanner");
        PreRollType.MID_TEXT_BANNER = new PreRollType("MID_TEXT_BANNER", 1, "midTextBanner");
        PreRollType.NON_SKIPP_ABLE_LINEAR = new PreRollType("NON_SKIPP_ABLE_LINEAR", 2, "nonSkippableLinear");
        PreRollType.REMIND_BANNER = new PreRollType("REMIND_BANNER", 3, "remindBanner");
        PreRollType.SKIPP_ABLE_LINEAR = new PreRollType("SKIPP_ABLE_LINEAR", 4, "skippableLinear");
        PreRollType.$VALUES = new PreRollType[]{PreRollType.LINEAR_WITH_BANNER, PreRollType.MID_TEXT_BANNER, PreRollType.NON_SKIPP_ABLE_LINEAR, PreRollType.REMIND_BANNER, PreRollType.SKIPP_ABLE_LINEAR};
    }

    private PreRollType(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static PreRollType valueOf(String s) {
        return (PreRollType)Enum.valueOf(PreRollType.class, s);
    }

    public static PreRollType[] values() {
        return (PreRollType[])PreRollType.$VALUES.clone();
    }
}

