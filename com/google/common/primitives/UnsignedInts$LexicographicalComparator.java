package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class UnsignedInts.LexicographicalComparator extends Enum implements Comparator {
    private static final UnsignedInts.LexicographicalComparator[] $VALUES;
    public static final enum UnsignedInts.LexicographicalComparator INSTANCE;

    private static UnsignedInts.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        UnsignedInts.LexicographicalComparator.INSTANCE = new UnsignedInts.LexicographicalComparator("INSTANCE", 0);
        UnsignedInts.LexicographicalComparator.$VALUES = new UnsignedInts.LexicographicalComparator[]{UnsignedInts.LexicographicalComparator.INSTANCE};
    }

    private UnsignedInts.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((int[])object0), ((int[])object1));
    }

    public int compare(int[] arr_v, int[] arr_v1) {
        int v = Math.min(arr_v.length, arr_v1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = arr_v[v1];
            int v3 = arr_v1[v1];
            if(v2 != v3) {
                return v.compare(v2, v3);
            }
        }
        return arr_v.length - arr_v1.length;
    }

    @Override
    public String toString() {
        return "UnsignedInts.lexicographicalComparator()";
    }

    public static UnsignedInts.LexicographicalComparator valueOf(String s) {
        return (UnsignedInts.LexicographicalComparator)Enum.valueOf(UnsignedInts.LexicographicalComparator.class, s);
    }

    public static UnsignedInts.LexicographicalComparator[] values() {
        return (UnsignedInts.LexicographicalComparator[])UnsignedInts.LexicographicalComparator.$VALUES.clone();
    }
}

