package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Floats.LexicographicalComparator extends Enum implements Comparator {
    private static final Floats.LexicographicalComparator[] $VALUES;
    public static final enum Floats.LexicographicalComparator INSTANCE;

    private static Floats.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Floats.LexicographicalComparator.INSTANCE = new Floats.LexicographicalComparator("INSTANCE", 0);
        Floats.LexicographicalComparator.$VALUES = new Floats.LexicographicalComparator[]{Floats.LexicographicalComparator.INSTANCE};
    }

    private Floats.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((float[])object0), ((float[])object1));
    }

    public int compare(float[] arr_f, float[] arr_f1) {
        int v = Math.min(arr_f.length, arr_f1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = Float.compare(arr_f[v1], arr_f1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_f.length - arr_f1.length;
    }

    @Override
    public String toString() {
        return "Floats.lexicographicalComparator()";
    }

    public static Floats.LexicographicalComparator valueOf(String s) {
        return (Floats.LexicographicalComparator)Enum.valueOf(Floats.LexicographicalComparator.class, s);
    }

    public static Floats.LexicographicalComparator[] values() {
        return (Floats.LexicographicalComparator[])Floats.LexicographicalComparator.$VALUES.clone();
    }
}

