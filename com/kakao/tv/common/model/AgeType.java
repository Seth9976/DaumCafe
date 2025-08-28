package com.kakao.tv.common.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/kakao/tv/common/model/AgeType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "ALL", "AGE_12", "AGE_15", "AGE_18", "AGE_19", "UNKNOWN", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class AgeType extends Enum {
    private static final AgeType[] $VALUES;
    public static final enum AgeType AGE_12;
    public static final enum AgeType AGE_15;
    public static final enum AgeType AGE_18;
    public static final enum AgeType AGE_19;
    public static final enum AgeType ALL;
    public static final enum AgeType UNKNOWN;
    private final String code;

    static {
        AgeType.ALL = new AgeType("ALL", 0, "ALL");
        AgeType.AGE_12 = new AgeType("AGE_12", 1, "AGE_12");
        AgeType.AGE_15 = new AgeType("AGE_15", 2, "AGE_15");
        AgeType.AGE_18 = new AgeType("AGE_18", 3, "AGE_18");
        AgeType.AGE_19 = new AgeType("AGE_19", 4, "AGE_19");
        AgeType.UNKNOWN = new AgeType("UNKNOWN", 5, "UNKNOWN");
        AgeType.$VALUES = new AgeType[]{AgeType.ALL, AgeType.AGE_12, AgeType.AGE_15, AgeType.AGE_18, AgeType.AGE_19, AgeType.UNKNOWN};
    }

    private AgeType(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static AgeType valueOf(String s) {
        return (AgeType)Enum.valueOf(AgeType.class, s);
    }

    public static AgeType[] values() {
        return (AgeType[])AgeType.$VALUES.clone();
    }
}

