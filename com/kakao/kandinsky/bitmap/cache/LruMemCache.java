package com.kakao.kandinsky.bitmap.cache;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.kakao.kandinsky.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000E2\u00020\u0001:\u0001\u000EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000B\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\fJ\r\u0010\r\u001A\u00020\b¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/bitmap/cache/LruMemCache;", "", "<init>", "()V", "", "key", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/L;", "addBitmap", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "clearCache", "Companion", "bitmap_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LruMemCache {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001A\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/bitmap/cache/LruMemCache$Companion;", "", "()V", "memoryCache", "Landroid/util/LruCache;", "", "Landroid/graphics/Bitmap;", "bitmap_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion;
    private static final LruCache memoryCache;

    static {
        LruMemCache.Companion = new Companion(null);
        LruMemCache.memoryCache = new LruMemCache.Companion.1(((int)(Runtime.getRuntime().maxMemory() / 0x400L)) / 8);
    }

    public LruMemCache() {
        super();
    }

    public final void addBitmap(String s, Bitmap bitmap0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(bitmap0, "bitmap");
        LruMemCache.memoryCache.put(s, bitmap0);
    }

    public final void clearCache() {
        LruMemCache.memoryCache.evictAll();
    }

    public final Bitmap getBitmap(String s) {
        A.checkNotNullParameter(s, "key");
        Bitmap bitmap0 = (Bitmap)LruMemCache.memoryCache.get(s);
        Logger.INSTANCE.log(s + " is " + (bitmap0 == null ? "NOT exist" : "exist"));
        return bitmap0;
    }
}

