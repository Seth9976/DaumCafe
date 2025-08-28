package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Booleans.LexicographicalComparator extends Enum implements Comparator {
    private static final Booleans.LexicographicalComparator[] $VALUES;
    public static final enum Booleans.LexicographicalComparator INSTANCE;

    private static Booleans.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Booleans.LexicographicalComparator.INSTANCE = new Booleans.LexicographicalComparator("INSTANCE", 0);
        Booleans.LexicographicalComparator.$VALUES = new Booleans.LexicographicalComparator[]{Booleans.LexicographicalComparator.INSTANCE};
    }

    private Booleans.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((boolean[])object0), ((boolean[])object1));
    }

    public int compare(boolean[] arr_z, boolean[] arr_z1) {
        int v = Math.min(arr_z.length, arr_z1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = a.compare(arr_z[v1], arr_z1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_z.length - arr_z1.length;
    }

    @Override
    public String toString() {
        return "Booleans.lexicographicalComparator()";
    }

    public static Booleans.LexicographicalComparator valueOf(String s) {
        return (Booleans.LexicographicalComparator)Enum.valueOf(Booleans.LexicographicalComparator.class, s);
    }

    public static Booleans.LexicographicalComparator[] values() {
        return (Booleans.LexicographicalComparator[])Booleans.LexicographicalComparator.$VALUES.clone();
    }
}

