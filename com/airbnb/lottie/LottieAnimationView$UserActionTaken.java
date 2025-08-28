package com.airbnb.lottie;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class LottieAnimationView.UserActionTaken extends Enum {
    private static final LottieAnimationView.UserActionTaken[] $VALUES;
    public static final enum LottieAnimationView.UserActionTaken PLAY_OPTION;
    public static final enum LottieAnimationView.UserActionTaken SET_ANIMATION;
    public static final enum LottieAnimationView.UserActionTaken SET_IMAGE_ASSETS;
    public static final enum LottieAnimationView.UserActionTaken SET_PROGRESS;
    public static final enum LottieAnimationView.UserActionTaken SET_REPEAT_COUNT;
    public static final enum LottieAnimationView.UserActionTaken SET_REPEAT_MODE;

    private static LottieAnimationView.UserActionTaken[] $values() [...] // Inlined contents

    static {
        LottieAnimationView.UserActionTaken.SET_ANIMATION = new LottieAnimationView.UserActionTaken("SET_ANIMATION", 0);
        LottieAnimationView.UserActionTaken.SET_PROGRESS = new LottieAnimationView.UserActionTaken("SET_PROGRESS", 1);
        LottieAnimationView.UserActionTaken.SET_REPEAT_MODE = new LottieAnimationView.UserActionTaken("SET_REPEAT_MODE", 2);
        LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT = new LottieAnimationView.UserActionTaken("SET_REPEAT_COUNT", 3);
        LottieAnimationView.UserActionTaken.SET_IMAGE_ASSETS = new LottieAnimationView.UserActionTaken("SET_IMAGE_ASSETS", 4);
        LottieAnimationView.UserActionTaken.PLAY_OPTION = new LottieAnimationView.UserActionTaken("PLAY_OPTION", 5);
        LottieAnimationView.UserActionTaken.$VALUES = new LottieAnimationView.UserActionTaken[]{LottieAnimationView.UserActionTaken.SET_ANIMATION, LottieAnimationView.UserActionTaken.SET_PROGRESS, LottieAnimationView.UserActionTaken.SET_REPEAT_MODE, LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT, LottieAnimationView.UserActionTaken.SET_IMAGE_ASSETS, LottieAnimationView.UserActionTaken.PLAY_OPTION};
    }

    private LottieAnimationView.UserActionTaken(String s, int v) {
        super(s, v);
    }

    public static LottieAnimationView.UserActionTaken valueOf(String s) {
        return (LottieAnimationView.UserActionTaken)Enum.valueOf(LottieAnimationView.UserActionTaken.class, s);
    }

    public static LottieAnimationView.UserActionTaken[] values() {
        return (LottieAnimationView.UserActionTaken[])LottieAnimationView.UserActionTaken.$VALUES.clone();
    }
}

