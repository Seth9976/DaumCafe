package com.google.common.hash;

import com.google.common.primitives.n;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class LittleEndianByteArray.JavaLittleEndianBytes extends Enum implements G {
    private static final LittleEndianByteArray.JavaLittleEndianBytes[] $VALUES;
    public static final enum LittleEndianByteArray.JavaLittleEndianBytes INSTANCE;

    private static LittleEndianByteArray.JavaLittleEndianBytes[] $values() [...] // Inlined contents

    static {
        LittleEndianByteArray.JavaLittleEndianBytes.INSTANCE = new LittleEndianByteArray.JavaLittleEndianBytes("INSTANCE", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
            public long getLongLittleEndian(byte[] arr_b, int v) {
                return n.fromBytes(arr_b[v + 7], arr_b[v + 6], arr_b[v + 5], arr_b[v + 4], arr_b[v + 3], arr_b[v + 2], arr_b[v + 1], arr_b[v]);
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
            public void putLongLittleEndian(byte[] arr_b, int v, long v1) {
                long v2 = 0xFFL;
                for(int v3 = 0; v3 < 8; ++v3) {
                    arr_b[v + v3] = (byte)(((int)((v1 & v2) >> v3 * 8)));
                    v2 <<= 8;
                }
            }
        };
        LittleEndianByteArray.JavaLittleEndianBytes.$VALUES = new LittleEndianByteArray.JavaLittleEndianBytes[]{LittleEndianByteArray.JavaLittleEndianBytes.INSTANCE};
    }

    private LittleEndianByteArray.JavaLittleEndianBytes(String s, int v) {
        super(s, v);
    }

    public LittleEndianByteArray.JavaLittleEndianBytes(String s, int v, F f0) {
        this(s, v);
    }

    @Override  // com.google.common.hash.G
    public abstract long getLongLittleEndian(byte[] arg1, int arg2);

    @Override  // com.google.common.hash.G
    public abstract void putLongLittleEndian(byte[] arg1, int arg2, long arg3);

    public static LittleEndianByteArray.JavaLittleEndianBytes valueOf(String s) {
        return (LittleEndianByteArray.JavaLittleEndianBytes)Enum.valueOf(LittleEndianByteArray.JavaLittleEndianBytes.class, s);
    }

    public static LittleEndianByteArray.JavaLittleEndianBytes[] values() {
        return (LittleEndianByteArray.JavaLittleEndianBytes[])LittleEndianByteArray.JavaLittleEndianBytes.$VALUES.clone();
    }
}

