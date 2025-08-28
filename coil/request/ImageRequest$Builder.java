package coil.request;

import U7.p;
import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import androidx.lifecycle.F;
import androidx.lifecycle.y;
import coil.decode.i;
import coil.fetch.m;
import coil.memory.MemoryCache.Key;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.ViewSizeResolver;
import coil.size.j;
import coil.size.k;
import coil.util.o;
import j2.c;
import j2.d;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.L;
import l2.a;
import l2.f;
import l2.g;
import okhttp3.X;
import okhttp3.Z;

public final class ImageRequest.Builder {
    public L A;
    public q B;
    public MemoryCache.Key C;
    public Integer D;
    public Drawable E;
    public Integer F;
    public Drawable G;
    public Integer H;
    public Drawable I;
    public y J;
    public k K;
    public Scale L;
    public y M;
    public k N;
    public Scale O;
    public final Context a;
    public b b;
    public Object c;
    public c d;
    public coil.request.k e;
    public MemoryCache.Key f;
    public String g;
    public Bitmap.Config h;
    public ColorSpace i;
    public Precision j;
    public Pair k;
    public i l;
    public List m;
    public f n;
    public X o;
    public Map p;
    public boolean q;
    public Boolean r;
    public Boolean s;
    public boolean t;
    public CachePolicy u;
    public CachePolicy v;
    public CachePolicy w;
    public L x;
    public L y;
    public L z;

    public ImageRequest.Builder(Context context0) {
        super();
        this.a = context0;
        this.b = o.getDEFAULT_REQUEST_OPTIONS();
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = h0.emptyList();
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = true;
        this.r = null;
        this.s = null;
        this.t = true;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.O = null;
    }

    public ImageRequest.Builder(l l0) {
        this(l0, null, 2, null);
    }

    public ImageRequest.Builder(l l0, Context context0) {
        super();
        this.a = context0;
        this.b = l0.getDefaults();
        this.c = l0.getData();
        this.d = l0.getTarget();
        this.e = l0.getListener();
        this.f = l0.getMemoryCacheKey();
        this.g = l0.getDiskCacheKey();
        this.h = l0.getDefined().getBitmapConfig();
        this.i = l0.getColorSpace();
        this.j = l0.getDefined().getPrecision();
        this.k = l0.getFetcherFactory();
        this.l = l0.getDecoderFactory();
        this.m = l0.getTransformations();
        this.n = l0.getDefined().getTransitionFactory();
        this.o = l0.getHeaders().newBuilder();
        this.p = G0.toMutableMap(l0.getTags().asMap());
        this.q = l0.getAllowConversionToBitmap();
        this.r = l0.getDefined().getAllowHardware();
        this.s = l0.getDefined().getAllowRgb565();
        this.t = l0.getPremultipliedAlpha();
        this.u = l0.getDefined().getMemoryCachePolicy();
        this.v = l0.getDefined().getDiskCachePolicy();
        this.w = l0.getDefined().getNetworkCachePolicy();
        this.x = l0.getDefined().getInterceptorDispatcher();
        this.y = l0.getDefined().getFetcherDispatcher();
        this.z = l0.getDefined().getDecoderDispatcher();
        this.A = l0.getDefined().getTransformationDispatcher();
        this.B = l0.getParameters().newBuilder();
        this.C = l0.getPlaceholderMemoryCacheKey();
        this.D = l.access$getPlaceholderResId$p(l0);
        this.E = l.access$getPlaceholderDrawable$p(l0);
        this.F = l.access$getErrorResId$p(l0);
        this.G = l.access$getErrorDrawable$p(l0);
        this.H = l.access$getFallbackResId$p(l0);
        this.I = l.access$getFallbackDrawable$p(l0);
        this.J = l0.getDefined().getLifecycle();
        this.K = l0.getDefined().getSizeResolver();
        this.L = l0.getDefined().getScale();
        if(l0.getContext() == context0) {
            this.M = l0.getLifecycle();
            this.N = l0.getSizeResolver();
            this.O = l0.getScale();
            return;
        }
        this.M = null;
        this.N = null;
        this.O = null;
    }

