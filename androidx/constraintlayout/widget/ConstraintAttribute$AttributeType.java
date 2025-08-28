package androidx.constraintlayout.widget;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConstraintAttribute.AttributeType extends Enum {
    private static final ConstraintAttribute.AttributeType[] $VALUES;
    public static final enum ConstraintAttribute.AttributeType BOOLEAN_TYPE;
    public static final enum ConstraintAttribute.AttributeType COLOR_DRAWABLE_TYPE;
    public static final enum ConstraintAttribute.AttributeType COLOR_TYPE;
    public static final enum ConstraintAttribute.AttributeType DIMENSION_TYPE;
    public static final enum ConstraintAttribute.AttributeType FLOAT_TYPE;
    public static final enum ConstraintAttribute.AttributeType INT_TYPE;
    public static final enum ConstraintAttribute.AttributeType REFERENCE_TYPE;
    public static final enum ConstraintAttribute.AttributeType STRING_TYPE;

    private static ConstraintAttribute.AttributeType[] $values() [...] // Inlined contents

    static {
        ConstraintAttribute.AttributeType.INT_TYPE = new ConstraintAttribute.AttributeType("INT_TYPE", 0);
        ConstraintAttribute.AttributeType.FLOAT_TYPE = new ConstraintAttribute.AttributeType("FLOAT_TYPE", 1);
        ConstraintAttribute.AttributeType.COLOR_TYPE = new ConstraintAttribute.AttributeType("COLOR_TYPE", 2);
        ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE = new ConstraintAttribute.AttributeType("COLOR_DRAWABLE_TYPE", 3);
        ConstraintAttribute.AttributeType.STRING_TYPE = new ConstraintAttribute.AttributeType("STRING_TYPE", 4);
        ConstraintAttribute.AttributeType.BOOLEAN_TYPE = new ConstraintAttribute.AttributeType("BOOLEAN_TYPE", 5);
        ConstraintAttribute.AttributeType.DIMENSION_TYPE = new ConstraintAttribute.AttributeType("DIMENSION_TYPE", 6);
        ConstraintAttribute.AttributeType.REFERENCE_TYPE = new ConstraintAttribute.AttributeType("REFERENCE_TYPE", 7);
        ConstraintAttribute.AttributeType.$VALUES = new ConstraintAttribute.AttributeType[]{ConstraintAttribute.AttributeType.INT_TYPE, ConstraintAttribute.AttributeType.FLOAT_TYPE, ConstraintAttribute.AttributeType.COLOR_TYPE, ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE, ConstraintAttribute.AttributeType.STRING_TYPE, ConstraintAttribute.AttributeType.BOOLEAN_TYPE, ConstraintAttribute.AttributeType.DIMENSION_TYPE, ConstraintAttribute.AttributeType.REFERENCE_TYPE};
    }

    private ConstraintAttribute.AttributeType(String s, int v) {
        super(s, v);
    }

    public static ConstraintAttribute.AttributeType valueOf(String s) {
        return (ConstraintAttribute.AttributeType)Enum.valueOf(ConstraintAttribute.AttributeType.class, s);
    }

    public static ConstraintAttribute.AttributeType[] values() {
        return (ConstraintAttribute.AttributeType[])ConstraintAttribute.AttributeType.$VALUES.clone();
    }
}

