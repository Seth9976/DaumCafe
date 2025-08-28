package org.checkerframework.framework.qual;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeKind extends Enum {
    private static final TypeKind[] $VALUES;
    public static final enum TypeKind ARRAY;
    public static final enum TypeKind BOOLEAN;
    public static final enum TypeKind BYTE;
    public static final enum TypeKind CHAR;
    public static final enum TypeKind DECLARED;
    public static final enum TypeKind DOUBLE;
    public static final enum TypeKind ERROR;
    public static final enum TypeKind EXECUTABLE;
    public static final enum TypeKind FLOAT;
    public static final enum TypeKind INT;
    public static final enum TypeKind INTERSECTION;
    public static final enum TypeKind LONG;
    public static final enum TypeKind NONE;
    public static final enum TypeKind NULL;
    public static final enum TypeKind OTHER;
    public static final enum TypeKind PACKAGE;
    public static final enum TypeKind SHORT;
    public static final enum TypeKind TYPEVAR;
    public static final enum TypeKind UNION;
    public static final enum TypeKind VOID;
    public static final enum TypeKind WILDCARD;

    static {
        TypeKind.BOOLEAN = new TypeKind("BOOLEAN", 0);
        TypeKind.BYTE = new TypeKind("BYTE", 1);
        TypeKind.SHORT = new TypeKind("SHORT", 2);
        TypeKind.INT = new TypeKind("INT", 3);
        TypeKind.LONG = new TypeKind("LONG", 4);
        TypeKind.CHAR = new TypeKind("CHAR", 5);
        TypeKind.FLOAT = new TypeKind("FLOAT", 6);
        TypeKind.DOUBLE = new TypeKind("DOUBLE", 7);
        TypeKind.VOID = new TypeKind("VOID", 8);
        TypeKind.NONE = new TypeKind("NONE", 9);
        TypeKind.NULL = new TypeKind("NULL", 10);
        TypeKind.ARRAY = new TypeKind("ARRAY", 11);
        TypeKind.DECLARED = new TypeKind("DECLARED", 12);
        TypeKind.ERROR = new TypeKind("ERROR", 13);
        TypeKind.TYPEVAR = new TypeKind("TYPEVAR", 14);
        TypeKind.WILDCARD = new TypeKind("WILDCARD", 15);
        TypeKind.PACKAGE = new TypeKind("PACKAGE", 16);
        TypeKind.EXECUTABLE = new TypeKind("EXECUTABLE", 17);
        TypeKind.OTHER = new TypeKind("OTHER", 18);
        TypeKind.UNION = new TypeKind("UNION", 19);
        TypeKind.INTERSECTION = new TypeKind("INTERSECTION", 20);
        TypeKind.$VALUES = new TypeKind[]{TypeKind.BOOLEAN, TypeKind.BYTE, TypeKind.SHORT, TypeKind.INT, TypeKind.LONG, TypeKind.CHAR, TypeKind.FLOAT, TypeKind.DOUBLE, TypeKind.VOID, TypeKind.NONE, TypeKind.NULL, TypeKind.ARRAY, TypeKind.DECLARED, TypeKind.ERROR, TypeKind.TYPEVAR, TypeKind.WILDCARD, TypeKind.PACKAGE, TypeKind.EXECUTABLE, TypeKind.OTHER, TypeKind.UNION, TypeKind.INTERSECTION};
    }

    private TypeKind(String s, int v) {
        super(s, v);
    }

    public static TypeKind valueOf(String s) {
        return (TypeKind)Enum.valueOf(TypeKind.class, s);
    }

    public static TypeKind[] values() {
        return (TypeKind[])TypeKind.$VALUES.clone();
    }
}

