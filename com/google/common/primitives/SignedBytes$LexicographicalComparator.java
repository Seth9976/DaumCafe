package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SignedBytes.LexicographicalComparator extends Enum implements Comparator {
    private static final SignedBytes.LexicographicalComparator[] $VALUES;
    public static final enum SignedBytes.LexicographicalComparator INSTANCE;

    private static SignedBytes.LexicographicalComparator[] $values() [...] // Inlined contents

    static {
        SignedBytes.LexicographicalComparator.INSTANCE = new SignedBytes.LexicographicalComparator("INSTANCE", 0);
        SignedBytes.LexicographicalComparator.$VALUES = new SignedBytes.LexicographicalComparator[]{SignedBytes.LexicographicalComparator.INSTANCE};
    }

    private SignedBytes.LexicographicalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((byte[])object0), ((byte[])object1));
    }

    public int compare(byte[] arr_b, byte[] arr_b1) {
        int v = Math.min(arr_b.length, arr_b1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = r.compare(arr_b[v1], arr_b1[v1]);
            if(v2 != 0) {
                return v2;
            }
        }
        return arr_b.length - arr_b1.length;
    }

    @Override
    public String toString() {
        return "SignedBytes.lexicographicalComparator()";
    }

    public static SignedBytes.LexicographicalComparator valueOf(String s) {
        return (SignedBytes.LexicographicalComparator)Enum.valueOf(SignedBytes.LexicographicalComparator.class, s);
    }

    public static SignedBytes.LexicographicalComparator[] values() {
        return (SignedBytes.LexicographicalComparator[])SignedBytes.LexicographicalComparator.$VALUES.clone();
    }
}

