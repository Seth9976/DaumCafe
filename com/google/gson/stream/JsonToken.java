package com.google.gson.stream;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JsonToken extends Enum {
    private static final JsonToken[] $VALUES;
    public static final enum JsonToken BEGIN_ARRAY;
    public static final enum JsonToken BEGIN_OBJECT;
    public static final enum JsonToken BOOLEAN;
    public static final enum JsonToken END_ARRAY;
    public static final enum JsonToken END_DOCUMENT;
    public static final enum JsonToken END_OBJECT;
    public static final enum JsonToken NAME;
    public static final enum JsonToken NULL;
    public static final enum JsonToken NUMBER;
    public static final enum JsonToken STRING;

    static {
        JsonToken.BEGIN_ARRAY = new JsonToken("BEGIN_ARRAY", 0);
        JsonToken.END_ARRAY = new JsonToken("END_ARRAY", 1);
        JsonToken.BEGIN_OBJECT = new JsonToken("BEGIN_OBJECT", 2);
        JsonToken.END_OBJECT = new JsonToken("END_OBJECT", 3);
        JsonToken.NAME = new JsonToken("NAME", 4);
        JsonToken.STRING = new JsonToken("STRING", 5);
        JsonToken.NUMBER = new JsonToken("NUMBER", 6);
        JsonToken.BOOLEAN = new JsonToken("BOOLEAN", 7);
        JsonToken.NULL = new JsonToken("NULL", 8);
        JsonToken.END_DOCUMENT = new JsonToken("END_DOCUMENT", 9);
        JsonToken.$VALUES = new JsonToken[]{JsonToken.BEGIN_ARRAY, JsonToken.END_ARRAY, JsonToken.BEGIN_OBJECT, JsonToken.END_OBJECT, JsonToken.NAME, JsonToken.STRING, JsonToken.NUMBER, JsonToken.BOOLEAN, JsonToken.NULL, JsonToken.END_DOCUMENT};
    }

    private JsonToken(String s, int v) {
        super(s, v);
    }

    public static JsonToken valueOf(String s) {
        return (JsonToken)Enum.valueOf(JsonToken.class, s);
    }

    public static JsonToken[] values() {
        return (JsonToken[])JsonToken.$VALUES.clone();
    }
}

