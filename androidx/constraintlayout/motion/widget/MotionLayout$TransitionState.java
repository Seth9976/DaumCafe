package androidx.constraintlayout.motion.widget;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class MotionLayout.TransitionState extends Enum {
    private static final MotionLayout.TransitionState[] $VALUES;
    public static final enum MotionLayout.TransitionState FINISHED;
    public static final enum MotionLayout.TransitionState MOVING;
    public static final enum MotionLayout.TransitionState SETUP;
    public static final enum MotionLayout.TransitionState UNDEFINED;

    private static MotionLayout.TransitionState[] $values() [...] // Inlined contents

    static {
        MotionLayout.TransitionState.UNDEFINED = new MotionLayout.TransitionState("UNDEFINED", 0);
        MotionLayout.TransitionState.SETUP = new MotionLayout.TransitionState("SETUP", 1);
        MotionLayout.TransitionState.MOVING = new MotionLayout.TransitionState("MOVING", 2);
        MotionLayout.TransitionState.FINISHED = new MotionLayout.TransitionState("FINISHED", 3);
        MotionLayout.TransitionState.$VALUES = new MotionLayout.TransitionState[]{MotionLayout.TransitionState.UNDEFINED, MotionLayout.TransitionState.SETUP, MotionLayout.TransitionState.MOVING, MotionLayout.TransitionState.FINISHED};
    }

    private MotionLayout.TransitionState(String s, int v) {
        super(s, v);
    }

    public static MotionLayout.TransitionState valueOf(String s) {
        return (MotionLayout.TransitionState)Enum.valueOf(MotionLayout.TransitionState.class, s);
    }

    public static MotionLayout.TransitionState[] values() {
        return (MotionLayout.TransitionState[])MotionLayout.TransitionState.$VALUES.clone();
    }
}

