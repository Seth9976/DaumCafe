package androidx.constraintlayout.core.parser;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CLParser.TYPE extends Enum {
    private static final CLParser.TYPE[] $VALUES;
    public static final enum CLParser.TYPE ARRAY;
    public static final enum CLParser.TYPE KEY;
    public static final enum CLParser.TYPE NUMBER;
    public static final enum CLParser.TYPE OBJECT;
    public static final enum CLParser.TYPE STRING;
    public static final enum CLParser.TYPE TOKEN;
    public static final enum CLParser.TYPE UNKNOWN;

    private static CLParser.TYPE[] $values() [...] // Inlined contents

    static {
        CLParser.TYPE.UNKNOWN = new CLParser.TYPE("UNKNOWN", 0);
        CLParser.TYPE.OBJECT = new CLParser.TYPE("OBJECT", 1);
        CLParser.TYPE.ARRAY = new CLParser.TYPE("ARRAY", 2);
        CLParser.TYPE.NUMBER = new CLParser.TYPE("NUMBER", 3);
        CLParser.TYPE.STRING = new CLParser.TYPE("STRING", 4);
        CLParser.TYPE.KEY = new CLParser.TYPE("KEY", 5);
        CLParser.TYPE.TOKEN = new CLParser.TYPE("TOKEN", 6);
        CLParser.TYPE.$VALUES = new CLParser.TYPE[]{CLParser.TYPE.UNKNOWN, CLParser.TYPE.OBJECT, CLParser.TYPE.ARRAY, CLParser.TYPE.NUMBER, CLParser.TYPE.STRING, CLParser.TYPE.KEY, CLParser.TYPE.TOKEN};
    }

    private CLParser.TYPE(String s, int v) {
        super(s, v);
    }

    public static CLParser.TYPE valueOf(String s) {
        return (CLParser.TYPE)Enum.valueOf(CLParser.TYPE.class, s);
    }

    public static CLParser.TYPE[] values() {
        return (CLParser.TYPE[])CLParser.TYPE.$VALUES.clone();
    }
}

