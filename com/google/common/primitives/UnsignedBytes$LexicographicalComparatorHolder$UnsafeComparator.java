package com.google.common.primitives;

import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Comparator;
import sun.misc.Unsafe;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator extends Enum implements Comparator {
    private static final UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[] $VALUES;
    static final boolean BIG_ENDIAN;
    static final int BYTE_ARRAY_BASE_OFFSET;
    public static final enum UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator INSTANCE;
    static final Unsafe theUnsafe;

    private static UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[] $values() [...] // Inlined contents

    static {
        Unsafe unsafe0;
        UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.INSTANCE = new UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator("INSTANCE", 0);
        UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.$VALUES = new UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[]{UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.INSTANCE};
        UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
        try {
            unsafe0 = Unsafe.getUnsafe();
        }
        catch(SecurityException unused_ex) {
            try {
                unsafe0 = (Unsafe)AccessController.doPrivileged(new s());
            }
            catch(PrivilegedActionException privilegedActionException0) {
                throw new RuntimeException("Could not initialize intrinsics", privilegedActionException0.getCause());
            }
        }
        UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.theUnsafe = unsafe0;
        int v = unsafe0.arrayBaseOffset(byte[].class);
        UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.BYTE_ARRAY_BASE_OFFSET = v;
        if(!"64".equals(System.getProperty("sun.arch.data.model")) || v % 8 != 0 || unsafe0.arrayIndexScale(byte[].class) != 1) {
            throw new Error();
        }
    }

    private UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((byte[])object0), ((byte[])object1));
    }

    public int compare(byte[] arr_b, byte[] arr_b1) {
        int v = Math.min(arr_b.length, arr_b1.length);
        int v1;
        for(v1 = 0; v1 < (v & -8); v1 += 8) {
            long v2 = UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.theUnsafe.getLong(arr_b, ((long)UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.BYTE_ARRAY_BASE_OFFSET) + ((long)v1));
            long v3 = UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.theUnsafe.getLong(arr_b1, ((long)UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.BYTE_ARRAY_BASE_OFFSET) + ((long)v1));
            if(v2 != v3) {
                if(UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.BIG_ENDIAN) {
                    return x.compare(v2, v3);
                }
                int v4 = Long.numberOfTrailingZeros(v2 ^ v3);
                return ((int)(v2 >>> (v4 & -8) & 0xFFL)) - ((int)(v3 >>> (v4 & -8) & 0xFFL));
            }
        }
        while(v1 < v) {
            int v5 = u.compare(arr_b[v1], arr_b1[v1]);
            if(v5 != 0) {
                return v5;
            }
            ++v1;
        }
        return arr_b.length - arr_b1.length;
    }

    private static Unsafe getUnsafe() [...] // Inlined contents

    @Override
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
    }

    public static UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator valueOf(String s) {
        return (UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator)Enum.valueOf(UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.class, s);
    }

    public static UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[] values() {
        return (UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[])UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.$VALUES.clone();
    }
}

