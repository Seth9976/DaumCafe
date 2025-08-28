package androidx.constraintlayout.core.widgets;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConstraintWidget.DimensionBehaviour extends Enum {
    private static final ConstraintWidget.DimensionBehaviour[] $VALUES;
    public static final enum ConstraintWidget.DimensionBehaviour FIXED;
    public static final enum ConstraintWidget.DimensionBehaviour MATCH_CONSTRAINT;
    public static final enum ConstraintWidget.DimensionBehaviour MATCH_PARENT;
    public static final enum ConstraintWidget.DimensionBehaviour WRAP_CONTENT;

    private static ConstraintWidget.DimensionBehaviour[] $values() [...] // Inlined contents

    static {
        ConstraintWidget.DimensionBehaviour.FIXED = new ConstraintWidget.DimensionBehaviour("FIXED", 0);
        ConstraintWidget.DimensionBehaviour.WRAP_CONTENT = new ConstraintWidget.DimensionBehaviour("WRAP_CONTENT", 1);
        ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT = new ConstraintWidget.DimensionBehaviour("MATCH_CONSTRAINT", 2);
        ConstraintWidget.DimensionBehaviour.MATCH_PARENT = new ConstraintWidget.DimensionBehaviour("MATCH_PARENT", 3);
        ConstraintWidget.DimensionBehaviour.$VALUES = new ConstraintWidget.DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT, ConstraintWidget.DimensionBehaviour.MATCH_PARENT};
    }

    private ConstraintWidget.DimensionBehaviour(String s, int v) {
        super(s, v);
    }

    public static ConstraintWidget.DimensionBehaviour valueOf(String s) {
        return (ConstraintWidget.DimensionBehaviour)Enum.valueOf(ConstraintWidget.DimensionBehaviour.class, s);
    }

    public static ConstraintWidget.DimensionBehaviour[] values() {
        return (ConstraintWidget.DimensionBehaviour[])ConstraintWidget.DimensionBehaviour.$VALUES.clone();
    }
}

