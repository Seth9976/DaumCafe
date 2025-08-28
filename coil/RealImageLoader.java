package coil;

import U7.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.decode.d;
import coil.fetch.o;
import coil.fetch.r;
import coil.fetch.t;
import coil.intercept.EngineInterceptor;
import coil.memory.MemoryCache.Key;
import coil.request.NullRequestDataException;
import coil.request.b;
import coil.request.m;
import coil.request.n;
import coil.request.v;
import coil.size.j;
import coil.util.-Lifecycles;
import coil.util.q;
import coil.util.u;
import coil.util.w;
import coil.util.z;
import h2.a;
import h2.e;
import h2.f;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.l;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import okhttp3.d0;

public final class RealImageLoader implements i {
    public static final k Companion;
    public final Context a;
    public final b b;
    public final l c;
    public final l d;
    public final l e;
    public final g f;
    public final c g;
    public final u h;
    public final V i;
    public final z j;
    public final v k;
    public final c l;
    public final List m;
    public final AtomicBoolean n;

    static {
        RealImageLoader.Companion = new k(null);
    }

    public RealImageLoader(Context context0, b b0, l l0, l l1, l l2, g g0, c c0, u u0, w w0) {
        super();
        this.a = context0;
        this.b = b0;
        this.c = l0;
        this.d = l1;
        this.e = l2;
        this.f = g0;
        this.g = c0;
        this.h = u0;
        this.i = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getMain().getImmediate()).plus(new coil.l(N.Key, this)));
        z z0 = new z(this, context0, u0.getNetworkObserverEnabled());
        this.j = z0;
        v v0 = new v(this, z0, null);
        this.k = v0;
        this.l = c0.newBuilder().add(new h2.c(), d0.class).add(new h2.g(), String.class).add(new h2.b(), Uri.class).add(new f(), Uri.class).add(new e(), Integer.class).add(new a(), byte[].class).add(new g2.c(), Uri.class).add(new g2.a(u0.getAddLastModifiedToFileCacheKey()), File.class).add(new r(l2, l1, u0.getRespectCacheHeaders()), Uri.class).add(new o(), File.class).add(new coil.fetch.a(), Uri.class).add(new coil.fetch.g(), Uri.class).add(new t(), Uri.class).add(new coil.fetch.i(), Drawable.class).add(new coil.fetch.c(), Bitmap.class).add(new coil.fetch.e(), ByteBuffer.class).add(new d(u0.getBitmapFactoryMaxParallelism(), u0.getBitmapFactoryExifOrientationPolicy())).build();
        this.m = s0.plus(this.getComponents().getInterceptors(), new EngineInterceptor(this, v0, null));
        this.n = new AtomicBoolean(false);
        z0.register();
    }

    public static void a(coil.request.e e0, j2.c c0, h h0) {
        coil.request.l l0 = e0.getRequest();
        if(c0 instanceof l2.h) {
            l2.g g0 = e0.getRequest().getTransitionFactory().create(((l2.h)c0), e0);
            if(g0 instanceof l2.d) {
                c0.onError(e0.getDrawable());
            }
            else {
                ((coil.d)h0).transitionStart(e0.getRequest(), g0);
                g0.transition();
                ((coil.d)h0).transitionEnd(e0.getRequest(), g0);
            }
        }
        else if(c0 != null) {
            c0.onError(e0.getDrawable());
        }
        ((coil.d)h0).onError(l0, e0);
        coil.request.k k0 = l0.getListener();
        if(k0 != null) {
            k0.onError(l0, e0);
        }
    }

    public static final Object access$executeMain(RealImageLoader realImageLoader0, coil.request.l l0, int v, kotlin.coroutines.d d0) {
        m m0;
        Object object3;
        h h4;
        j j0;
        coil.request.u u2;
        coil.request.l l4;
        Bitmap bitmap1;
        Object object2;
        h h2;
        Bitmap bitmap0;
        coil.request.l l3;
        h h0;
        coil.request.l l1;
        coil.request.u u0;
        RealImageLoader.executeMain.1 realImageLoader$executeMain$10;
        RealImageLoader realImageLoader1 = realImageLoader0;
        realImageLoader0.getClass();
        if(d0 instanceof RealImageLoader.executeMain.1) {
            realImageLoader$executeMain$10 = (RealImageLoader.executeMain.1)d0;
            int v1 = realImageLoader$executeMain$10.label;
            if((v1 & 0x80000000) == 0) {
                realImageLoader$executeMain$10 = new RealImageLoader.executeMain.1(realImageLoader1, d0);
            }
            else {
                realImageLoader$executeMain$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            realImageLoader$executeMain$10 = new RealImageLoader.executeMain.1(realImageLoader1, d0);
        }
        Object object0 = realImageLoader$executeMain$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(realImageLoader$executeMain$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                N0 n00 = Q0.getJob(realImageLoader$executeMain$10.getContext());
                u0 = realImageLoader1.k.requestDelegate(l0, n00);
                u0.assertActive();
                l1 = coil.request.l.newBuilder$default(l0, null, 1, null).defaults(realImageLoader0.getDefaults()).build();
                h0 = realImageLoader1.f.create(l1);
                try {
                    if(l1.getData() == n.INSTANCE) {
                        throw new NullRequestDataException();
                    }
                    u0.start();
                    if(v == 0) {
                        realImageLoader$executeMain$10.L$0 = realImageLoader1;
                        realImageLoader$executeMain$10.L$1 = u0;
                        realImageLoader$executeMain$10.L$2 = l1;
                        realImageLoader$executeMain$10.L$3 = h0;
                        realImageLoader$executeMain$10.label = 1;
                        if(-Lifecycles.awaitStarted(l1.getLifecycle(), realImageLoader$executeMain$10) != object1) {
                            goto label_48;
                        }
                    }
                    else {
                        goto label_48;
                    }
                    return object1;
                }
                catch(Throwable throwable0) {
                    l3 = l1;
                    goto label_159;
                }
            }
            case 1: {
                h h1 = (h)realImageLoader$executeMain$10.L$3;
                coil.request.l l2 = (coil.request.l)realImageLoader$executeMain$10.L$2;
                coil.request.u u1 = (coil.request.u)realImageLoader$executeMain$10.L$1;
                RealImageLoader realImageLoader2 = (RealImageLoader)realImageLoader$executeMain$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    h0 = h1;
                    realImageLoader1 = realImageLoader2;
                }
                catch(Throwable throwable0) {
                    l3 = l2;
                    u0 = u1;
                    h0 = h1;
                    realImageLoader1 = realImageLoader2;
                    goto label_159;
                }
                try {
                    l1 = l2;
                    u0 = u1;
                label_48:
                    i2.g g0 = realImageLoader1.getMemoryCache();
                    if(g0 == null) {
                        bitmap0 = null;
                    }
                    else {
                        MemoryCache.Key memoryCache$Key0 = l1.getPlaceholderMemoryCacheKey();
                        i2.f f0 = memoryCache$Key0 == null ? null : ((i2.j)g0).get(memoryCache$Key0);
                        bitmap0 = f0 == null ? null : f0.getBitmap();
                    }
                    Drawable drawable0 = bitmap0 == null ? l1.getPlaceholder() : new BitmapDrawable(l1.getContext().getResources(), bitmap0);
                    j2.c c0 = l1.getTarget();
                    if(c0 != null) {
                        c0.onStart(drawable0);
                    }
                    h2 = (coil.d)h0;
                    ((coil.d)h2).onStart(l1);
                }
                catch(Throwable throwable0) {
                    l3 = l1;
                    goto label_159;
                }
                try {
                    coil.request.k k0 = l1.getListener();
                    if(k0 != null) {
                        k0.onStart(l1);
                    }
                    ((coil.d)h2).resolveSizeStart(l1);
                    realImageLoader$executeMain$10.L$0 = realImageLoader1;
                    realImageLoader$executeMain$10.L$1 = u0;
                    realImageLoader$executeMain$10.L$2 = l1;
                    realImageLoader$executeMain$10.L$3 = h2;
                    realImageLoader$executeMain$10.L$4 = bitmap0;
                    realImageLoader$executeMain$10.label = 2;
                    object2 = l1.getSizeResolver().size(realImageLoader$executeMain$10);
                    if(object2 != object1) {
                        goto label_79;
                    }
                    return object1;
                }
                catch(Throwable throwable0) {
                    l3 = l1;
                    h0 = h2;
                    goto label_159;
                }
            label_79:
                bitmap1 = bitmap0;
                l4 = l1;
                object0 = object2;
                u2 = u0;
                goto label_100;
            }
            case 2: {
                Bitmap bitmap2 = (Bitmap)realImageLoader$executeMain$10.L$4;
                h h3 = (h)realImageLoader$executeMain$10.L$3;
                l4 = (coil.request.l)realImageLoader$executeMain$10.L$2;
                u2 = (coil.request.u)realImageLoader$executeMain$10.L$1;
                RealImageLoader realImageLoader3 = (RealImageLoader)realImageLoader$executeMain$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    bitmap1 = bitmap2;
                    h2 = h3;
                    realImageLoader1 = realImageLoader3;
                }
                catch(Throwable throwable0) {
                    h0 = h3;
                    l3 = l4;
                    u0 = u2;
                    realImageLoader1 = realImageLoader3;
                    goto label_159;
                }
                try {
                label_100:
                    j0 = (j)object0;
                    h4 = (coil.d)h2;
                    ((coil.d)h4).resolveSizeEnd(l4, j0);
                    goto label_112;
                }
                catch(Throwable throwable0) {
                    l3 = l4;
                    u0 = u2;
                    while(true) {
                        try {
                            h0 = h2;
                            goto label_159;
                        }
                        catch(Throwable throwable0) {
                        }
                        break;
                    }
                }
                l3 = l1;
                h0 = h2;
                goto label_159;
                try {
                label_112:
                    RealImageLoader.executeMain.result.1 realImageLoader$executeMain$result$10 = new RealImageLoader.executeMain.result.1(l4, realImageLoader1, j0, h4, bitmap1, null);
                    realImageLoader$executeMain$10.L$0 = realImageLoader1;
                    realImageLoader$executeMain$10.L$1 = u2;
                    realImageLoader$executeMain$10.L$2 = l4;
                    realImageLoader$executeMain$10.L$3 = h4;
                    realImageLoader$executeMain$10.L$4 = null;
                    realImageLoader$executeMain$10.label = 3;
                    object3 = kotlinx.coroutines.j.withContext(l4.getInterceptorDispatcher(), realImageLoader$executeMain$result$10, realImageLoader$executeMain$10);
                }
                catch(Throwable throwable0) {
                    h0 = h4;
                    l3 = l4;
                    u0 = u2;
                    goto label_159;
                }
                if(object3 != object1) {
                    l3 = l4;
                    u0 = u2;
                    break;
                }
                try {
                    return object1;
                }
                catch(Throwable throwable0) {
                    l3 = l1;
                    goto label_159;
                }
            }
            case 3: {
                h h5 = (h)realImageLoader$executeMain$10.L$3;
                l3 = (coil.request.l)realImageLoader$executeMain$10.L$2;
                u0 = (coil.request.u)realImageLoader$executeMain$10.L$1;
                RealImageLoader realImageLoader4 = (RealImageLoader)realImageLoader$executeMain$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    object3 = object0;
                    h4 = h5;
                    realImageLoader1 = realImageLoader4;
                    break;
                }
                catch(Throwable throwable0) {
                    h0 = h5;
                    realImageLoader1 = realImageLoader4;
                }
                goto label_159;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            m0 = (m)object3;
            if(m0 instanceof coil.request.w) {
                realImageLoader1.getClass();
                RealImageLoader.b(((coil.request.w)m0), l3.getTarget(), h4);
            }
            else if(m0 instanceof coil.request.e) {
                realImageLoader1.getClass();
                RealImageLoader.a(((coil.request.e)m0), l3.getTarget(), h4);
            }
            goto label_172;
        }
        catch(Throwable throwable0) {
            h0 = h4;
        }
        try {
        label_159:
            if(throwable0 instanceof CancellationException) {
                realImageLoader1.getClass();
                ((coil.d)h0).onCancel(l3);
                coil.request.k k1 = l3.getListener();
                if(k1 != null) {
                    k1.onCancel(l3);
                }
                throw throwable0;
            }
            m0 = realImageLoader1.k.errorResult(l3, throwable0);
            RealImageLoader.a(((coil.request.e)m0), l3.getTarget(), h0);
        }
        catch(Throwable throwable1) {
            u0.complete();
            throw throwable1;
        }
    label_172:
        u0.complete();
        return m0;
    }

    public static final List access$getInterceptors$p(RealImageLoader realImageLoader0) {
        return realImageLoader0.m;
    }

    public static void b(coil.request.w w0, j2.c c0, h h0) {
        coil.request.l l0 = w0.getRequest();
        if(c0 instanceof l2.h) {
            l2.g g0 = w0.getRequest().getTransitionFactory().create(((l2.h)c0), w0);
            if(g0 instanceof l2.d) {
                c0.onSuccess(w0.getDrawable());
            }
            else {
                ((coil.d)h0).transitionStart(w0.getRequest(), g0);
                g0.transition();
                ((coil.d)h0).transitionEnd(w0.getRequest(), g0);
            }
        }
        else if(c0 != null) {
            c0.onSuccess(w0.getDrawable());
        }
        ((coil.d)h0).onSuccess(l0, w0);
        coil.request.k k0 = l0.getListener();
        if(k0 != null) {
            k0.onSuccess(l0, w0);
        }
    }

    @Override  // coil.i
    public coil.request.d enqueue(coil.request.l l0) {
        coil.RealImageLoader.enqueue.job.1 realImageLoader$enqueue$job$10 = new p(l0, null) {
            final coil.request.l $request;
            int label;

            {
                RealImageLoader.this = realImageLoader0;
                this.$request = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new coil.RealImageLoader.enqueue.job.1(RealImageLoader.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((coil.RealImageLoader.enqueue.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = RealImageLoader.access$executeMain(RealImageLoader.this, this.$request, 0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                boolean z = !(((m)object0) instanceof coil.request.e);
                return object0;
            }
        };
        b0 b00 = kotlinx.coroutines.j.async$default(this.i, null, null, realImageLoader$enqueue$job$10, 3, null);
        return l0.getTarget() instanceof j2.d ? q.getRequestManager(((j2.b)(((j2.d)l0.getTarget()))).getView()).getDisposable(b00) : new coil.request.o(b00);
    }

    @Override  // coil.i
    public Object execute(coil.request.l l0, kotlin.coroutines.d d0) {
        return W.coroutineScope(new p(this, null) {
            final coil.request.l $request;
            private Object L$0;
            int label;

            {
                this.$request = l0;
                RealImageLoader.this = realImageLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new coil.RealImageLoader.execute.2(this.$request, RealImageLoader.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((coil.RealImageLoader.execute.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        b0 b00 = kotlinx.coroutines.j.async$default(((V)this.L$0), j0.getMain().getImmediate(), null, new p(this.$request, null) {
                            final coil.request.l $request;
                            int label;

                            {
                                RealImageLoader.this = realImageLoader0;
                                this.$request = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new coil.RealImageLoader.execute.2.job.1(RealImageLoader.this, this.$request, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((coil.RealImageLoader.execute.2.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.label = 1;
                                        object0 = RealImageLoader.access$executeMain(RealImageLoader.this, this.$request, 1, this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        }, 2, null);
                        if(this.$request.getTarget() instanceof j2.d) {
                            q.getRequestManager(((j2.b)(((j2.d)this.$request.getTarget()))).getView()).getDisposable(b00);
                        }
                        this.label = 1;
                        object0 = b00.await(this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
    }

    public final l getCallFactoryLazy() {
        return this.e;
    }

    public final c getComponentRegistry() {
        return this.g;
    }

    @Override  // coil.i
    public c getComponents() {
        return this.l;
    }

    public final Context getContext() {
        return this.a;
    }

    @Override  // coil.i
    public b getDefaults() {
        return this.b;
    }

    @Override  // coil.i
    public coil.disk.d getDiskCache() {
        return (coil.disk.d)this.d.getValue();
    }

    public final l getDiskCacheLazy() {
        return this.d;
    }

    public final g getEventListenerFactory() {
        return this.f;
    }

    public final w getLogger() [...] // Inlined contents

    @Override  // coil.i
    public i2.g getMemoryCache() {
        return (i2.g)this.c.getValue();
    }

    public final l getMemoryCacheLazy() {
        return this.c;
    }

    public final u getOptions() {
        return this.h;
    }

    @Override  // coil.i
    public ImageLoader.Builder newBuilder() {
        return new ImageLoader.Builder(this);
    }

    public final void onTrimMemory$coil_base_release(int v) {
        l l0 = this.c;
        if(l0 != null) {
            i2.g g0 = (i2.g)l0.getValue();
            if(g0 != null) {
                ((i2.j)g0).trimMemory(v);
            }
        }
    }

    @Override  // coil.i
    public void shutdown() {
        if(this.n.getAndSet(true)) {
            return;
        }
        W.cancel$default(this.i, null, 1, null);
        this.j.shutdown();
        i2.g g0 = this.getMemoryCache();
        if(g0 != null) {
            ((i2.j)g0).clear();
        }
    }
}

