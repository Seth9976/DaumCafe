package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator extends Enum implements Comparator {
    private static final UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[] $VALUES;
    public static final enum UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator INSTANCE;

    private static UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[] $values() [...] // Inlined contents

    static {
        UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.INSTANCE = new UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator("INSTANCE", 0);
        UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.$VALUES = new UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[]{UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.INSTANCE};
    }

    private UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((byte[])object0), ((byte[])object1));
    }

    public int compare(byte[] arr_b, byte[] arr_b1) {
        int v = Math.min(arr_b.length, arr_b1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = u.compare(arr_b[v1], arr_b1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_b.length - arr_b1.length;
    }

    @Override
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    public static UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator valueOf(String s) {
        return (UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator)Enum.valueOf(UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.class, s);
    }

    public static UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[] values() {
        return (UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[])UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.$VALUES.clone();
    }
}

