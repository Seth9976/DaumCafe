package androidx.constraintlayout.core.motion;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CustomAttribute.AttributeType extends Enum {
    private static final CustomAttribute.AttributeType[] $VALUES;
    public static final enum CustomAttribute.AttributeType BOOLEAN_TYPE;
    public static final enum CustomAttribute.AttributeType COLOR_DRAWABLE_TYPE;
    public static final enum CustomAttribute.AttributeType COLOR_TYPE;
    public static final enum CustomAttribute.AttributeType DIMENSION_TYPE;
    public static final enum CustomAttribute.AttributeType FLOAT_TYPE;
    public static final enum CustomAttribute.AttributeType INT_TYPE;
    public static final enum CustomAttribute.AttributeType REFERENCE_TYPE;
    public static final enum CustomAttribute.AttributeType STRING_TYPE;

    private static CustomAttribute.AttributeType[] $values() [...] // Inlined contents

    static {
        CustomAttribute.AttributeType.INT_TYPE = new CustomAttribute.AttributeType("INT_TYPE", 0);
        CustomAttribute.AttributeType.FLOAT_TYPE = new CustomAttribute.AttributeType("FLOAT_TYPE", 1);
        CustomAttribute.AttributeType.COLOR_TYPE = new CustomAttribute.AttributeType("COLOR_TYPE", 2);
        CustomAttribute.AttributeType.COLOR_DRAWABLE_TYPE = new CustomAttribute.AttributeType("COLOR_DRAWABLE_TYPE", 3);
        CustomAttribute.AttributeType.STRING_TYPE = new CustomAttribute.AttributeType("STRING_TYPE", 4);
        CustomAttribute.AttributeType.BOOLEAN_TYPE = new CustomAttribute.AttributeType("BOOLEAN_TYPE", 5);
        CustomAttribute.AttributeType.DIMENSION_TYPE = new CustomAttribute.AttributeType("DIMENSION_TYPE", 6);
        CustomAttribute.AttributeType.REFERENCE_TYPE = new CustomAttribute.AttributeType("REFERENCE_TYPE", 7);
        CustomAttribute.AttributeType.$VALUES = new CustomAttribute.AttributeType[]{CustomAttribute.AttributeType.INT_TYPE, CustomAttribute.AttributeType.FLOAT_TYPE, CustomAttribute.AttributeType.COLOR_TYPE, CustomAttribute.AttributeType.COLOR_DRAWABLE_TYPE, CustomAttribute.AttributeType.STRING_TYPE, CustomAttribute.AttributeType.BOOLEAN_TYPE, CustomAttribute.AttributeType.DIMENSION_TYPE, CustomAttribute.AttributeType.REFERENCE_TYPE};
    }

    private CustomAttribute.AttributeType(String s, int v) {
        super(s, v);
    }

    public static CustomAttribute.AttributeType valueOf(String s) {
        return (CustomAttribute.AttributeType)Enum.valueOf(CustomAttribute.AttributeType.class, s);
    }

    public static CustomAttribute.AttributeType[] values() {
        return (CustomAttribute.AttributeType[])CustomAttribute.AttributeType.$VALUES.clone();
    }
}

