package org.checkerframework.framework.qual;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeUseLocation extends Enum {
    private static final TypeUseLocation[] $VALUES;
    public static final enum TypeUseLocation ALL;
    public static final enum TypeUseLocation CONSTRUCTOR_RESULT;
    public static final enum TypeUseLocation EXCEPTION_PARAMETER;
    public static final enum TypeUseLocation EXPLICIT_LOWER_BOUND;
    public static final enum TypeUseLocation EXPLICIT_UPPER_BOUND;
    public static final enum TypeUseLocation FIELD;
    public static final enum TypeUseLocation IMPLICIT_LOWER_BOUND;
    public static final enum TypeUseLocation IMPLICIT_UPPER_BOUND;
    public static final enum TypeUseLocation LOCAL_VARIABLE;
    public static final enum TypeUseLocation LOWER_BOUND;
    public static final enum TypeUseLocation OTHERWISE;
    public static final enum TypeUseLocation PARAMETER;
    public static final enum TypeUseLocation RECEIVER;
    public static final enum TypeUseLocation RESOURCE_VARIABLE;
    public static final enum TypeUseLocation RETURN;
    public static final enum TypeUseLocation UPPER_BOUND;

    static {
        TypeUseLocation.FIELD = new TypeUseLocation("FIELD", 0);
        TypeUseLocation.LOCAL_VARIABLE = new TypeUseLocation("LOCAL_VARIABLE", 1);
        TypeUseLocation.RESOURCE_VARIABLE = new TypeUseLocation("RESOURCE_VARIABLE", 2);
        TypeUseLocation.EXCEPTION_PARAMETER = new TypeUseLocation("EXCEPTION_PARAMETER", 3);
        TypeUseLocation.RECEIVER = new TypeUseLocation("RECEIVER", 4);
        TypeUseLocation.PARAMETER = new TypeUseLocation("PARAMETER", 5);
        TypeUseLocation.RETURN = new TypeUseLocation("RETURN", 6);
        TypeUseLocation.CONSTRUCTOR_RESULT = new TypeUseLocation("CONSTRUCTOR_RESULT", 7);
        TypeUseLocation.LOWER_BOUND = new TypeUseLocation("LOWER_BOUND", 8);
        TypeUseLocation.EXPLICIT_LOWER_BOUND = new TypeUseLocation("EXPLICIT_LOWER_BOUND", 9);
        TypeUseLocation.IMPLICIT_LOWER_BOUND = new TypeUseLocation("IMPLICIT_LOWER_BOUND", 10);
        TypeUseLocation.UPPER_BOUND = new TypeUseLocation("UPPER_BOUND", 11);
        TypeUseLocation.EXPLICIT_UPPER_BOUND = new TypeUseLocation("EXPLICIT_UPPER_BOUND", 12);
        TypeUseLocation.IMPLICIT_UPPER_BOUND = new TypeUseLocation("IMPLICIT_UPPER_BOUND", 13);
        TypeUseLocation.OTHERWISE = new TypeUseLocation("OTHERWISE", 14);
        TypeUseLocation.ALL = new TypeUseLocation("ALL", 15);
        TypeUseLocation.$VALUES = new TypeUseLocation[]{TypeUseLocation.FIELD, TypeUseLocation.LOCAL_VARIABLE, TypeUseLocation.RESOURCE_VARIABLE, TypeUseLocation.EXCEPTION_PARAMETER, TypeUseLocation.RECEIVER, TypeUseLocation.PARAMETER, TypeUseLocation.RETURN, TypeUseLocation.CONSTRUCTOR_RESULT, TypeUseLocation.LOWER_BOUND, TypeUseLocation.EXPLICIT_LOWER_BOUND, TypeUseLocation.IMPLICIT_LOWER_BOUND, TypeUseLocation.UPPER_BOUND, TypeUseLocation.EXPLICIT_UPPER_BOUND, TypeUseLocation.IMPLICIT_UPPER_BOUND, TypeUseLocation.OTHERWISE, TypeUseLocation.ALL};
    }

    private TypeUseLocation(String s, int v) {
        super(s, v);
    }

    public static TypeUseLocation valueOf(String s) {
        return (TypeUseLocation)Enum.valueOf(TypeUseLocation.class, s);
    }

    public static TypeUseLocation[] values() {
        return (TypeUseLocation[])TypeUseLocation.$VALUES.clone();
    }
}

