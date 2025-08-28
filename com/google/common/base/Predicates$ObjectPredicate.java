package com.google.common.base;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Predicates.ObjectPredicate extends Enum implements k0 {
    private static final Predicates.ObjectPredicate[] $VALUES;
    public static final enum Predicates.ObjectPredicate ALWAYS_FALSE;
    public static final enum Predicates.ObjectPredicate ALWAYS_TRUE;
    public static final enum Predicates.ObjectPredicate IS_NULL;
    public static final enum Predicates.ObjectPredicate NOT_NULL;

    private static Predicates.ObjectPredicate[] $values() [...] // Inlined contents

    static {
        Predicates.ObjectPredicate.ALWAYS_TRUE = new Predicates.ObjectPredicate("ALWAYS_TRUE", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.base.Predicates$ObjectPredicate
            public boolean apply(Object object0) {
                return true;
            }

            @Override
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        };
        Predicates.ObjectPredicate.ALWAYS_FALSE = new Predicates.ObjectPredicate("ALWAYS_FALSE", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.base.Predicates$ObjectPredicate
            public boolean apply(Object object0) {
                return false;
            }

            @Override
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        };
        Predicates.ObjectPredicate.IS_NULL = new Predicates.ObjectPredicate("IS_NULL", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.base.Predicates$ObjectPredicate
            public boolean apply(Object object0) {
                return object0 == null;
            }

            @Override
            public String toString() {
                return "Predicates.isNull()";
            }
        };
        Predicates.ObjectPredicate.NOT_NULL = new Predicates.ObjectPredicate("NOT_NULL", 3) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.base.Predicates$ObjectPredicate
            public boolean apply(Object object0) {
                return object0 != null;
            }

            @Override
            public String toString() {
                return "Predicates.notNull()";
            }
        };
        Predicates.ObjectPredicate.$VALUES = new Predicates.ObjectPredicate[]{Predicates.ObjectPredicate.ALWAYS_TRUE, Predicates.ObjectPredicate.ALWAYS_FALSE, Predicates.ObjectPredicate.IS_NULL, Predicates.ObjectPredicate.NOT_NULL};
    }

    private Predicates.ObjectPredicate(String s, int v) {
        super(s, v);
    }

    public Predicates.ObjectPredicate(String s, int v, l0 l00) {
        this(s, v);
    }

    @Override  // com.google.common.base.k0
    public abstract boolean apply(Object arg1);

    public static Predicates.ObjectPredicate valueOf(String s) {
        return (Predicates.ObjectPredicate)Enum.valueOf(Predicates.ObjectPredicate.class, s);
    }

    public static Predicates.ObjectPredicate[] values() {
        return (Predicates.ObjectPredicate[])Predicates.ObjectPredicate.$VALUES.clone();
    }

    public k0 withNarrowedType() [...] // Inlined contents
}

