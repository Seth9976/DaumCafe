package com.google.common.hash;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class LittleEndianByteArray.UnsafeByteArray extends Enum implements G {
    private static final LittleEndianByteArray.UnsafeByteArray[] $VALUES;
    private static final int BYTE_ARRAY_BASE_OFFSET;
    public static final enum LittleEndianByteArray.UnsafeByteArray UNSAFE_BIG_ENDIAN;
    public static final enum LittleEndianByteArray.UnsafeByteArray UNSAFE_LITTLE_ENDIAN;
    private static final Unsafe theUnsafe;

    private static LittleEndianByteArray.UnsafeByteArray[] $values() [...] // Inlined contents

    static {
        Unsafe unsafe0;
        LittleEndianByteArray.UnsafeByteArray.UNSAFE_LITTLE_ENDIAN = new LittleEndianByteArray.UnsafeByteArray("UNSAFE_LITTLE_ENDIAN", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
            public long getLongLittleEndian(byte[] arr_b, int v) {
                return LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(arr_b, ((long)v) + ((long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET));
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
            public void putLongLittleEndian(byte[] arr_b, int v, long v1) {
                LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(arr_b, ((long)v) + ((long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET), v1);
            }
        };
        LittleEndianByteArray.UnsafeByteArray.UNSAFE_BIG_ENDIAN = new LittleEndianByteArray.UnsafeByteArray("UNSAFE_BIG_ENDIAN", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
            public long getLongLittleEndian(byte[] arr_b, int v) {
                return Long.reverseBytes(LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(arr_b, ((long)v) + ((long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET)));
            }

            @Override  // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
            public void putLongLittleEndian(byte[] arr_b, int v, long v1) {
                LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(arr_b, ((long)v) + ((long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET), Long.reverseBytes(v1));
            }
        };
        LittleEndianByteArray.UnsafeByteArray.$VALUES = new LittleEndianByteArray.UnsafeByteArray[]{LittleEndianByteArray.UnsafeByteArray.UNSAFE_LITTLE_ENDIAN, LittleEndianByteArray.UnsafeByteArray.UNSAFE_BIG_ENDIAN};
        try {
            unsafe0 = Unsafe.getUnsafe();
        }
        catch(SecurityException unused_ex) {
            try {
                unsafe0 = (Unsafe)AccessController.doPrivileged(new H());
            }
            catch(PrivilegedActionException privilegedActionException0) {
                throw new RuntimeException("Could not initialize intrinsics", privilegedActionException0.getCause());
            }
        }
        LittleEndianByteArray.UnsafeByteArray.theUnsafe = unsafe0;
        LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET = unsafe0.arrayBaseOffset(byte[].class);
        if(unsafe0.arrayIndexScale(byte[].class) != 1) {
            throw new AssertionError();
        }
    }

    private LittleEndianByteArray.UnsafeByteArray(String s, int v) {
        super(s, v);
    }

    public LittleEndianByteArray.UnsafeByteArray(String s, int v, F f0) {
        this(s, v);
    }

    @Override  // com.google.common.hash.G
    public abstract long getLongLittleEndian(byte[] arg1, int arg2);

    private static Unsafe getUnsafe() [...] // Inlined contents

    @Override  // com.google.common.hash.G
    public abstract void putLongLittleEndian(byte[] arg1, int arg2, long arg3);

    public static LittleEndianByteArray.UnsafeByteArray valueOf(String s) {
        return (LittleEndianByteArray.UnsafeByteArray)Enum.valueOf(LittleEndianByteArray.UnsafeByteArray.class, s);
    }

    public static LittleEndianByteArray.UnsafeByteArray[] values() {
        return (LittleEndianByteArray.UnsafeByteArray[])LittleEndianByteArray.UnsafeByteArray.$VALUES.clone();
    }
}

