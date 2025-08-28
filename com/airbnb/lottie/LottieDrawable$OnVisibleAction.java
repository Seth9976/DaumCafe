package com.airbnb.lottie;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class LottieDrawable.OnVisibleAction extends Enum {
    private static final LottieDrawable.OnVisibleAction[] $VALUES;
    public static final enum LottieDrawable.OnVisibleAction NONE;
    public static final enum LottieDrawable.OnVisibleAction PLAY;
    public static final enum LottieDrawable.OnVisibleAction RESUME;

    private static LottieDrawable.OnVisibleAction[] $values() [...] // Inlined contents

    static {
        LottieDrawable.OnVisibleAction.NONE = new LottieDrawable.OnVisibleAction("NONE", 0);
        LottieDrawable.OnVisibleAction.PLAY = new LottieDrawable.OnVisibleAction("PLAY", 1);
        LottieDrawable.OnVisibleAction.RESUME = new LottieDrawable.OnVisibleAction("RESUME", 2);
        LottieDrawable.OnVisibleAction.$VALUES = new LottieDrawable.OnVisibleAction[]{LottieDrawable.OnVisibleAction.NONE, LottieDrawable.OnVisibleAction.PLAY, LottieDrawable.OnVisibleAction.RESUME};
    }

    private LottieDrawable.OnVisibleAction(String s, int v) {
        super(s, v);
    }

    public static LottieDrawable.OnVisibleAction valueOf(String s) {
        return (LottieDrawable.OnVisibleAction)Enum.valueOf(LottieDrawable.OnVisibleAction.class, s);
    }

    public static LottieDrawable.OnVisibleAction[] values() {
        return (LottieDrawable.OnVisibleAction[])LottieDrawable.OnVisibleAction.$VALUES.clone();
    }
}

