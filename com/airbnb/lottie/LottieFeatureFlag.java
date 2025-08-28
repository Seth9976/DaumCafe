package com.airbnb.lottie;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LottieFeatureFlag extends Enum {
    private static final LottieFeatureFlag[] $VALUES;
    public static final enum LottieFeatureFlag MergePathsApi19;
    public final int minRequiredSdkVersion;

    private static LottieFeatureFlag[] $values() [...] // Inlined contents

    static {
        LottieFeatureFlag.MergePathsApi19 = new LottieFeatureFlag("MergePathsApi19", 0, 19);
        LottieFeatureFlag.$VALUES = new LottieFeatureFlag[]{LottieFeatureFlag.MergePathsApi19};
    }

    private LottieFeatureFlag(String s, int v, int v1) {
        super(s, v);
        this.minRequiredSdkVersion = v1;
    }

    public static LottieFeatureFlag valueOf(String s) {
        return (LottieFeatureFlag)Enum.valueOf(LottieFeatureFlag.class, s);
    }

    public static LottieFeatureFlag[] values() {
        return (LottieFeatureFlag[])LottieFeatureFlag.$VALUES.clone();
    }
}

