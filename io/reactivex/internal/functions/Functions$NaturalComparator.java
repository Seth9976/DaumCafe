package io.reactivex.internal.functions;

import java.util.Comparator;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Functions.NaturalComparator extends Enum implements Comparator {
    private static final Functions.NaturalComparator[] $VALUES;
    public static final enum Functions.NaturalComparator INSTANCE;

    static {
        Functions.NaturalComparator.INSTANCE = new Functions.NaturalComparator("INSTANCE", 0);
        Functions.NaturalComparator.$VALUES = new Functions.NaturalComparator[]{Functions.NaturalComparator.INSTANCE};
    }

    private Functions.NaturalComparator(String s, int v) {
        super(s, v);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return ((Comparable)object0).compareTo(object1);
    }

    public static Functions.NaturalComparator valueOf(String s) {
        return (Functions.NaturalComparator)Enum.valueOf(Functions.NaturalComparator.class, s);
    }

    public static Functions.NaturalComparator[] values() {
        return (Functions.NaturalComparator[])Functions.NaturalComparator.$VALUES.clone();
    }
}

