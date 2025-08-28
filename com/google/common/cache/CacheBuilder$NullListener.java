package com.google.common.cache;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CacheBuilder.NullListener extends Enum implements q0 {
    private static final CacheBuilder.NullListener[] $VALUES;
    public static final enum CacheBuilder.NullListener INSTANCE;

    private static CacheBuilder.NullListener[] $values() [...] // Inlined contents

    static {
        CacheBuilder.NullListener.INSTANCE = new CacheBuilder.NullListener("INSTANCE", 0);
        CacheBuilder.NullListener.$VALUES = new CacheBuilder.NullListener[]{CacheBuilder.NullListener.INSTANCE};
    }

    private CacheBuilder.NullListener(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.cache.q0
    public void onRemoval(RemovalNotification removalNotification0) {
    }

    public static CacheBuilder.NullListener valueOf(String s) {
        return (CacheBuilder.NullListener)Enum.valueOf(CacheBuilder.NullListener.class, s);
    }

    public static CacheBuilder.NullListener[] values() {
        return (CacheBuilder.NullListener[])CacheBuilder.NullListener.$VALUES.clone();
    }
}

