package com.google.common.primitives;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Booleans.BooleanComparator extends Enum implements Comparator {
    private static final Booleans.BooleanComparator[] $VALUES;
    public static final enum Booleans.BooleanComparator FALSE_FIRST;
    public static final enum Booleans.BooleanComparator TRUE_FIRST;
    private final String toString;
    private final int trueValue;

    private static Booleans.BooleanComparator[] $values() [...] // Inlined contents

    static {
        Booleans.BooleanComparator.TRUE_FIRST = new Booleans.BooleanComparator("TRUE_FIRST", 0, 1, "Booleans.trueFirst()");
        Booleans.BooleanComparator.FALSE_FIRST = new Booleans.BooleanComparator("FALSE_FIRST", 1, -1, "Booleans.falseFirst()");
        Booleans.BooleanComparator.$VALUES = new Booleans.BooleanComparator[]{Booleans.BooleanComparator.TRUE_FIRST, Booleans.BooleanComparator.FALSE_FIRST};
    }

    private Booleans.BooleanComparator(String s, int v, int v1, String s1) {
        super(s, v);
        this.trueValue = v1;
        this.toString = s1;
    }

    public int compare(Boolean boolean0, Boolean boolean1) {
        int v = 0;
        int v1 = boolean0.booleanValue() ? this.trueValue : 0;
        if(boolean1.booleanValue()) {
            v = this.trueValue;
        }
        return v - v1;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((Boolean)object0), ((Boolean)object1));
    }

    @Override
    public String toString() {
        return this.toString;
    }

    public static Booleans.BooleanComparator valueOf(String s) {
        return (Booleans.BooleanComparator)Enum.valueOf(Booleans.BooleanComparator.class, s);
    }

    public static Booleans.BooleanComparator[] values() {
        return (Booleans.BooleanComparator[])Booleans.BooleanComparator.$VALUES.clone();
    }
}

