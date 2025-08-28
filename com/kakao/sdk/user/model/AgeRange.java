package com.kakao.sdk.user.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000E\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/sdk/user/model/AgeRange;", "", "(Ljava/lang/String;I)V", "AGE_0_9", "AGE_10_14", "AGE_15_19", "AGE_20_29", "AGE_30_39", "AGE_40_49", "AGE_50_59", "AGE_60_69", "AGE_70_79", "AGE_80_89", "AGE_90_ABOVE", "UNKNOWN", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeRange extends Enum {
    private static final AgeRange[] $VALUES;
    @c("0~9")
    public static final enum AgeRange AGE_0_9;
    @c("10~14")
    public static final enum AgeRange AGE_10_14;
    @c("15~19")
    public static final enum AgeRange AGE_15_19;
    @c("20~29")
    public static final enum AgeRange AGE_20_29;
    @c("30~39")
    public static final enum AgeRange AGE_30_39;
    @c("40~49")
    public static final enum AgeRange AGE_40_49;
    @c("50~59")
    public static final enum AgeRange AGE_50_59;
    @c("60~69")
    public static final enum AgeRange AGE_60_69;
    @c("70~79")
    public static final enum AgeRange AGE_70_79;
    @c("80~89")
    public static final enum AgeRange AGE_80_89;
    @c("90~")
    public static final enum AgeRange AGE_90_ABOVE;
    @UnknownValue
    public static final enum AgeRange UNKNOWN;

    private static final AgeRange[] $values() [...] // Inlined contents

    static {
        AgeRange.AGE_0_9 = new AgeRange("AGE_0_9", 0);
        AgeRange.AGE_10_14 = new AgeRange("AGE_10_14", 1);
        AgeRange.AGE_15_19 = new AgeRange("AGE_15_19", 2);
        AgeRange.AGE_20_29 = new AgeRange("AGE_20_29", 3);
        AgeRange.AGE_30_39 = new AgeRange("AGE_30_39", 4);
        AgeRange.AGE_40_49 = new AgeRange("AGE_40_49", 5);
        AgeRange.AGE_50_59 = new AgeRange("AGE_50_59", 6);
        AgeRange.AGE_60_69 = new AgeRange("AGE_60_69", 7);
        AgeRange.AGE_70_79 = new AgeRange("AGE_70_79", 8);
        AgeRange.AGE_80_89 = new AgeRange("AGE_80_89", 9);
        AgeRange.AGE_90_ABOVE = new AgeRange("AGE_90_ABOVE", 10);
        AgeRange.UNKNOWN = new AgeRange("UNKNOWN", 11);
        AgeRange.$VALUES = new AgeRange[]{AgeRange.AGE_0_9, AgeRange.AGE_10_14, AgeRange.AGE_15_19, AgeRange.AGE_20_29, AgeRange.AGE_30_39, AgeRange.AGE_40_49, AgeRange.AGE_50_59, AgeRange.AGE_60_69, AgeRange.AGE_70_79, AgeRange.AGE_80_89, AgeRange.AGE_90_ABOVE, AgeRange.UNKNOWN};
    }

    private AgeRange(String s, int v) {
        super(s, v);
    }

    public static AgeRange valueOf(String s) {
        return (AgeRange)Enum.valueOf(AgeRange.class, s);
    }

    public static AgeRange[] values() {
        return (AgeRange[])AgeRange.$VALUES.clone();
    }
}

