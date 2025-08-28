package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Doubles.LexicographicalComparator extends Enum implements Comparator {
    private static final Doubles.LexicographicalComparator[] $VALUES;
    public static final enum Doubles.LexicographicalComparator INSTANCE;

    private static Doubles.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Doubles.LexicographicalComparator.INSTANCE = new Doubles.LexicographicalComparator("INSTANCE", 0);
        Doubles.LexicographicalComparator.$VALUES = new Doubles.LexicographicalComparator[]{Doubles.LexicographicalComparator.INSTANCE};
    }

    private Doubles.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((double[])object0), ((double[])object1));
    }

    public int compare(double[] arr_f, double[] arr_f1) {
        int v = Math.min(arr_f.length, arr_f1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = Double.compare(arr_f[v1], arr_f1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_f.length - arr_f1.length;
    }

    @Override
    public String toString() {
        return "Doubles.lexicographicalComparator()";
    }

    public static Doubles.LexicographicalComparator valueOf(String s) {
        return (Doubles.LexicographicalComparator)Enum.valueOf(Doubles.LexicographicalComparator.class, s);
    }

    public static Doubles.LexicographicalComparator[] values() {
        return (Doubles.LexicographicalComparator[])Doubles.LexicographicalComparator.$VALUES.clone();
    }
}

