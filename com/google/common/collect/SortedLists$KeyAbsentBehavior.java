package com.google.common.collect;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class SortedLists.KeyAbsentBehavior extends Enum {
    private static final SortedLists.KeyAbsentBehavior[] $VALUES;
    public static final enum SortedLists.KeyAbsentBehavior INVERTED_INSERTION_INDEX;
    public static final enum SortedLists.KeyAbsentBehavior NEXT_HIGHER;
    public static final enum SortedLists.KeyAbsentBehavior NEXT_LOWER;

    private static SortedLists.KeyAbsentBehavior[] $values() [...] // Inlined contents

    static {
        SortedLists.KeyAbsentBehavior.NEXT_LOWER = new SortedLists.KeyAbsentBehavior("NEXT_LOWER", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyAbsentBehavior
            public int resultIndex(int v) {
                return v - 1;
            }
        };
        SortedLists.KeyAbsentBehavior.NEXT_HIGHER = new SortedLists.KeyAbsentBehavior("NEXT_HIGHER", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyAbsentBehavior
            public int resultIndex(int v) {
                return v;
            }
        };
        SortedLists.KeyAbsentBehavior.INVERTED_INSERTION_INDEX = new SortedLists.KeyAbsentBehavior("INVERTED_INSERTION_INDEX", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyAbsentBehavior
            public int resultIndex(int v) {
                return ~v;
            }
        };
        SortedLists.KeyAbsentBehavior.$VALUES = new SortedLists.KeyAbsentBehavior[]{SortedLists.KeyAbsentBehavior.NEXT_LOWER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER, SortedLists.KeyAbsentBehavior.INVERTED_INSERTION_INDEX};
    }

    private SortedLists.KeyAbsentBehavior(String s, int v) {
        super(s, v);
    }

    public SortedLists.KeyAbsentBehavior(String s, int v, p6 p60) {
        this(s, v);
    }

    public abstract int resultIndex(int arg1);

    public static SortedLists.KeyAbsentBehavior valueOf(String s) {
        return (SortedLists.KeyAbsentBehavior)Enum.valueOf(SortedLists.KeyAbsentBehavior.class, s);
    }

    public static SortedLists.KeyAbsentBehavior[] values() {
        return (SortedLists.KeyAbsentBehavior[])SortedLists.KeyAbsentBehavior.$VALUES.clone();
    }
}

