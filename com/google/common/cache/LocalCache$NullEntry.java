package com.google.common.cache;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class LocalCache.NullEntry extends Enum implements p0 {
    private static final LocalCache.NullEntry[] $VALUES;
    public static final enum LocalCache.NullEntry INSTANCE;

    private static LocalCache.NullEntry[] $values() [...] // Inlined contents

    static {
        LocalCache.NullEntry.INSTANCE = new LocalCache.NullEntry("INSTANCE", 0);
        LocalCache.NullEntry.$VALUES = new LocalCache.NullEntry[]{LocalCache.NullEntry.INSTANCE};
    }

    private LocalCache.NullEntry(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.cache.p0
    public long getAccessTime() {
        return 0L;
    }

    @Override  // com.google.common.cache.p0
    public int getHash() {
        return 0;
    }

    @Override  // com.google.common.cache.p0
    public Object getKey() {
        return null;
    }

    @Override  // com.google.common.cache.p0
    public p0 getNext() {
        return null;
    }

    @Override  // com.google.common.cache.p0
    public p0 getNextInAccessQueue() {
        return this;
    }

    @Override  // com.google.common.cache.p0
    public p0 getNextInWriteQueue() {
        return this;
    }

    @Override  // com.google.common.cache.p0
    public p0 getPreviousInAccessQueue() {
        return this;
    }

    @Override  // com.google.common.cache.p0
    public p0 getPreviousInWriteQueue() {
        return this;
    }

    @Override  // com.google.common.cache.p0
    public X getValueReference() {
        return null;
    }

    @Override  // com.google.common.cache.p0
    public long getWriteTime() {
        return 0L;
    }

    @Override  // com.google.common.cache.p0
    public void setAccessTime(long v) {
    }

    @Override  // com.google.common.cache.p0
    public void setNextInAccessQueue(p0 p00) {
    }

    @Override  // com.google.common.cache.p0
    public void setNextInWriteQueue(p0 p00) {
    }

    @Override  // com.google.common.cache.p0
    public void setPreviousInAccessQueue(p0 p00) {
    }

    @Override  // com.google.common.cache.p0
    public void setPreviousInWriteQueue(p0 p00) {
    }

    @Override  // com.google.common.cache.p0
    public void setValueReference(X x0) {
    }

    @Override  // com.google.common.cache.p0
    public void setWriteTime(long v) {
    }

    public static LocalCache.NullEntry valueOf(String s) {
        return (LocalCache.NullEntry)Enum.valueOf(LocalCache.NullEntry.class, s);
    }

    public static LocalCache.NullEntry[] values() {
        return (LocalCache.NullEntry[])LocalCache.NullEntry.$VALUES.clone();
    }
}

