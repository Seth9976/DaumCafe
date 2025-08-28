package coil;

import U7.a;
import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.Drawable;
import coil.decode.ExifOrientationPolicy;
import coil.disk.d;
import coil.request.CachePolicy;
import coil.request.b;
import coil.size.Precision;
import coil.util.o;
import coil.util.q;
import coil.util.u;
import coil.util.w;
import coil.util.x;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.L;
import okhttp3.t0;

public final class ImageLoader.Builder {
    public final Context a;
    public b b;
    public l c;
    public l d;
    public l e;
    public g f;
    public c g;
    public u h;

    public ImageLoader.Builder(Context context0) {
        super();
        this.a = context0.getApplicationContext();
        this.b = o.getDEFAULT_REQUEST_OPTIONS();
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = new u(false, false, false, 0, null, 0x1F, null);
    }

    public ImageLoader.Builder(RealImageLoader realImageLoader0) {
        super();
        this.a = realImageLoader0.getContext().getApplicationContext();
        this.b = realImageLoader0.getDefaults();
        this.c = realImageLoader0.getMemoryCacheLazy();
        this.d = realImageLoader0.getDiskCacheLazy();
        this.e = realImageLoader0.getCallFactoryLazy();
        this.f = realImageLoader0.getEventListenerFactory();
        this.g = realImageLoader0.getComponentRegistry();
        this.h = realImageLoader0.getOptions();
    }

    public final ImageLoader.Builder addLastModifiedToFileCacheKey(boolean z) {
        this.h = u.copy$default(this.h, z, false, false, 0, null, 30, null);
        return this;
    }

