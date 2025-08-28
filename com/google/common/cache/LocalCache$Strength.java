package com.google.common.cache;

import com.google.common.base.P;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class LocalCache.Strength extends Enum {
    private static final LocalCache.Strength[] $VALUES;
    public static final enum LocalCache.Strength SOFT;
    public static final enum LocalCache.Strength STRONG;
    public static final enum LocalCache.Strength WEAK;

    private static LocalCache.Strength[] $values() [...] // Inlined contents

    static {
        LocalCache.Strength.STRONG = new LocalCache.Strength("STRONG", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public P defaultEquivalence() {
                return P.equals();
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public X referenceValue(LocalCache.Segment localCache$Segment0, p0 p00, Object object0, int v) {
                return v == 1 ? new U(object0) : new f0(object0, v);
            }
        };
        LocalCache.Strength.SOFT = new LocalCache.Strength("SOFT", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public P defaultEquivalence() {
                return P.identity();
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public X referenceValue(LocalCache.Segment localCache$Segment0, p0 p00, Object object0, int v) {
                return v == 1 ? new com.google.common.cache.P(localCache$Segment0.valueReferenceQueue, object0, p00) : new e0(v, p00, object0, localCache$Segment0.valueReferenceQueue);
            }
        };
        LocalCache.Strength.WEAK = new LocalCache.Strength("WEAK", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public P defaultEquivalence() {
                return P.identity();
            }

            @Override  // com.google.common.cache.LocalCache$Strength
            public X referenceValue(LocalCache.Segment localCache$Segment0, p0 p00, Object object0, int v) {
                return v == 1 ? new c0(localCache$Segment0.valueReferenceQueue, object0, p00) : new g0(v, p00, object0, localCache$Segment0.valueReferenceQueue);
            }
        };
        LocalCache.Strength.$VALUES = new LocalCache.Strength[]{LocalCache.Strength.STRONG, LocalCache.Strength.SOFT, LocalCache.Strength.WEAK};
    }

    private LocalCache.Strength(String s, int v) {
        super(s, v);
    }

    public LocalCache.Strength(String s, int v, z z0) {
        this(s, v);
    }

    public abstract P defaultEquivalence();

    public abstract X referenceValue(LocalCache.Segment arg1, p0 arg2, Object arg3, int arg4);

    public static LocalCache.Strength valueOf(String s) {
        return (LocalCache.Strength)Enum.valueOf(LocalCache.Strength.class, s);
    }

    public static LocalCache.Strength[] values() {
        return (LocalCache.Strength[])LocalCache.Strength.$VALUES.clone();
    }
}

