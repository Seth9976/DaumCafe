package com.kakao.tv.player.network.request.image;

import android.graphics.Bitmap;
import android.os.Handler;
import com.kakao.tv.player.utils.EncryptUtills;
import com.kakao.tv.player.utils.PlayerLog;
import java.lang.ref.SoftReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\r\u0018\u0000 \u001A2\u00020\u0001:\u0002\u001A\u001BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001D\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0006¢\u0006\u0004\b\u000B\u0010\fR\u0014\u0010\u000E\u001A\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000E\u0010\u000FR&\u0010\u0012\u001A\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001C\u0010\u0018\u001A\b\u0018\u00010\u0017R\u00020\u00008\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/player/network/request/image/ImageMemoryCache;", "", "<init>", "()V", "", "url", "Landroid/graphics/Bitmap;", "getBitmapFromCache", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/L;", "addBitmapToCache", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "com/kakao/tv/player/network/request/image/ImageMemoryCache$hardBitmapCache$1", "hardBitmapCache", "Lcom/kakao/tv/player/network/request/image/ImageMemoryCache$hardBitmapCache$1;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/ref/SoftReference;", "softBitmapCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Lcom/kakao/tv/player/network/request/image/ImageMemoryCache$MemoryClearRunnable;", "memoryClearRunnable", "Lcom/kakao/tv/player/network/request/image/ImageMemoryCache$MemoryClearRunnable;", "Companion", "MemoryClearRunnable", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ImageMemoryCache {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001A\u00020\u000B8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/network/request/image/ImageMemoryCache$Companion;", "", "<init>", "()V", "Lcom/kakao/tv/player/network/request/image/ImageMemoryCache;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/tv/player/network/request/image/ImageMemoryCache;", "getInstance$annotations", "instance", "", "MEMORY_CAPACITY", "I", "", "MEMORY_CLEAR_DELAY_TIME", "J", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ImageMemoryCache getInstance() {
            return (ImageMemoryCache)ImageMemoryCache.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/network/request/image/ImageMemoryCache$MemoryClearRunnable;", "Ljava/lang/Runnable;", "<init>", "(Lcom/kakao/tv/player/network/request/image/ImageMemoryCache;)V", "Lkotlin/L;", "run", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    final class MemoryClearRunnable implements Runnable {
        public MemoryClearRunnable(ImageMemoryCache imageMemoryCache0) {
            ImageMemoryCache.this = imageMemoryCache0;
            super();
        }

        @Override
        public void run() {
            PlayerLog.i("memory cache purged", new Object[0]);
            com.kakao.tv.player.network.request.image.ImageMemoryCache.hardBitmapCache.1 imageMemoryCache$hardBitmapCache$10 = ImageMemoryCache.this.hardBitmapCache;
            __monitor_enter(imageMemoryCache$hardBitmapCache$10);
            try {
                ImageMemoryCache.this.hardBitmapCache.clear();
            }
            catch(Throwable throwable0) {
                __monitor_exit(imageMemoryCache$hardBitmapCache$10);
                throw throwable0;
            }
            __monitor_exit(imageMemoryCache$hardBitmapCache$10);
            ImageMemoryCache.this.softBitmapCache.clear();
        }
    }

    public static final Companion Companion = null;
    private static final int MEMORY_CAPACITY = 15;
    private static final long MEMORY_CLEAR_DELAY_TIME = 20000L;
    private final Handler handler;
    private final com.kakao.tv.player.network.request.image.ImageMemoryCache.hardBitmapCache.1 hardBitmapCache;
    private static final l instance$delegate;
    private MemoryClearRunnable memoryClearRunnable;
    private final ConcurrentHashMap softBitmapCache;

    static {
        ImageMemoryCache.Companion = new Companion(null);
        ImageMemoryCache.instance$delegate = n.lazy(ImageMemoryCache.Companion.instance.2.INSTANCE);
    }

    private ImageMemoryCache() {
        super();
        this.hardBitmapCache = new LinkedHashMap(15, 0.75f, true) {
            {
                ImageMemoryCache.this = imageMemoryCache0;
                super(v, f, z);
            }

            // 去混淆评级： 低(20)
            @Override
            public final boolean containsKey(Object object0) {
                return object0 instanceof String ? this.containsKey(((String)object0)) : false;
            }

            public boolean containsKey(String s) {
                return super.containsKey(s);
            }

            public boolean containsValue(Bitmap bitmap0) {
                return super.containsValue(bitmap0);
            }

            // 去混淆评级： 低(20)
            @Override
            public final boolean containsValue(Object object0) {
                return object0 instanceof Bitmap ? this.containsValue(((Bitmap)object0)) : false;
            }

            @Override
            public final Set entrySet() {
                return this.getEntries();
            }

            public Bitmap get(String s) {
                return (Bitmap)super.get(s);
            }

            @Override
            public final Object get(Object object0) {
                return object0 instanceof String ? this.get(((String)object0)) : null;
            }

            public Set getEntries() {
                return super.entrySet();
            }

            public Set getKeys() {
                return super.keySet();
            }

            public Bitmap getOrDefault(String s, Bitmap bitmap0) {
                return (Bitmap)super.getOrDefault(s, bitmap0);
            }

            @Override
            public final Object getOrDefault(Object object0, Object object1) {
                return object0 instanceof String ? this.getOrDefault(((String)object0), ((Bitmap)object1)) : object1;
            }

            public int getSize() {
                return super.size();
            }

            public Collection getValues() {
                return super.values();
            }

            @Override
            public final Set keySet() {
                return this.getKeys();
            }

            public Bitmap remove(String s) {
                return (Bitmap)super.remove(s);
            }

            @Override
            public final Object remove(Object object0) {
                return object0 instanceof String ? this.remove(((String)object0)) : null;
            }

            // 去混淆评级： 低(20)
            @Override
            public final boolean remove(Object object0, Object object1) {
                return !(object0 instanceof String) || !(object1 instanceof Bitmap) ? false : this.remove(((String)object0), ((Bitmap)object1));
            }

            public boolean remove(String s, Bitmap bitmap0) {
                return super.remove(s, bitmap0);
            }

            @Override
            public boolean removeEldestEntry(Map.Entry map$Entry0) {
                A.checkNotNullParameter(map$Entry0, "eldest");
                if(this.size() > 15) {
                    ImageMemoryCache.access$getSoftBitmapCache$p(ImageMemoryCache.this).put(map$Entry0.getKey(), new SoftReference(map$Entry0.getValue()));
                    return true;
                }
                return false;
            }

            @Override
            public final int size() {
                return this.getSize();
            }

            @Override
            public final Collection values() {
                return this.getValues();
            }
        };
        this.softBitmapCache = new ConcurrentHashMap(15);
        this.handler = new Handler();
    }

    public ImageMemoryCache(s s0) {
        this();
    }

    public final void addBitmapToCache(String s, Bitmap bitmap0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(bitmap0, "bitmap");
        String s1 = EncryptUtills.encrypt(s, "SHA");
        if(s1 != null) {
            com.kakao.tv.player.network.request.image.ImageMemoryCache.hardBitmapCache.1 imageMemoryCache$hardBitmapCache$10 = this.hardBitmapCache;
            __monitor_enter(imageMemoryCache$hardBitmapCache$10);
            try {
                Bitmap bitmap1 = (Bitmap)this.hardBitmapCache.put(s1, bitmap0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(imageMemoryCache$hardBitmapCache$10);
                throw throwable0;
            }
            __monitor_exit(imageMemoryCache$hardBitmapCache$10);
            MemoryClearRunnable imageMemoryCache$MemoryClearRunnable0 = this.memoryClearRunnable;
            if(imageMemoryCache$MemoryClearRunnable0 != null) {
                this.handler.removeCallbacks(imageMemoryCache$MemoryClearRunnable0);
                this.memoryClearRunnable = null;
            }
            MemoryClearRunnable imageMemoryCache$MemoryClearRunnable1 = new MemoryClearRunnable(this);
            this.memoryClearRunnable = imageMemoryCache$MemoryClearRunnable1;
            this.handler.postDelayed(imageMemoryCache$MemoryClearRunnable1, 20000L);
        }
    }

    public final Bitmap getBitmapFromCache(String s) {
        Bitmap bitmap0;
        A.checkNotNullParameter(s, "url");
        String s1 = EncryptUtills.encrypt(s, "SHA");
        if(s1 != null) {
            com.kakao.tv.player.network.request.image.ImageMemoryCache.hardBitmapCache.1 imageMemoryCache$hardBitmapCache$10 = this.hardBitmapCache;
            __monitor_enter(imageMemoryCache$hardBitmapCache$10);
            try {
                bitmap0 = (Bitmap)this.hardBitmapCache.get(s1);
                if(bitmap0 != null) {
                    this.hardBitmapCache.remove(s1);
                    A.checkNotNullExpressionValue(bitmap0, "cache");
                    this.hardBitmapCache.put(s1, bitmap0);
                    goto label_14;
                }
                goto label_16;
            }
            catch(Throwable throwable0) {
                __monitor_exit(imageMemoryCache$hardBitmapCache$10);
                throw throwable0;
            }
        label_14:
            __monitor_exit(imageMemoryCache$hardBitmapCache$10);
            return bitmap0;
        label_16:
            __monitor_exit(imageMemoryCache$hardBitmapCache$10);
            SoftReference softReference0 = (SoftReference)this.softBitmapCache.get(s1);
            if(softReference0 != null) {
                Bitmap bitmap1 = (Bitmap)softReference0.get();
                if(bitmap1 != null) {
                    return bitmap1;
                }
                this.softBitmapCache.remove(s1);
            }
            return null;
        }
        return null;
    }

    public static final ImageMemoryCache getInstance() {
        return ImageMemoryCache.Companion.getInstance();
    }
}

