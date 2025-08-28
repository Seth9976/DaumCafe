package androidx.constraintlayout.core.state;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConstraintSetParser.MotionLayoutDebugFlags extends Enum {
    private static final ConstraintSetParser.MotionLayoutDebugFlags[] $VALUES;
    public static final enum ConstraintSetParser.MotionLayoutDebugFlags NONE;
    public static final enum ConstraintSetParser.MotionLayoutDebugFlags SHOW_ALL;
    public static final enum ConstraintSetParser.MotionLayoutDebugFlags UNKNOWN;

    private static ConstraintSetParser.MotionLayoutDebugFlags[] $values() [...] // Inlined contents

    static {
        ConstraintSetParser.MotionLayoutDebugFlags.NONE = new ConstraintSetParser.MotionLayoutDebugFlags("NONE", 0);
        ConstraintSetParser.MotionLayoutDebugFlags.SHOW_ALL = new ConstraintSetParser.MotionLayoutDebugFlags("SHOW_ALL", 1);
        ConstraintSetParser.MotionLayoutDebugFlags.UNKNOWN = new ConstraintSetParser.MotionLayoutDebugFlags("UNKNOWN", 2);
        ConstraintSetParser.MotionLayoutDebugFlags.$VALUES = new ConstraintSetParser.MotionLayoutDebugFlags[]{ConstraintSetParser.MotionLayoutDebugFlags.NONE, ConstraintSetParser.MotionLayoutDebugFlags.SHOW_ALL, ConstraintSetParser.MotionLayoutDebugFlags.UNKNOWN};
    }

    private ConstraintSetParser.MotionLayoutDebugFlags(String s, int v) {
        super(s, v);
    }

    public static ConstraintSetParser.MotionLayoutDebugFlags valueOf(String s) {
        return (ConstraintSetParser.MotionLayoutDebugFlags)Enum.valueOf(ConstraintSetParser.MotionLayoutDebugFlags.class, s);
    }

    public static ConstraintSetParser.MotionLayoutDebugFlags[] values() {
        return (ConstraintSetParser.MotionLayoutDebugFlags[])ConstraintSetParser.MotionLayoutDebugFlags.$VALUES.clone();
    }
}

