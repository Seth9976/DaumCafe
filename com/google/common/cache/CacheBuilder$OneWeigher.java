package com.google.common.cache;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CacheBuilder.OneWeigher extends Enum implements t0 {
    private static final CacheBuilder.OneWeigher[] $VALUES;
    public static final enum CacheBuilder.OneWeigher INSTANCE;

    private static CacheBuilder.OneWeigher[] $values() [...] // Inlined contents

    static {
        CacheBuilder.OneWeigher.INSTANCE = new CacheBuilder.OneWeigher("INSTANCE", 0);
        CacheBuilder.OneWeigher.$VALUES = new CacheBuilder.OneWeigher[]{CacheBuilder.OneWeigher.INSTANCE};
    }

    private CacheBuilder.OneWeigher(String s, int v) {
        super(s, v);
    }

    public static CacheBuilder.OneWeigher valueOf(String s) {
        return (CacheBuilder.OneWeigher)Enum.valueOf(CacheBuilder.OneWeigher.class, s);
    }

    public static CacheBuilder.OneWeigher[] values() {
        return (CacheBuilder.OneWeigher[])CacheBuilder.OneWeigher.$VALUES.clone();
    }

    @Override  // com.google.common.cache.t0
    public int weigh(Object object0, Object object1) {
        return 1;
    }
}

