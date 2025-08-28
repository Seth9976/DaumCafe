package androidx.constraintlayout.core.parser;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CLToken.Type extends Enum {
    private static final CLToken.Type[] $VALUES;
    public static final enum CLToken.Type FALSE;
    public static final enum CLToken.Type NULL;
    public static final enum CLToken.Type TRUE;
    public static final enum CLToken.Type UNKNOWN;

    private static CLToken.Type[] $values() [...] // Inlined contents

    static {
        CLToken.Type.UNKNOWN = new CLToken.Type("UNKNOWN", 0);
        CLToken.Type.TRUE = new CLToken.Type("TRUE", 1);
        CLToken.Type.FALSE = new CLToken.Type("FALSE", 2);
        CLToken.Type.NULL = new CLToken.Type("NULL", 3);
        CLToken.Type.$VALUES = new CLToken.Type[]{CLToken.Type.UNKNOWN, CLToken.Type.TRUE, CLToken.Type.FALSE, CLToken.Type.NULL};
    }

    private CLToken.Type(String s, int v) {
        super(s, v);
    }

    public static CLToken.Type valueOf(String s) {
        return (CLToken.Type)Enum.valueOf(CLToken.Type.class, s);
    }

    public static CLToken.Type[] values() {
        return (CLToken.Type[])CLToken.Type.$VALUES.clone();
    }
}

