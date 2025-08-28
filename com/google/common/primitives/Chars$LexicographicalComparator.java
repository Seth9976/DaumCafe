package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Chars.LexicographicalComparator extends Enum implements Comparator {
    private static final Chars.LexicographicalComparator[] $VALUES;
    public static final enum Chars.LexicographicalComparator INSTANCE;

    private static Chars.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        Chars.LexicographicalComparator.INSTANCE = new Chars.LexicographicalComparator("INSTANCE", 0);
        Chars.LexicographicalComparator.$VALUES = new Chars.LexicographicalComparator[]{Chars.LexicographicalComparator.INSTANCE};
    }

    private Chars.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((char[])object0), ((char[])object1));
    }

    public int compare(char[] arr_c, char[] arr_c1) {
        int v = Math.min(arr_c.length, arr_c1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = c.compare(arr_c[v1], arr_c1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_c.length - arr_c1.length;
    }

    @Override
    public String toString() {
        return "Chars.lexicographicalComparator()";
    }

    public static Chars.LexicographicalComparator valueOf(String s) {
        return (Chars.LexicographicalComparator)Enum.valueOf(Chars.LexicographicalComparator.class, s);
    }

    public static Chars.LexicographicalComparator[] values() {
        return (Chars.LexicographicalComparator[])Chars.LexicographicalComparator.$VALUES.clone();
    }
}

