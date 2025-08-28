package com.google.firebase.encoders.proto;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Protobuf.IntEncoding extends Enum {
    private static final Protobuf.IntEncoding[] $VALUES;
    public static final enum Protobuf.IntEncoding DEFAULT;
    public static final enum Protobuf.IntEncoding FIXED;
    public static final enum Protobuf.IntEncoding SIGNED;

    static {
        Protobuf.IntEncoding.DEFAULT = new Protobuf.IntEncoding("DEFAULT", 0);
        Protobuf.IntEncoding.SIGNED = new Protobuf.IntEncoding("SIGNED", 1);
        Protobuf.IntEncoding.FIXED = new Protobuf.IntEncoding("FIXED", 2);
        Protobuf.IntEncoding.$VALUES = new Protobuf.IntEncoding[]{Protobuf.IntEncoding.DEFAULT, Protobuf.IntEncoding.SIGNED, Protobuf.IntEncoding.FIXED};
    }

    private Protobuf.IntEncoding(String s, int v) {
        super(s, v);
    }

    public static Protobuf.IntEncoding valueOf(String s) {
        return (Protobuf.IntEncoding)Enum.valueOf(Protobuf.IntEncoding.class, s);
    }

    public static Protobuf.IntEncoding[] values() {
        return (Protobuf.IntEncoding[])Protobuf.IntEncoding.$VALUES.clone();
    }
}

