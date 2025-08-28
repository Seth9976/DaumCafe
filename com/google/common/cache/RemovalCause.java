package com.google.common.cache;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class RemovalCause extends Enum {
    private static final RemovalCause[] $VALUES;
    public static final enum RemovalCause COLLECTED;
    public static final enum RemovalCause EXPIRED;
    public static final enum RemovalCause EXPLICIT;
    public static final enum RemovalCause REPLACED;
    public static final enum RemovalCause SIZE;

    private static RemovalCause[] $values() [...] // Inlined contents

    static {
        RemovalCause.EXPLICIT = new RemovalCause("EXPLICIT", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.RemovalCause
            public boolean wasEvicted() {
                return false;
            }
        };
        RemovalCause.REPLACED = new RemovalCause("REPLACED", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.RemovalCause
            public boolean wasEvicted() {
                return false;
            }
        };
        RemovalCause.COLLECTED = new RemovalCause("COLLECTED", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.RemovalCause
            public boolean wasEvicted() {
                return true;
            }
        };
        RemovalCause.EXPIRED = new RemovalCause("EXPIRED", 3) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.RemovalCause
            public boolean wasEvicted() {
                return true;
            }
        };
        RemovalCause.SIZE = new RemovalCause("SIZE", 4) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.RemovalCause
            public boolean wasEvicted() {
                return true;
            }
        };
        RemovalCause.$VALUES = new RemovalCause[]{RemovalCause.EXPLICIT, RemovalCause.REPLACED, RemovalCause.COLLECTED, RemovalCause.EXPIRED, RemovalCause.SIZE};
    }

    private RemovalCause(String s, int v) {
        super(s, v);
    }

    public RemovalCause(String s, int v, com.google.common.cache.RemovalCause.1 removalCause$10) {
        this(s, v);
    }

    public static RemovalCause valueOf(String s) {
        return (RemovalCause)Enum.valueOf(RemovalCause.class, s);
    }

    public static RemovalCause[] values() {
        return (RemovalCause[])RemovalCause.$VALUES.clone();
    }

    public abstract boolean wasEvicted();
}