    public ImageRequest.Builder(l l0, Context context0, int v, s s0) {
        if((v & 2) != 0) {
            context0 = l0.getContext();
        }
        this(l0, context0);
    }

    public final ImageRequest.Builder addHeader(String s, String s1) {
        X x0 = this.o;
        if(x0 == null) {
            x0 = new X();
            this.o = x0;
        }
        x0.add(s, s1);
        return this;
    }

    public final ImageRequest.Builder allowConversionToBitmap(boolean z) {
        this.q = z;
        return this;
    }

    public final ImageRequest.Builder allowHardware(boolean z) {
        this.r = Boolean.valueOf(z);
        return this;
    }

    public final ImageRequest.Builder allowRgb565(boolean z) {
        this.s = Boolean.valueOf(z);
        return this;
    }

    public final ImageRequest.Builder bitmapConfig(Bitmap.Config bitmap$Config0) {
        this.h = bitmap$Config0;
        return this;
    }

    public final l build() {
        d d0;
        View view1;
        f f1;
        k k2;
        y y3;
        y y2;
        boolean z5;
        Object object0 = this.c;
        if(object0 == null) {
            object0 = n.INSTANCE;
        }
        c c0 = this.d;
        coil.request.k k0 = this.e;
        MemoryCache.Key memoryCache$Key0 = this.f;
        String s = this.g;
        Bitmap.Config bitmap$Config0 = this.h == null ? this.b.getBitmapConfig() : this.h;
        ColorSpace colorSpace0 = this.i;
        Precision precision0 = this.j == null ? this.b.getPrecision() : this.j;
        Pair pair0 = this.k;
        i i0 = this.l;
        List list0 = this.m;
        f f0 = this.n == null ? this.b.getTransitionFactory() : this.n;
        Z z0 = coil.util.q.orEmpty((this.o == null ? null : this.o.build()));
        coil.request.y y0 = coil.util.q.orEmpty((this.p == null ? null : coil.request.y.Companion.from(this.p)));
        boolean z1 = this.q;
        boolean z2 = this.r == null ? this.b.getAllowHardware() : this.r.booleanValue();
        boolean z3 = this.s == null ? this.b.getAllowRgb565() : this.s.booleanValue();
        boolean z4 = this.t;
        CachePolicy cachePolicy0 = this.u == null ? this.b.getMemoryCachePolicy() : this.u;
        CachePolicy cachePolicy1 = this.v == null ? this.b.getDiskCachePolicy() : this.v;
        CachePolicy cachePolicy2 = this.w == null ? this.b.getNetworkCachePolicy() : this.w;
        L l0 = this.x == null ? this.b.getInterceptorDispatcher() : this.x;
        L l1 = this.y == null ? this.b.getFetcherDispatcher() : this.y;
        L l2 = this.z == null ? this.b.getDecoderDispatcher() : this.z;
        L l3 = this.A == null ? this.b.getTransformationDispatcher() : this.A;
        y y1 = this.J;
        Context context0 = this.a;
        if(y1 == null) {
            y1 = this.M;
            if(y1 == null) {
                z5 = z1;
                y2 = coil.util.d.getLifecycle((this.d instanceof d ? ((j2.b)(((d)this.d))).getView().getContext() : context0));
                if(y2 == null) {
                    y2 = h.INSTANCE;
                }
            }
            else {
                z5 = z1;
                y2 = y1;
            }
        }
        else {
            z5 = z1;
            y2 = y1;
        }
        k k1 = this.K;
        if(k1 == null) {
            k1 = this.N;
            if(k1 == null) {
                c c1 = this.d;
                y3 = y2;
                if(c1 instanceof d) {
                    View view0 = ((j2.b)(((d)c1))).getView();
                    if(view0 instanceof ImageView) {
                        ImageView.ScaleType imageView$ScaleType0 = ((ImageView)view0).getScaleType();
                        if(imageView$ScaleType0 != ImageView.ScaleType.CENTER && imageView$ScaleType0 != ImageView.ScaleType.MATRIX) {
                            f1 = f0;
                            k2 = coil.size.n.create$default(view0, false, 2, null);
                        }
                        else {
                            k2 = coil.size.l.create(j.ORIGINAL);
                            f1 = f0;
                        }
                    }
                    else {
                        f1 = f0;
                        k2 = coil.size.n.create$default(view0, false, 2, null);
                    }
                }
                else {
                    f1 = f0;
                    k2 = new coil.size.f(context0);
                }
            }
            else {
                y3 = y2;
                f1 = f0;
                k2 = k1;
            }
        }
        else {
            y3 = y2;
            f1 = f0;
            k2 = k1;
        }
        Scale scale0 = this.L;
        if(scale0 == null) {
            scale0 = this.O;
            if(scale0 == null) {
                ViewSizeResolver viewSizeResolver0 = this.K instanceof ViewSizeResolver ? ((ViewSizeResolver)this.K) : null;
                if(viewSizeResolver0 == null) {
                    d0 = this.d instanceof d ? ((d)this.d) : null;
                    view1 = d0 == null ? null : ((j2.b)d0).getView();
                }
                else {
                    view1 = ((coil.size.h)viewSizeResolver0).getView();
                    if(view1 == null) {
                        d0 = this.d instanceof d ? ((d)this.d) : null;
                        view1 = d0 == null ? null : ((j2.b)d0).getView();
                    }
                }
                scale0 = view1 instanceof ImageView ? coil.util.q.getScale(((ImageView)view1)) : Scale.FIT;
            }
        }
        t t0 = coil.util.q.orEmpty((this.B == null ? null : this.B.build()));
        MemoryCache.Key memoryCache$Key1 = this.C;
        Integer integer0 = this.D;
        Drawable drawable0 = this.E;
        Integer integer1 = this.F;
        Drawable drawable1 = this.G;
        Integer integer2 = this.H;
        Drawable drawable2 = this.I;
        coil.request.c c2 = new coil.request.c(this.J, this.K, this.L, this.x, this.y, this.z, this.A, this.n, this.j, this.h, this.r, this.s, this.u, this.v, this.w);
        return new l(this.a, object0, c0, k0, memoryCache$Key0, s, bitmap$Config0, colorSpace0, precision0, pair0, i0, list0, f1, z0, y0, z5, z2, z3, z4, cachePolicy0, cachePolicy1, cachePolicy2, l0, l1, l2, l3, y3, k2, scale0, t0, memoryCache$Key1, integer0, drawable0, integer1, drawable1, integer2, drawable2, c2, this.b, null);
    }