    public final ImageLoader.Builder allowHardware(boolean z) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, z, false, null, null, null, null, null, null, 0x7F7F, null);
        return this;
    }

    public final ImageLoader.Builder allowRgb565(boolean z) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, z, null, null, null, null, null, null, 0x7EFF, null);
        return this;
    }

    @f
    public final ImageLoader.Builder availableMemoryPercentage(double f) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageLoader.Builder bitmapConfig(Bitmap.Config bitmap$Config0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, bitmap$Config0, false, false, null, null, null, null, null, null, 0x7FBF, null);
        return this;
    }

    public final ImageLoader.Builder bitmapFactoryExifOrientationPolicy(ExifOrientationPolicy exifOrientationPolicy0) {
        this.h = u.copy$default(this.h, false, false, false, 0, exifOrientationPolicy0, 15, null);
        return this;
    }

    public final ImageLoader.Builder bitmapFactoryMaxParallelism(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException("maxParallelism must be > 0.");
        }
        this.h = u.copy$default(this.h, false, false, false, v, null, 23, null);
        return this;
    }

    public final i build() {
        b b0 = this.b;
        l l0 = this.c == null ? n.lazy(new a() {
            {
                ImageLoader.Builder.this = imageLoader$Builder0;
                super(0);
            }

            public final i2.g invoke() {
                return new i2.c(ImageLoader.Builder.this.a).build();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }) : this.c;
        l l1 = this.d == null ? n.lazy(new a() {
            {
                ImageLoader.Builder.this = imageLoader$Builder0;
                super(0);
            }

            public final d invoke() {
                return x.INSTANCE.get(ImageLoader.Builder.this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }) : this.d;
        l l2 = this.e == null ? n.lazy(coil.ImageLoader.Builder.build.3.INSTANCE) : this.e;
        g g0 = this.f == null ? g.NONE : this.f;
        c c0 = this.g == null ? new c() : this.g;
        return new RealImageLoader(this.a, b0, l0, l1, l2, g0, c0, this.h, null);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/t0;", "invoke", "()Lokhttp3/t0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class coil.ImageLoader.Builder.build.3 extends Lambda implements a {
            public static final coil.ImageLoader.Builder.build.3 INSTANCE;

            static {
                coil.ImageLoader.Builder.build.3.INSTANCE = new coil.ImageLoader.Builder.build.3();
            }

            public coil.ImageLoader.Builder.build.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final t0 invoke() {
                return new t0();
            }
        }

    }

    public final ImageLoader.Builder callFactory(a a0) {
        this.e = n.lazy(a0);
        return this;
    }

    public final ImageLoader.Builder callFactory(okhttp3.q q0) {
        this.e = kotlin.o.lazyOf(q0);
        return this;
    }

    @f
    public final ImageLoader.Builder componentRegistry(U7.l l0) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    @f
    public final ImageLoader.Builder componentRegistry(c c0) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageLoader.Builder components(U7.l l0) {
        coil.b b0 = new coil.b();
        l0.invoke(b0);
        return this.components(b0.build());
    }

    public final ImageLoader.Builder components(c c0) {
        this.g = c0;
        return this;
    }

    public final ImageLoader.Builder crossfade(int v) {
        l2.f f0 = v > 0 ? new l2.a(v, false, 2, null) : l2.f.NONE;
        this.transitionFactory(f0);
        return this;
    }

    // 去混淆评级： 低(20)
    public final ImageLoader.Builder crossfade(boolean z) {
        return z ? this.crossfade(100) : this.crossfade(0);
    }

    public final ImageLoader.Builder decoderDispatcher(L l0) {
        this.b = b.copy$default(this.b, null, null, l0, null, null, null, null, false, false, null, null, null, null, null, null, 0x7FFB, null);
        return this;
    }

    public final ImageLoader.Builder diskCache(a a0) {
        this.d = n.lazy(a0);
        return this;
    }

    public final ImageLoader.Builder diskCache(d d0) {
        this.d = kotlin.o.lazyOf(d0);
        return this;
    }

    public final ImageLoader.Builder diskCachePolicy(CachePolicy cachePolicy0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, null, null, null, null, cachePolicy0, null, 0x5FFF, null);
        return this;
    }

    public final ImageLoader.Builder dispatcher(L l0) {
        this.b = b.copy$default(this.b, null, l0, l0, l0, null, null, null, false, false, null, null, null, null, null, null, 0x7FF1, null);
        return this;
    }

    public final ImageLoader.Builder error(int v) {
        return this.error(coil.util.d.getDrawableCompat(this.a, v));
    }

    public final ImageLoader.Builder error(Drawable drawable0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, null, (drawable0 == null ? null : drawable0.mutate()), null, null, null, null, 0x7BFF, null);
        return this;
    }

    public final ImageLoader.Builder eventListener(h h0) {
        return this.eventListenerFactory(new Bd.g(h0, 15));
    }

    public final ImageLoader.Builder eventListenerFactory(g g0) {
        this.f = g0;
        return this;
    }

    public final ImageLoader.Builder fallback(int v) {
        return this.fallback(coil.util.d.getDrawableCompat(this.a, v));
    }

    public final ImageLoader.Builder fallback(Drawable drawable0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, null, null, (drawable0 == null ? null : drawable0.mutate()), null, null, null, 0x77FF, null);
        return this;
    }

    public final ImageLoader.Builder fetcherDispatcher(L l0) {
        this.b = b.copy$default(this.b, null, l0, null, null, null, null, null, false, false, null, null, null, null, null, null, 0x7FFD, null);
        return this;
    }

    public final ImageLoader.Builder interceptorDispatcher(L l0) {
        this.b = b.copy$default(this.b, l0, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 0x7FFE, null);
        return this;
    }

    @f
    public final ImageLoader.Builder launchInterceptorChainOnMainThread(boolean z) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageLoader.Builder logger(w w0) {
        return this;
    }

    public final ImageLoader.Builder memoryCache(a a0) {
        this.c = n.lazy(a0);
        return this;
    }

    public final ImageLoader.Builder memoryCache(i2.g g0) {
        this.c = kotlin.o.lazyOf(g0);
        return this;
    }

    public final ImageLoader.Builder memoryCachePolicy(CachePolicy cachePolicy0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, null, null, null, cachePolicy0, null, null, 0x6FFF, null);
        return this;
    }

    public final ImageLoader.Builder networkCachePolicy(CachePolicy cachePolicy0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, null, null, null, null, null, cachePolicy0, 0x3FFF, null);
        return this;
    }

    public final ImageLoader.Builder networkObserverEnabled(boolean z) {
        this.h = u.copy$default(this.h, false, z, false, 0, null, 29, null);
        return this;
    }

    public final ImageLoader.Builder okHttpClient(a a0) {
        return this.callFactory(a0);
    }

    public final ImageLoader.Builder okHttpClient(t0 t00) {
        return this.callFactory(t00);
    }

    public final ImageLoader.Builder placeholder(int v) {
        return this.placeholder(coil.util.d.getDrawableCompat(this.a, v));
    }

    public final ImageLoader.Builder placeholder(Drawable drawable0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, null, null, false, false, (drawable0 == null ? null : drawable0.mutate()), null, null, null, null, null, 0x7DFF, null);
        return this;
    }

    public final ImageLoader.Builder precision(Precision precision0) {
        this.b = b.copy$default(this.b, null, null, null, null, null, precision0, null, false, false, null, null, null, null, null, null, 0x7FDF, null);
        return this;
    }

    public final ImageLoader.Builder respectCacheHeaders(boolean z) {
        this.h = u.copy$default(this.h, false, false, z, 0, null, 27, null);
        return this;
    }

    @f
    public final ImageLoader.Builder trackWeakReferences(boolean z) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageLoader.Builder transformationDispatcher(L l0) {
        this.b = b.copy$default(this.b, null, null, null, l0, null, null, null, false, false, null, null, null, null, null, null, 0x7FF7, null);
        return this;
    }

    @f
    public final ImageLoader.Builder transition(l2.g g0) {
        q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageLoader.Builder transitionFactory(l2.f f0) {
        this.b = b.copy$default(this.b, null, null, null, null, f0, null, null, false, false, null, null, null, null, null, null, 0x7FEF, null);
        return this;
    }
}

