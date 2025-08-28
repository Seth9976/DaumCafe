package org.checkerframework.framework.qual;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LiteralKind extends Enum {
    private static final LiteralKind[] $VALUES;
    public static final enum LiteralKind ALL;
    public static final enum LiteralKind BOOLEAN;
    public static final enum LiteralKind CHAR;
    public static final enum LiteralKind DOUBLE;
    public static final enum LiteralKind FLOAT;
    public static final enum LiteralKind INT;
    public static final enum LiteralKind LONG;
    public static final enum LiteralKind NULL;
    public static final enum LiteralKind PRIMITIVE;
    public static final enum LiteralKind STRING;

    static {
        LiteralKind.NULL = new LiteralKind("NULL", 0);
        LiteralKind.INT = new LiteralKind("INT", 1);
        LiteralKind.LONG = new LiteralKind("LONG", 2);
        LiteralKind.FLOAT = new LiteralKind("FLOAT", 3);
        LiteralKind.DOUBLE = new LiteralKind("DOUBLE", 4);
        LiteralKind.BOOLEAN = new LiteralKind("BOOLEAN", 5);
        LiteralKind.CHAR = new LiteralKind("CHAR", 6);
        LiteralKind.STRING = new LiteralKind("STRING", 7);
        LiteralKind.ALL = new LiteralKind("ALL", 8);
        LiteralKind.PRIMITIVE = new LiteralKind("PRIMITIVE", 9);
        LiteralKind.$VALUES = new LiteralKind[]{LiteralKind.NULL, LiteralKind.INT, LiteralKind.LONG, LiteralKind.FLOAT, LiteralKind.DOUBLE, LiteralKind.BOOLEAN, LiteralKind.CHAR, LiteralKind.STRING, LiteralKind.ALL, LiteralKind.PRIMITIVE};
    }

    private LiteralKind(String s, int v) {
        super(s, v);
    }

    public static List allLiteralKinds() {
        List list0 = new ArrayList(Arrays.asList(LiteralKind.values()));
        ((ArrayList)list0).remove(LiteralKind.ALL);
        ((ArrayList)list0).remove(LiteralKind.PRIMITIVE);
        return list0;
    }

    public static List primitiveLiteralKinds() {
        return Arrays.asList(new LiteralKind[]{LiteralKind.INT, LiteralKind.LONG, LiteralKind.FLOAT, LiteralKind.DOUBLE, LiteralKind.BOOLEAN, LiteralKind.CHAR});
    }

    public static LiteralKind valueOf(String s) {
        return (LiteralKind)Enum.valueOf(LiteralKind.class, s);
    }

    public static LiteralKind[] values() {
        return (LiteralKind[])LiteralKind.$VALUES.clone();
    }
}

