package com.google.common.cache;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class LocalCache.EntryFactory extends Enum {
    private static final LocalCache.EntryFactory[] $VALUES = null;
    static final int ACCESS_MASK = 1;
    public static final enum LocalCache.EntryFactory STRONG = null;
    public static final enum LocalCache.EntryFactory STRONG_ACCESS = null;
    public static final enum LocalCache.EntryFactory STRONG_ACCESS_WRITE = null;
    public static final enum LocalCache.EntryFactory STRONG_WRITE = null;
    public static final enum LocalCache.EntryFactory WEAK = null;
    public static final enum LocalCache.EntryFactory WEAK_ACCESS = null;
    public static final enum LocalCache.EntryFactory WEAK_ACCESS_WRITE = null;
    static final int WEAK_MASK = 4;
    public static final enum LocalCache.EntryFactory WEAK_WRITE = null;
    static final int WRITE_MASK = 2;
    static final LocalCache.EntryFactory[] factories;

    private static LocalCache.EntryFactory[] $values() [...] // Inlined contents

    static {
        com.google.common.cache.LocalCache.EntryFactory.1 localCache$EntryFactory$10 = new LocalCache.EntryFactory("STRONG", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                return new T(object0, v, p00);
            }
        };
        LocalCache.EntryFactory.STRONG = localCache$EntryFactory$10;
        com.google.common.cache.LocalCache.EntryFactory.2 localCache$EntryFactory$20 = new LocalCache.EntryFactory("STRONG_ACCESS", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyAccessEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new Q(object0, v, p00);  // 初始化器: Lcom/google/common/cache/T;-><init>(Ljava/lang/Object;ILcom/google/common/cache/p0;)V
                p01.f = 0x7FFFFFFFFFFFFFFFL;
                p01.g = LocalCache.NullEntry.INSTANCE;
                p01.h = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.STRONG_ACCESS = localCache$EntryFactory$20;
        com.google.common.cache.LocalCache.EntryFactory.3 localCache$EntryFactory$30 = new LocalCache.EntryFactory("STRONG_WRITE", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyWriteEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new V(object0, v, p00);  // 初始化器: Lcom/google/common/cache/T;-><init>(Ljava/lang/Object;ILcom/google/common/cache/p0;)V
                p01.f = 0x7FFFFFFFFFFFFFFFL;
                p01.g = LocalCache.NullEntry.INSTANCE;
                p01.h = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.STRONG_WRITE = localCache$EntryFactory$30;
        com.google.common.cache.LocalCache.EntryFactory.4 localCache$EntryFactory$40 = new LocalCache.EntryFactory("STRONG_ACCESS_WRITE", 3) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyAccessEntry(p00, p02);
                this.copyWriteEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new S(object0, v, p00);  // 初始化器: Lcom/google/common/cache/T;-><init>(Ljava/lang/Object;ILcom/google/common/cache/p0;)V
                p01.f = 0x7FFFFFFFFFFFFFFFL;
                p01.g = LocalCache.NullEntry.INSTANCE;
                p01.h = LocalCache.NullEntry.INSTANCE;
                p01.i = 0x7FFFFFFFFFFFFFFFL;
                p01.j = LocalCache.NullEntry.INSTANCE;
                p01.k = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.STRONG_ACCESS_WRITE = localCache$EntryFactory$40;
        com.google.common.cache.LocalCache.EntryFactory.5 localCache$EntryFactory$50 = new LocalCache.EntryFactory("WEAK", 4) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                return new b0(v, p00, object0, localCache$Segment0.keyReferenceQueue);
            }
        };
        LocalCache.EntryFactory.WEAK = localCache$EntryFactory$50;
        com.google.common.cache.LocalCache.EntryFactory.6 localCache$EntryFactory$60 = new LocalCache.EntryFactory("WEAK_ACCESS", 5) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyAccessEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new Z(v, p00, object0, localCache$Segment0.keyReferenceQueue);  // 初始化器: Lcom/google/common/cache/b0;-><init>(ILcom/google/common/cache/p0;Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V
                p01.e = 0x7FFFFFFFFFFFFFFFL;
                p01.f = LocalCache.NullEntry.INSTANCE;
                p01.g = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.WEAK_ACCESS = localCache$EntryFactory$60;
        com.google.common.cache.LocalCache.EntryFactory.7 localCache$EntryFactory$70 = new LocalCache.EntryFactory("WEAK_WRITE", 6) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyWriteEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new d0(v, p00, object0, localCache$Segment0.keyReferenceQueue);  // 初始化器: Lcom/google/common/cache/b0;-><init>(ILcom/google/common/cache/p0;Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V
                p01.e = 0x7FFFFFFFFFFFFFFFL;
                p01.f = LocalCache.NullEntry.INSTANCE;
                p01.g = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.WEAK_WRITE = localCache$EntryFactory$70;
        com.google.common.cache.LocalCache.EntryFactory.8 localCache$EntryFactory$80 = new LocalCache.EntryFactory("WEAK_ACCESS_WRITE", 7) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
                p0 p02 = super.copyEntry(localCache$Segment0, p00, p01);
                this.copyAccessEntry(p00, p02);
                this.copyWriteEntry(p00, p02);
                return p02;
            }

            @Override  // com.google.common.cache.LocalCache$EntryFactory
            public p0 newEntry(LocalCache.Segment localCache$Segment0, Object object0, int v, p0 p00) {
                p0 p01 = new a0(v, p00, object0, localCache$Segment0.keyReferenceQueue);  // 初始化器: Lcom/google/common/cache/b0;-><init>(ILcom/google/common/cache/p0;Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V
                p01.e = 0x7FFFFFFFFFFFFFFFL;
                p01.f = LocalCache.NullEntry.INSTANCE;
                p01.g = LocalCache.NullEntry.INSTANCE;
                p01.h = 0x7FFFFFFFFFFFFFFFL;
                p01.i = LocalCache.NullEntry.INSTANCE;
                p01.j = LocalCache.NullEntry.INSTANCE;
                return p01;
            }
        };
        LocalCache.EntryFactory.WEAK_ACCESS_WRITE = localCache$EntryFactory$80;
        LocalCache.EntryFactory.$VALUES = new LocalCache.EntryFactory[]{LocalCache.EntryFactory.STRONG, LocalCache.EntryFactory.STRONG_ACCESS, LocalCache.EntryFactory.STRONG_WRITE, LocalCache.EntryFactory.STRONG_ACCESS_WRITE, LocalCache.EntryFactory.WEAK, LocalCache.EntryFactory.WEAK_ACCESS, LocalCache.EntryFactory.WEAK_WRITE, LocalCache.EntryFactory.WEAK_ACCESS_WRITE};
        LocalCache.EntryFactory.factories = new LocalCache.EntryFactory[]{localCache$EntryFactory$10, localCache$EntryFactory$20, localCache$EntryFactory$30, localCache$EntryFactory$40, localCache$EntryFactory$50, localCache$EntryFactory$60, localCache$EntryFactory$70, localCache$EntryFactory$80};
    }

    private LocalCache.EntryFactory(String s, int v) {
        super(s, v);
    }

    public LocalCache.EntryFactory(String s, int v, z z0) {
        this(s, v);
    }

    public void copyAccessEntry(p0 p00, p0 p01) {
        p01.setAccessTime(p00.getAccessTime());
        p0 p02 = p00.getPreviousInAccessQueue();
        p02.setNextInAccessQueue(p01);
        p01.setPreviousInAccessQueue(p02);
        p0 p03 = p00.getNextInAccessQueue();
        p01.setNextInAccessQueue(p03);
        p03.setPreviousInAccessQueue(p01);
        p00.setNextInAccessQueue(LocalCache.NullEntry.INSTANCE);
        p00.setPreviousInAccessQueue(LocalCache.NullEntry.INSTANCE);
    }

    public p0 copyEntry(LocalCache.Segment localCache$Segment0, p0 p00, p0 p01) {
        return this.newEntry(localCache$Segment0, p00.getKey(), p00.getHash(), p01);
    }

    public void copyWriteEntry(p0 p00, p0 p01) {
        p01.setWriteTime(p00.getWriteTime());
        p0 p02 = p00.getPreviousInWriteQueue();
        p02.setNextInWriteQueue(p01);
        p01.setPreviousInWriteQueue(p02);
        p0 p03 = p00.getNextInWriteQueue();
        p01.setNextInWriteQueue(p03);
        p03.setPreviousInWriteQueue(p01);
        p00.setNextInWriteQueue(LocalCache.NullEntry.INSTANCE);
        p00.setPreviousInWriteQueue(LocalCache.NullEntry.INSTANCE);
    }

    // 去混淆评级： 低(20)
    public static LocalCache.EntryFactory getFactory(LocalCache.Strength localCache$Strength0, boolean z, boolean z1) {
        return LocalCache.EntryFactory.factories[z | (z1 ? 2 : 0)];
    }

    public abstract p0 newEntry(LocalCache.Segment arg1, Object arg2, int arg3, p0 arg4);

    public static LocalCache.EntryFactory valueOf(String s) {
        return (LocalCache.EntryFactory)Enum.valueOf(LocalCache.EntryFactory.class, s);
    }

    public static LocalCache.EntryFactory[] values() {
        return (LocalCache.EntryFactory[])LocalCache.EntryFactory.$VALUES.clone();
    }
}

