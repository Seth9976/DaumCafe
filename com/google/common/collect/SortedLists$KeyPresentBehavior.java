package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class SortedLists.KeyPresentBehavior extends Enum {
    private static final SortedLists.KeyPresentBehavior[] $VALUES;
    public static final enum SortedLists.KeyPresentBehavior ANY_PRESENT;
    public static final enum SortedLists.KeyPresentBehavior FIRST_AFTER;
    public static final enum SortedLists.KeyPresentBehavior FIRST_PRESENT;
    public static final enum SortedLists.KeyPresentBehavior LAST_BEFORE;
    public static final enum SortedLists.KeyPresentBehavior LAST_PRESENT;

    private static SortedLists.KeyPresentBehavior[] $values() [...] // Inlined contents

    static {
        SortedLists.KeyPresentBehavior.ANY_PRESENT = new SortedLists.KeyPresentBehavior("ANY_PRESENT", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyPresentBehavior
            public int resultIndex(Comparator comparator0, Object object0, List list0, int v) {
                return v;
            }
        };
        SortedLists.KeyPresentBehavior.LAST_PRESENT = new SortedLists.KeyPresentBehavior("LAST_PRESENT", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyPresentBehavior
            public int resultIndex(Comparator comparator0, Object object0, List list0, int v) {
                int v1 = list0.size() - 1;
                while(v < v1) {
                    int v2 = v + v1 + 1 >>> 1;
                    if(comparator0.compare(list0.get(v2), object0) > 0) {
                        v1 = v2 - 1;
                    }
                    else {
                        v = v2;
                    }
                }
                return v;
            }
        };
        SortedLists.KeyPresentBehavior.FIRST_PRESENT = new SortedLists.KeyPresentBehavior("FIRST_PRESENT", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyPresentBehavior
            public int resultIndex(Comparator comparator0, Object object0, List list0, int v) {
                int v1 = 0;
                while(v1 < v) {
                    int v2 = v1 + v >>> 1;
                    if(comparator0.compare(list0.get(v2), object0) < 0) {
                        v1 = v2 + 1;
                    }
                    else {
                        v = v2;
                    }
                }
                return v1;
            }
        };
        SortedLists.KeyPresentBehavior.FIRST_AFTER = new SortedLists.KeyPresentBehavior("FIRST_AFTER", 3) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyPresentBehavior
            public int resultIndex(Comparator comparator0, Object object0, List list0, int v) {
                return SortedLists.KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator0, object0, list0, v) + 1;
            }
        };
        SortedLists.KeyPresentBehavior.LAST_BEFORE = new SortedLists.KeyPresentBehavior("LAST_BEFORE", 4) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.collect.SortedLists$KeyPresentBehavior
            public int resultIndex(Comparator comparator0, Object object0, List list0, int v) {
                return SortedLists.KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator0, object0, list0, v) - 1;
            }
        };
        SortedLists.KeyPresentBehavior.$VALUES = new SortedLists.KeyPresentBehavior[]{SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyPresentBehavior.LAST_PRESENT, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyPresentBehavior.LAST_BEFORE};
    }

    private SortedLists.KeyPresentBehavior(String s, int v) {
        super(s, v);
    }

    public SortedLists.KeyPresentBehavior(String s, int v, p6 p60) {
        this(s, v);
    }

    public abstract int resultIndex(Comparator arg1, Object arg2, List arg3, int arg4);

    public static SortedLists.KeyPresentBehavior valueOf(String s) {
        return (SortedLists.KeyPresentBehavior)Enum.valueOf(SortedLists.KeyPresentBehavior.class, s);
    }

    public static SortedLists.KeyPresentBehavior[] values() {
        return (SortedLists.KeyPresentBehavior[])SortedLists.KeyPresentBehavior.$VALUES.clone();
    }
}

