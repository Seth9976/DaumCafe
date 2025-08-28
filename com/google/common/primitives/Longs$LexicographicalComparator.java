package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Longs.LexicographicalComparator extends Enum implements Comparator {
    private static final Longs.LexicographicalComparator[] $VALUES;
    public static final enum Longs.LexicographicalComparator INSTANCE;

    private static Longs.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Longs.LexicographicalComparator.INSTANCE = new Longs.LexicographicalComparator("INSTANCE", 0);
        Longs.LexicographicalComparator.$VALUES = new Longs.LexicographicalComparator[]{Longs.LexicographicalComparator.INSTANCE};
    }

    private Longs.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((long[])object0), ((long[])object1));
    }

    public int compare(long[] arr_v, long[] arr_v1) {
        int v = Math.min(arr_v.length, arr_v1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = n.compare(arr_v[v1], arr_v1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_v.length - arr_v1.length;
    }

    @Override
    public String toString() {
        return "Longs.lexicographicalComparator()";
    }

    public static Longs.LexicographicalComparator valueOf(String s) {
        return (Longs.LexicographicalComparator)Enum.valueOf(Longs.LexicographicalComparator.class, s);
    }

    public static Longs.LexicographicalComparator[] values() {
        return (Longs.LexicographicalComparator[])Longs.LexicographicalComparator.$VALUES.clone();
    }
}

