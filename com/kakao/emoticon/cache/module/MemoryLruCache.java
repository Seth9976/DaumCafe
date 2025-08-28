package com.kakao.emoticon.cache.module;

import G6.c;
import J6.h;
import J6.i;
import androidx.collection.K;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MemoryLruCache extends Enum {
    private static final MemoryLruCache[] $VALUES;
    public static final enum MemoryLruCache INSTANCE;
    private K memoryCache;
    private final i safeKeyGenerator;

    static {
        MemoryLruCache.INSTANCE = new MemoryLruCache("INSTANCE", 0);
        MemoryLruCache.$VALUES = new MemoryLruCache[]{MemoryLruCache.INSTANCE};
    }

    private MemoryLruCache(String s, int v) {
        super(s, v);
        this.memoryCache = new h(((int)(Runtime.getRuntime().maxMemory() / 0x400L)) / 8);  // 初始化器: Landroidx/collection/K;-><init>(I)V
        this.safeKeyGenerator = new i();
    }

    public void addToMemoryCache(c c0, byte[] arr_b) {
        if(this.getFromMemCache(c0) == null && arr_b.length > 0) {
            String s = this.safeKeyGenerator.getSafeKey(c0);
            this.memoryCache.put(s, arr_b);
        }
    }

    public byte[] getFromMemCache(c c0) {
        String s = this.safeKeyGenerator.getSafeKey(c0);
        return (byte[])this.memoryCache.get(s);
    }

    public static MemoryLruCache valueOf(String s) {
        return (MemoryLruCache)Enum.valueOf(MemoryLruCache.class, s);
    }

    public static MemoryLruCache[] values() {
        return (MemoryLruCache[])MemoryLruCache.$VALUES.clone();
    }
}

