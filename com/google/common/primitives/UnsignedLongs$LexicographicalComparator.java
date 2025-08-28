package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class UnsignedLongs.LexicographicalComparator extends Enum implements Comparator {
    private static final UnsignedLongs.LexicographicalComparator[] $VALUES;
    public static final enum UnsignedLongs.LexicographicalComparator INSTANCE;

    private static UnsignedLongs.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        UnsignedLongs.LexicographicalComparator.INSTANCE = new UnsignedLongs.LexicographicalComparator("INSTANCE", 0);
        UnsignedLongs.LexicographicalComparator.$VALUES = new UnsignedLongs.LexicographicalComparator[]{UnsignedLongs.LexicographicalComparator.INSTANCE};
    }

    private UnsignedLongs.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((long[])object0), ((long[])object1));
    }

    public int compare(long[] arr_v, long[] arr_v1) {
        int v = Math.min(arr_v.length, arr_v1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            long v2 = arr_v[v1];
            long v3 = arr_v1[v1];
            if(v2 != v3) {
                return x.compare(v2, v3);
            }
        }
        return arr_v.length - arr_v1.length;
    }

    @Override
    public String toString() {
        return "UnsignedLongs.lexicographicalComparator()";
    }

    public static UnsignedLongs.LexicographicalComparator valueOf(String s) {
        return (UnsignedLongs.LexicographicalComparator)Enum.valueOf(UnsignedLongs.LexicographicalComparator.class, s);
    }

    public static UnsignedLongs.LexicographicalComparator[] values() {
        return (UnsignedLongs.LexicographicalComparator[])UnsignedLongs.LexicographicalComparator.$VALUES.clone();
    }
}

