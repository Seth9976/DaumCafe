package com.kakao.emoticon.constant;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PhaseType extends Enum {
    private static final PhaseType[] $VALUES;
    public static final enum PhaseType alpha;
    public static final enum PhaseType beta;
    public static final enum PhaseType production;
    public static final enum PhaseType sandbox;

    static {
        PhaseType.production = new PhaseType("production", 0);
        PhaseType.alpha = new PhaseType("alpha", 1);
        PhaseType.beta = new PhaseType("beta", 2);
        PhaseType.sandbox = new PhaseType("sandbox", 3);
        PhaseType.$VALUES = new PhaseType[]{PhaseType.production, PhaseType.alpha, PhaseType.beta, PhaseType.sandbox};
    }

    private PhaseType(String s, int v) {
        super(s, v);
    }

    public static PhaseType valueOf(String s) {
        return (PhaseType)Enum.valueOf(PhaseType.class, s);
    }

    public static PhaseType[] values() {
        return (PhaseType[])PhaseType.$VALUES.clone();
    }
}