    public final ImageRequest.Builder colorSpace(ColorSpace colorSpace0) {
        this.i = colorSpace0;
        return this;
    }

    public final ImageRequest.Builder crossfade(int v) {
        f f0 = v > 0 ? new a(v, false, 2, null) : f.NONE;
        this.transitionFactory(f0);
        return this;
    }

    // 去混淆评级： 低(20)
    public final ImageRequest.Builder crossfade(boolean z) {
        return z ? this.crossfade(100) : this.crossfade(0);
    }

    public final ImageRequest.Builder data(Object object0) {
        this.c = object0;
        return this;
    }

    @kotlin.f
    public final ImageRequest.Builder decoder(coil.decode.j j0) {
        coil.util.q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageRequest.Builder decoderDispatcher(L l0) {
        this.z = l0;
        return this;
    }

    public final ImageRequest.Builder decoderFactory(i i0) {
        this.l = i0;
        return this;
    }

    public final ImageRequest.Builder defaults(b b0) {
        this.b = b0;
        this.O = null;
        return this;
    }

    public final ImageRequest.Builder diskCacheKey(String s) {
        this.g = s;
        return this;
    }

    public final ImageRequest.Builder diskCachePolicy(CachePolicy cachePolicy0) {
        this.v = cachePolicy0;
        return this;
    }

    public final ImageRequest.Builder dispatcher(L l0) {
        this.y = l0;
        this.z = l0;
        this.A = l0;
        return this;
    }

    public final ImageRequest.Builder error(int v) {
        this.F = v;
        this.G = null;
        return this;
    }

    public final ImageRequest.Builder error(Drawable drawable0) {
        this.G = drawable0;
        this.F = 0;
        return this;
    }

    public final ImageRequest.Builder fallback(int v) {
        this.H = v;
        this.I = null;
        return this;
    }

    public final ImageRequest.Builder fallback(Drawable drawable0) {
        this.I = drawable0;
        this.H = 0;
        return this;
    }

    @kotlin.f
    public final ImageRequest.Builder fetcher(coil.fetch.n n0) {
        coil.util.q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageRequest.Builder fetcherDispatcher(L l0) {
        this.y = l0;
        return this;
    }

    public final ImageRequest.Builder fetcherFactory(m m0) {
        A.reifiedOperationMarker(4, "T");
        return this.fetcherFactory(m0, Object.class);
    }

    public final ImageRequest.Builder fetcherFactory(m m0, Class class0) {
        this.k = kotlin.t.to(m0, class0);
        return this;
    }

    public final ImageRequest.Builder headers(Z z0) {
        this.o = z0.newBuilder();
        return this;
    }

    public final ImageRequest.Builder interceptorDispatcher(L l0) {
        this.x = l0;
        return this;
    }

    public final ImageRequest.Builder lifecycle(F f0) {
        return f0 == null ? this.lifecycle(null) : this.lifecycle(f0.getLifecycle());
    }

    public final ImageRequest.Builder lifecycle(y y0) {
        this.J = y0;
        return this;
    }

    public final ImageRequest.Builder listener(U7.l l0, U7.l l1, p p0, p p1) {
        return this.listener(new coil.request.i(l0, l1, p0, p1));
    }

    public final ImageRequest.Builder listener(coil.request.k k0) {
        this.e = k0;
        return this;
    }

    public static ImageRequest.Builder listener$default(ImageRequest.Builder imageRequest$Builder0, U7.l l0, U7.l l1, p p0, p p1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = coil.request.ImageRequest.Builder.listener.1.INSTANCE;
        }
        if((v & 2) != 0) {
            l1 = coil.request.ImageRequest.Builder.listener.2.INSTANCE;
        }
        if((v & 4) != 0) {
            p0 = coil.request.ImageRequest.Builder.listener.3.INSTANCE;
        }
        if((v & 8) != 0) {
            p1 = coil.request.ImageRequest.Builder.listener.4.INSTANCE;
        }
        return imageRequest$Builder0.listener(new coil.request.i(l0, l1, p0, p1));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil/request/l;", "it", "Lkotlin/L;", "invoke", "(Lcoil/request/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.listener.1 extends Lambda implements U7.l {
            public static final coil.request.ImageRequest.Builder.listener.1 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.listener.1.INSTANCE = new coil.request.ImageRequest.Builder.listener.1();
            }

            public coil.request.ImageRequest.Builder.listener.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((l)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(l l0) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil/request/l;", "it", "Lkotlin/L;", "invoke", "(Lcoil/request/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.listener.2 extends Lambda implements U7.l {
            public static final coil.request.ImageRequest.Builder.listener.2 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.listener.2.INSTANCE = new coil.request.ImageRequest.Builder.listener.2();
            }

            public coil.request.ImageRequest.Builder.listener.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((l)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(l l0) {
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcoil/request/l;", "<anonymous parameter 0>", "Lcoil/request/e;", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Lcoil/request/l;Lcoil/request/e;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.listener.3 extends Lambda implements p {
            public static final coil.request.ImageRequest.Builder.listener.3 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.listener.3.INSTANCE = new coil.request.ImageRequest.Builder.listener.3();
            }

            public coil.request.ImageRequest.Builder.listener.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((l)object0), ((e)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(l l0, e e0) {
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcoil/request/l;", "<anonymous parameter 0>", "Lcoil/request/w;", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Lcoil/request/l;Lcoil/request/w;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.listener.4 extends Lambda implements p {
            public static final coil.request.ImageRequest.Builder.listener.4 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.listener.4.INSTANCE = new coil.request.ImageRequest.Builder.listener.4();
            }

            public coil.request.ImageRequest.Builder.listener.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((l)object0), ((w)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(l l0, w w0) {
            }
        }

    }

    public final ImageRequest.Builder memoryCacheKey(MemoryCache.Key memoryCache$Key0) {
        this.f = memoryCache$Key0;
        return this;
    }

    public final ImageRequest.Builder memoryCacheKey(String s) {
        return this.memoryCacheKey((s == null ? null : new MemoryCache.Key(s, null, 2, null)));
    }

    public final ImageRequest.Builder memoryCachePolicy(CachePolicy cachePolicy0) {
        this.u = cachePolicy0;
        return this;
    }

    public final ImageRequest.Builder networkCachePolicy(CachePolicy cachePolicy0) {
        this.w = cachePolicy0;
        return this;
    }

    public final ImageRequest.Builder parameters(t t0) {
        this.B = t0.newBuilder();
        return this;
    }

    public final ImageRequest.Builder placeholder(int v) {
        this.D = v;
        this.E = null;
        return this;
    }

    public final ImageRequest.Builder placeholder(Drawable drawable0) {
        this.E = drawable0;
        this.D = 0;
        return this;
    }

    public final ImageRequest.Builder placeholderMemoryCacheKey(MemoryCache.Key memoryCache$Key0) {
        this.C = memoryCache$Key0;
        return this;
    }

    public final ImageRequest.Builder placeholderMemoryCacheKey(String s) {
        return this.placeholderMemoryCacheKey((s == null ? null : new MemoryCache.Key(s, null, 2, null)));
    }

    public final ImageRequest.Builder precision(Precision precision0) {
        this.j = precision0;
        return this;
    }

    public final ImageRequest.Builder premultipliedAlpha(boolean z) {
        this.t = z;
        return this;
    }

    public final ImageRequest.Builder removeHeader(String s) {
        X x0 = this.o;
        if(x0 != null) {
            x0.removeAll(s);
        }
        return this;
    }

    public final ImageRequest.Builder removeParameter(String s) {
        q q0 = this.B;
        if(q0 != null) {
            q0.remove(s);
        }
        return this;
    }

    public final ImageRequest.Builder scale(Scale scale0) {
        this.L = scale0;
        return this;
    }

    public final ImageRequest.Builder setHeader(String s, String s1) {
        X x0 = this.o;
        if(x0 == null) {
            x0 = new X();
            this.o = x0;
        }
        x0.set(s, s1);
        return this;
    }

    public final ImageRequest.Builder setParameter(String s, Object object0) {
        return ImageRequest.Builder.setParameter$default(this, s, object0, null, 4, null);
    }

    public final ImageRequest.Builder setParameter(String s, Object object0, String s1) {
        q q0 = this.B;
        if(q0 == null) {
            q0 = new q();
            this.B = q0;
        }
        q0.set(s, object0, s1);
        return this;
    }

    public static ImageRequest.Builder setParameter$default(ImageRequest.Builder imageRequest$Builder0, String s, Object object0, String s1, int v, Object object1) {
        if((v & 4) != 0) {
            if(object0 != null) {
                return imageRequest$Builder0.setParameter(s, object0, object0.toString());
            }
            s1 = null;
        }
        return imageRequest$Builder0.setParameter(s, object0, s1);
    }

    public final ImageRequest.Builder size(int v) {
        return this.size(v, v);
    }

    public final ImageRequest.Builder size(int v, int v1) {
        return this.size(coil.size.b.Size(v, v1));
    }

    public final ImageRequest.Builder size(coil.size.e e0, coil.size.e e1) {
        return this.size(new j(e0, e1));
    }

    public final ImageRequest.Builder size(j j0) {
        return this.size(coil.size.l.create(j0));
    }

    public final ImageRequest.Builder size(k k0) {
        this.K = k0;
        this.M = null;
        this.N = null;
        this.O = null;
        return this;
    }

    public final ImageRequest.Builder tag(Class class0, Object object0) {
        if(object0 == null) {
            Map map0 = this.p;
            if(map0 != null) {
                map0.remove(class0);
                return this;
            }
        }
        else {
            Map map1 = this.p;
            if(map1 == null) {
                map1 = new LinkedHashMap();
                this.p = map1;
            }
            Object object1 = class0.cast(object0);
            A.checkNotNull(object1);
            map1.put(class0, object1);
        }
        return this;
    }

    public final ImageRequest.Builder tag(Object object0) {
        A.reifiedOperationMarker(4, "T");
        return this.tag(Object.class, object0);
    }

    public final ImageRequest.Builder tags(coil.request.y y0) {
        this.p = G0.toMutableMap(y0.asMap());
        return this;
    }

    public final ImageRequest.Builder target(U7.l l0, U7.l l1, U7.l l2) {
        return this.target(new coil.request.j(l0, l1, l2));
    }

    public final ImageRequest.Builder target(ImageView imageView0) {
        return this.target(new j2.b(imageView0));
    }

    public final ImageRequest.Builder target(c c0) {
        this.d = c0;
        this.M = null;
        this.N = null;
        this.O = null;
        return this;
    }

    public static ImageRequest.Builder target$default(ImageRequest.Builder imageRequest$Builder0, U7.l l0, U7.l l1, U7.l l2, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = coil.request.ImageRequest.Builder.target.1.INSTANCE;
        }
        if((v & 2) != 0) {
            l1 = coil.request.ImageRequest.Builder.target.2.INSTANCE;
        }
        if((v & 4) != 0) {
            l2 = coil.request.ImageRequest.Builder.target.3.INSTANCE;
        }
        return imageRequest$Builder0.target(new coil.request.j(l0, l1, l2));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Lkotlin/L;", "invoke", "(Landroid/graphics/drawable/Drawable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.target.1 extends Lambda implements U7.l {
            public static final coil.request.ImageRequest.Builder.target.1 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.target.1.INSTANCE = new coil.request.ImageRequest.Builder.target.1();
            }

            public coil.request.ImageRequest.Builder.target.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Drawable)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Drawable drawable0) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Lkotlin/L;", "invoke", "(Landroid/graphics/drawable/Drawable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.target.2 extends Lambda implements U7.l {
            public static final coil.request.ImageRequest.Builder.target.2 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.target.2.INSTANCE = new coil.request.ImageRequest.Builder.target.2();
            }

            public coil.request.ImageRequest.Builder.target.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Drawable)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Drawable drawable0) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Lkotlin/L;", "invoke", "(Landroid/graphics/drawable/Drawable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class coil.request.ImageRequest.Builder.target.3 extends Lambda implements U7.l {
            public static final coil.request.ImageRequest.Builder.target.3 INSTANCE;

            static {
                coil.request.ImageRequest.Builder.target.3.INSTANCE = new coil.request.ImageRequest.Builder.target.3();
            }

            public coil.request.ImageRequest.Builder.target.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Drawable)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Drawable drawable0) {
            }
        }

    }

    public final ImageRequest.Builder transformationDispatcher(L l0) {
        this.A = l0;
        return this;
    }

    public final ImageRequest.Builder transformations(List list0) {
        this.m = coil.util.c.toImmutableList(list0);
        return this;
    }

    public final ImageRequest.Builder transformations(k2.b[] arr_b) {
        return this.transformations(b0.toList(arr_b));
    }

    @kotlin.f
    public final ImageRequest.Builder transition(g g0) {
        coil.util.q.unsupported();
        throw new KotlinNothingValueException();
    }

    public final ImageRequest.Builder transitionFactory(f f0) {
        this.n = f0;
        return this;
    }
}

