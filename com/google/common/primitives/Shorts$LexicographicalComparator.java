package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Shorts.LexicographicalComparator extends Enum implements Comparator {
    private static final Shorts.LexicographicalComparator[] $VALUES;
    public static final enum Shorts.LexicographicalComparator INSTANCE;

    private static Shorts.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Shorts.LexicographicalComparator.INSTANCE = new Shorts.LexicographicalComparator("INSTANCE", 0);
        Shorts.LexicographicalComparator.$VALUES = new Shorts.LexicographicalComparator[]{Shorts.LexicographicalComparator.INSTANCE};
    }

    private Shorts.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((short[])object0), ((short[])object1));
    }

    public int compare(short[] arr_v, short[] arr_v1) {
        int v = Math.min(arr_v.length, arr_v1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = q.compare(arr_v[v1], arr_v1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_v.length - arr_v1.length;
    }

    @Override
    public String toString() {
        return "Shorts.lexicographicalComparator()";
    }

    public static Shorts.LexicographicalComparator valueOf(String s) {
        return (Shorts.LexicographicalComparator)Enum.valueOf(Shorts.LexicographicalComparator.class, s);
    }

    public static Shorts.LexicographicalComparator[] values() {
        return (Shorts.LexicographicalComparator[])Shorts.LexicographicalComparator.$VALUES.clone();
    }
}

