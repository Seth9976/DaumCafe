package com.airbnb.lottie.parser.moshi;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JsonReader.Token extends Enum {
    private static final JsonReader.Token[] $VALUES;
    public static final enum JsonReader.Token BEGIN_ARRAY;
    public static final enum JsonReader.Token BEGIN_OBJECT;
    public static final enum JsonReader.Token BOOLEAN;
    public static final enum JsonReader.Token END_ARRAY;
    public static final enum JsonReader.Token END_DOCUMENT;
    public static final enum JsonReader.Token END_OBJECT;
    public static final enum JsonReader.Token NAME;
    public static final enum JsonReader.Token NULL;
    public static final enum JsonReader.Token NUMBER;
    public static final enum JsonReader.Token STRING;

    private static JsonReader.Token[] $values() [...] // Inlined contents

    static {
        JsonReader.Token.BEGIN_ARRAY = new JsonReader.Token("BEGIN_ARRAY", 0);
        JsonReader.Token.END_ARRAY = new JsonReader.Token("END_ARRAY", 1);
        JsonReader.Token.BEGIN_OBJECT = new JsonReader.Token("BEGIN_OBJECT", 2);
        JsonReader.Token.END_OBJECT = new JsonReader.Token("END_OBJECT", 3);
        JsonReader.Token.NAME = new JsonReader.Token("NAME", 4);
        JsonReader.Token.STRING = new JsonReader.Token("STRING", 5);
        JsonReader.Token.NUMBER = new JsonReader.Token("NUMBER", 6);
        JsonReader.Token.BOOLEAN = new JsonReader.Token("BOOLEAN", 7);
        JsonReader.Token.NULL = new JsonReader.Token("NULL", 8);
        JsonReader.Token.END_DOCUMENT = new JsonReader.Token("END_DOCUMENT", 9);
        JsonReader.Token.$VALUES = new JsonReader.Token[]{JsonReader.Token.BEGIN_ARRAY, JsonReader.Token.END_ARRAY, JsonReader.Token.BEGIN_OBJECT, JsonReader.Token.END_OBJECT, JsonReader.Token.NAME, JsonReader.Token.STRING, JsonReader.Token.NUMBER, JsonReader.Token.BOOLEAN, JsonReader.Token.NULL, JsonReader.Token.END_DOCUMENT};
    }

    private JsonReader.Token(String s, int v) {
        super(s, v);
    }

    public static JsonReader.Token valueOf(String s) {
        return (JsonReader.Token)Enum.valueOf(JsonReader.Token.class, s);
    }

    public static JsonReader.Token[] values() {
        return (JsonReader.Token[])JsonReader.Token.$VALUES.clone();
    }
}

