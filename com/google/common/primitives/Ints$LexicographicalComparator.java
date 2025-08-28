package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Ints.LexicographicalComparator extends Enum implements Comparator {
    private static final Ints.LexicographicalComparator[] $VALUES;
    public static final enum Ints.LexicographicalComparator INSTANCE;

    private static Ints.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Ints.LexicographicalComparator.INSTANCE = new Ints.LexicographicalComparator("INSTANCE", 0);
        Ints.LexicographicalComparator.$VALUES = new Ints.LexicographicalComparator[]{Ints.LexicographicalComparator.INSTANCE};
    }

    private Ints.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((int[])object0), ((int[])object1));
    }

    public int compare(int[] arr_v, int[] arr_v1) {
        int v = Math.min(arr_v.length, arr_v1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = l.compare(arr_v[v1], arr_v1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_v.length - arr_v1.length;
    }

    @Override
    public String toString() {
        return "Ints.lexicographicalComparator()";
    }

    public static Ints.LexicographicalComparator valueOf(String s) {
        return (Ints.LexicographicalComparator)Enum.valueOf(Ints.LexicographicalComparator.class, s);
    }

    public static Ints.LexicographicalComparator[] values() {
        return (Ints.LexicographicalComparator[])Ints.LexicographicalComparator.$VALUES.clone();
    }
}

