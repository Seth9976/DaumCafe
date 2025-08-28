package coil.intercept;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.RealImageLoader;
import coil.c;
import coil.decode.DataSource;
import coil.decode.f;
import coil.decode.j;
import coil.decode.y;
import coil.fetch.k;
import coil.fetch.n;
import coil.h;
import coil.i;
import coil.memory.MemoryCache.Key;
import coil.request.l;
import coil.request.p;
import coil.request.v;
import coil.util.q;
import coil.util.s;
import coil.util.w;
import com.google.common.base.z;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class EngineInterceptor implements d {
    public static final a Companion;
    public final i a;
    public final v b;
    public final i2.i c;

    static {
        EngineInterceptor.Companion = new a(null);
    }

    public EngineInterceptor(i i0, v v0, w w0) {
        super();
        this.a = i0;
        this.b = v0;
        this.c = new i2.i(i0, v0, null);
    }

    public final Object a(c c0, l l0, Object object0, p p0, h h0, kotlin.coroutines.d d0) {
        coil.d d1;
        n n1;
        EngineInterceptor.fetch.1 engineInterceptor$fetch$11;
        int v3;
        Object object3;
        h h1;
        EngineInterceptor engineInterceptor0;
        int v1;
        EngineInterceptor.fetch.1 engineInterceptor$fetch$10;
        if(d0 instanceof EngineInterceptor.fetch.1) {
            engineInterceptor$fetch$10 = (EngineInterceptor.fetch.1)d0;
            int v = engineInterceptor$fetch$10.label;
            if((v & 0x80000000) == 0) {
                engineInterceptor$fetch$10 = new EngineInterceptor.fetch.1(this, d0);
            }
            else {
                engineInterceptor$fetch$10.label = v ^ 0x80000000;
            }
        }
        else {
            engineInterceptor$fetch$10 = new EngineInterceptor.fetch.1(this, d0);
        }
        Object object1 = engineInterceptor$fetch$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(engineInterceptor$fetch$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                v1 = 0;
                engineInterceptor0 = this;
                goto label_48;
            }
            case 1: {
                int v2 = engineInterceptor$fetch$10.I$0;
                n n0 = (n)engineInterceptor$fetch$10.L$6;
                h1 = (h)engineInterceptor$fetch$10.L$5;
                p0 = (p)engineInterceptor$fetch$10.L$4;
                object3 = engineInterceptor$fetch$10.L$3;
                l l1 = (l)engineInterceptor$fetch$10.L$2;
                c c1 = (c)engineInterceptor$fetch$10.L$1;
                engineInterceptor0 = (EngineInterceptor)engineInterceptor$fetch$10.L$0;
                r.throwOnFailure(object1);
                v3 = v2;
                c0 = c1;
                engineInterceptor$fetch$11 = engineInterceptor$fetch$10;
                n1 = n0;
                l0 = l1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Object object4 = (coil.fetch.l)object1;
            try {
                d1 = (coil.d)h1;
                d1.fetchEnd(l0, n1, p0, ((coil.fetch.l)object4));
            }
            catch(Throwable throwable0) {
                coil.fetch.v v4 = object4 instanceof coil.fetch.v ? ((coil.fetch.v)object4) : null;
                if(v4 != null) {
                    y y0 = v4.getSource();
                    if(y0 != null) {
                        q.closeQuietly(y0);
                    }
                }
                throw throwable0;
            }
            if(object4 != null) {
                return object4;
            }
            v1 = v3;
            engineInterceptor$fetch$10 = engineInterceptor$fetch$11;
            h0 = d1;
            object0 = object3;
        label_48:
            Pair pair0 = c0.newFetcher(object0, p0, engineInterceptor0.a, v1);
            if(pair0 == null) {
                break;
            }
            n1 = (n)pair0.getFirst();
            int v5 = ((Number)pair0.getSecond()).intValue();
            ((coil.d)h0).fetchStart(l0, n1, p0);
            engineInterceptor$fetch$10.L$0 = engineInterceptor0;
            engineInterceptor$fetch$10.L$1 = c0;
            engineInterceptor$fetch$10.L$2 = l0;
            engineInterceptor$fetch$10.L$3 = object0;
            engineInterceptor$fetch$10.L$4 = p0;
            engineInterceptor$fetch$10.L$5 = (coil.d)h0;
            engineInterceptor$fetch$10.L$6 = n1;
            engineInterceptor$fetch$10.I$0 = v5 + 1;
            engineInterceptor$fetch$10.label = 1;
            Object object5 = n1.fetch(engineInterceptor$fetch$10);
            if(object5 == object2) {
                return object2;
            }
            object3 = object0;
            h1 = (coil.d)h0;
            v3 = v5 + 1;
            object1 = object5;
            engineInterceptor$fetch$11 = engineInterceptor$fetch$10;
        }
        throw new IllegalStateException(("Unable to create a fetcher that supports: " + object0).toString());
    }

    public static final Bitmap access$convertDrawableToBitmap(EngineInterceptor engineInterceptor0, Drawable drawable0, p p0, List list0) {
        engineInterceptor0.getClass();
        if(drawable0 instanceof BitmapDrawable) {
            Bitmap bitmap0 = ((BitmapDrawable)drawable0).getBitmap();
            return b0.contains(q.getVALID_TRANSFORMATION_CONFIGS(), coil.util.a.getSafeConfig(bitmap0)) ? bitmap0 : s.INSTANCE.convertToBitmap(drawable0, p0.getConfig(), p0.getSize(), p0.getScale(), p0.getAllowInexactSize());
        }
        return s.INSTANCE.convertToBitmap(drawable0, p0.getConfig(), p0.getSize(), p0.getScale(), p0.getAllowInexactSize());
    }

    public static final Object access$decode(EngineInterceptor engineInterceptor0, coil.fetch.v v0, c c0, l l0, Object object0, p p0, h h0, kotlin.coroutines.d d0) {
        EngineInterceptor.decode.1 engineInterceptor$decode$11;
        int v5;
        coil.fetch.v v4;
        c c1;
        h h1;
        j j0;
        int v2;
        EngineInterceptor.decode.1 engineInterceptor$decode$10;
        engineInterceptor0.getClass();
        if(d0 instanceof EngineInterceptor.decode.1) {
            engineInterceptor$decode$10 = (EngineInterceptor.decode.1)d0;
            int v1 = engineInterceptor$decode$10.label;
            if((v1 & 0x80000000) == 0) {
                engineInterceptor$decode$10 = new EngineInterceptor.decode.1(engineInterceptor0, d0);
            }
            else {
                engineInterceptor$decode$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            engineInterceptor$decode$10 = new EngineInterceptor.decode.1(engineInterceptor0, d0);
        }
        Object object1 = engineInterceptor$decode$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(engineInterceptor$decode$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                v2 = 0;
                goto label_48;
            }
            case 1: {
                int v3 = engineInterceptor$decode$10.I$0;
                j0 = (j)engineInterceptor$decode$10.L$7;
                h1 = (h)engineInterceptor$decode$10.L$6;
                p p1 = (p)engineInterceptor$decode$10.L$5;
                object0 = engineInterceptor$decode$10.L$4;
                l l1 = (l)engineInterceptor$decode$10.L$3;
                c1 = (c)engineInterceptor$decode$10.L$2;
                v4 = (coil.fetch.v)engineInterceptor$decode$10.L$1;
                EngineInterceptor engineInterceptor1 = (EngineInterceptor)engineInterceptor$decode$10.L$0;
                r.throwOnFailure(object1);
                v5 = v3;
                engineInterceptor0 = engineInterceptor1;
                engineInterceptor$decode$11 = engineInterceptor$decode$10;
                p0 = p1;
                l0 = l1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            ((coil.d)h1).decodeEnd(l0, j0, p0, ((f)object1));
            if(((f)object1) != null) {
                Drawable drawable0 = ((f)object1).getDrawable();
                boolean z = ((f)object1).isSampled();
                DataSource dataSource0 = v4.getDataSource();
                y y0 = v4.getSource();
                String s = null;
                coil.decode.q q0 = y0 instanceof coil.decode.q ? ((coil.decode.q)y0) : null;
                if(q0 != null) {
                    s = q0.getDiskCacheKey$coil_base_release();
                }
                return new b(drawable0, z, dataSource0, s);
            }
            v2 = v5;
            v0 = v4;
            engineInterceptor$decode$10 = engineInterceptor$decode$11;
            h0 = (coil.d)h1;
            c0 = c1;
        label_48:
            Pair pair0 = c0.newDecoder(v0, p0, engineInterceptor0.a, v2);
            if(pair0 == null) {
                break;
            }
            j j1 = (j)pair0.getFirst();
            int v6 = ((Number)pair0.getSecond()).intValue();
            ((coil.d)h0).decodeStart(l0, j1, p0);
            engineInterceptor$decode$10.L$0 = engineInterceptor0;
            engineInterceptor$decode$10.L$1 = v0;
            engineInterceptor$decode$10.L$2 = c0;
            engineInterceptor$decode$10.L$3 = l0;
            engineInterceptor$decode$10.L$4 = object0;
            engineInterceptor$decode$10.L$5 = p0;
            engineInterceptor$decode$10.L$6 = (coil.d)h0;
            engineInterceptor$decode$10.L$7 = j1;
            engineInterceptor$decode$10.I$0 = v6 + 1;
            engineInterceptor$decode$10.label = 1;
            Object object3 = j1.decode(engineInterceptor$decode$10);
            if(object3 != object2) {
                v4 = v0;
                j0 = j1;
                c1 = c0;
                h1 = (coil.d)h0;
                v5 = v6 + 1;
                object1 = object3;
                engineInterceptor$decode$11 = engineInterceptor$decode$10;
                continue;
            }
            return object2;
        }
        throw new IllegalStateException(("Unable to create a decoder that supports: " + object0).toString());
    }

    public static final Object access$execute(EngineInterceptor engineInterceptor0, l l0, Object object0, p p0, h h0, kotlin.coroutines.d d0) {
        b b1;
        l l2;
        h h2;
        Ref.ObjectRef ref$ObjectRef8;
        Ref.ObjectRef ref$ObjectRef6;
        EngineInterceptor engineInterceptor1;
        Ref.ObjectRef ref$ObjectRef5;
        Ref.ObjectRef ref$ObjectRef4;
        h h1;
        Object object3;
        l l1;
        Ref.ObjectRef ref$ObjectRef3;
        EngineInterceptor.execute.1 engineInterceptor$execute$10;
        engineInterceptor0.getClass();
        if(d0 instanceof EngineInterceptor.execute.1) {
            engineInterceptor$execute$10 = (EngineInterceptor.execute.1)d0;
            int v = engineInterceptor$execute$10.label;
            if((v & 0x80000000) == 0) {
                engineInterceptor$execute$10 = new EngineInterceptor.execute.1(engineInterceptor0, d0);
            }
            else {
                engineInterceptor$execute$10.label = v ^ 0x80000000;
            }
        }
        else {
            engineInterceptor$execute$10 = new EngineInterceptor.execute.1(engineInterceptor0, d0);
        }
        Object object1 = engineInterceptor$execute$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        coil.fetch.v v1 = null;
        switch(engineInterceptor$execute$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = p0;
                Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                ref$ObjectRef1.element = ((RealImageLoader)engineInterceptor0.a).getComponents();
                Ref.ObjectRef ref$ObjectRef2 = new Ref.ObjectRef();
                try {
                    if(!engineInterceptor0.b.allowHardwareWorkerThread(((p)ref$ObjectRef0.element))) {
                        ref$ObjectRef0.element = p.copy$default(((p)ref$ObjectRef0.element), null, Bitmap.Config.ARGB_8888, null, null, null, false, false, false, null, null, null, null, null, null, null, 0x7FFD, null);
                    }
                    if(l0.getFetcherFactory() != null || l0.getDecoderFactory() != null) {
                        coil.b b0 = ((c)ref$ObjectRef1.element).newBuilder();
                        Pair pair0 = l0.getFetcherFactory();
                        if(pair0 != null) {
                            b0.getFetcherFactories$coil_base_release().add(0, pair0);
                        }
                        coil.decode.i i0 = l0.getDecoderFactory();
                        if(i0 != null) {
                            b0.getDecoderFactories$coil_base_release().add(0, i0);
                        }
                        ref$ObjectRef1.element = b0.build();
                    }
                    engineInterceptor$execute$10.L$0 = engineInterceptor0;
                    engineInterceptor$execute$10.L$1 = l0;
                    engineInterceptor$execute$10.L$2 = object0;
                    engineInterceptor$execute$10.L$3 = h0;
                    engineInterceptor$execute$10.L$4 = ref$ObjectRef0;
                    engineInterceptor$execute$10.L$5 = ref$ObjectRef1;
                    engineInterceptor$execute$10.L$6 = ref$ObjectRef2;
                    engineInterceptor$execute$10.L$7 = ref$ObjectRef2;
                    engineInterceptor$execute$10.label = 1;
                    object1 = engineInterceptor0.a(((c)ref$ObjectRef1.element), l0, object0, ((p)ref$ObjectRef0.element), h0, engineInterceptor$execute$10);
                }
                catch(Throwable throwable0) {
                    ref$ObjectRef3 = ref$ObjectRef2;
                    goto label_130;
                }
                if(object1 != object2) {
                    l1 = l0;
                    object3 = object0;
                    h1 = h0;
                    ref$ObjectRef4 = ref$ObjectRef0;
                    ref$ObjectRef5 = ref$ObjectRef1;
                    ref$ObjectRef3 = ref$ObjectRef2;
                    engineInterceptor1 = engineInterceptor0;
                    ref$ObjectRef6 = ref$ObjectRef3;
                    goto label_67;
                }
                break;
            }
            case 1: {
                ref$ObjectRef6 = (Ref.ObjectRef)engineInterceptor$execute$10.L$7;
                ref$ObjectRef3 = (Ref.ObjectRef)engineInterceptor$execute$10.L$6;
                Ref.ObjectRef ref$ObjectRef7 = (Ref.ObjectRef)engineInterceptor$execute$10.L$5;
                ref$ObjectRef4 = (Ref.ObjectRef)engineInterceptor$execute$10.L$4;
                h1 = (h)engineInterceptor$execute$10.L$3;
                Object object4 = engineInterceptor$execute$10.L$2;
                l1 = (l)engineInterceptor$execute$10.L$1;
                engineInterceptor1 = (EngineInterceptor)engineInterceptor$execute$10.L$0;
                try {
                    r.throwOnFailure(object1);
                    ref$ObjectRef5 = ref$ObjectRef7;
                    object3 = object4;
                label_67:
                    ref$ObjectRef6.element = object1;
                    Object object5 = ref$ObjectRef3.element;
                    if(((coil.fetch.l)object5) instanceof coil.fetch.v) {
                        EngineInterceptor.execute.executeResult.1 engineInterceptor$execute$executeResult$10 = new EngineInterceptor.execute.executeResult.1(engineInterceptor1, ref$ObjectRef3, ref$ObjectRef5, l1, object3, ref$ObjectRef4, h1, null);
                        engineInterceptor$execute$10.L$0 = engineInterceptor1;
                        engineInterceptor$execute$10.L$1 = l1;
                        engineInterceptor$execute$10.L$2 = h1;
                        engineInterceptor$execute$10.L$3 = ref$ObjectRef4;
                        engineInterceptor$execute$10.L$4 = ref$ObjectRef3;
                        engineInterceptor$execute$10.L$5 = null;
                        engineInterceptor$execute$10.L$6 = null;
                        engineInterceptor$execute$10.L$7 = null;
                        engineInterceptor$execute$10.label = 2;
                        object1 = kotlinx.coroutines.j.withContext(l1.getDecoderDispatcher(), engineInterceptor$execute$executeResult$10, engineInterceptor$execute$10);
                        if(object1 != object2) {
                            ref$ObjectRef8 = ref$ObjectRef4;
                            h2 = h1;
                            l2 = l1;
                            b1 = (b)object1;
                            goto label_102;
                        }
                    }
                    else {
                        if(!(((coil.fetch.l)object5) instanceof k)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        b1 = new b(((k)object5).getDrawable(), ((k)ref$ObjectRef3.element).isSampled(), ((k)ref$ObjectRef3.element).getDataSource(), null);
                        ref$ObjectRef8 = ref$ObjectRef4;
                        h2 = h1;
                        l2 = l1;
                        goto label_102;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_130;
                }
            }
            case 2: {
                ref$ObjectRef3 = (Ref.ObjectRef)engineInterceptor$execute$10.L$4;
                ref$ObjectRef8 = (Ref.ObjectRef)engineInterceptor$execute$10.L$3;
                h2 = (h)engineInterceptor$execute$10.L$2;
                l2 = (l)engineInterceptor$execute$10.L$1;
                EngineInterceptor engineInterceptor2 = (EngineInterceptor)engineInterceptor$execute$10.L$0;
                try {
                    r.throwOnFailure(object1);
                    b1 = (b)object1;
                    engineInterceptor1 = engineInterceptor2;
                }
                catch(Throwable throwable0) {
                    goto label_130;
                }
            label_102:
                coil.fetch.v v2 = ref$ObjectRef3.element instanceof coil.fetch.v ? ((coil.fetch.v)ref$ObjectRef3.element) : null;
                if(v2 != null) {
                    y y0 = v2.getSource();
                    if(y0 != null) {
                        q.closeQuietly(y0);
                    }
                }
                engineInterceptor$execute$10.L$0 = null;
                engineInterceptor$execute$10.L$1 = null;
                engineInterceptor$execute$10.L$2 = null;
                engineInterceptor$execute$10.L$3 = null;
                engineInterceptor$execute$10.L$4 = null;
                engineInterceptor$execute$10.L$5 = null;
                engineInterceptor$execute$10.L$6 = null;
                engineInterceptor$execute$10.L$7 = null;
                engineInterceptor$execute$10.label = 3;
                object1 = engineInterceptor1.transform$coil_base_release(b1, l2, ((p)ref$ObjectRef8.element), h2, engineInterceptor$execute$10);
                if(object1 != object2) {
                    goto label_120;
                }
                break;
            }
            case 3: {
                r.throwOnFailure(object1);
            label_120:
                object2 = (b)object1;
                Drawable drawable0 = ((b)object2).getDrawable();
                if(drawable0 instanceof BitmapDrawable) {
                    v1 = (BitmapDrawable)drawable0;
                }
                if(v1 != null) {
                    Bitmap bitmap0 = ((BitmapDrawable)v1).getBitmap();
                    if(bitmap0 != null) {
                        bitmap0.prepareToDraw();
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            return object2;
        }
        catch(Throwable throwable0) {
        }
    label_130:
        Object object6 = ref$ObjectRef3.element;
        if(object6 instanceof coil.fetch.v) {
            v1 = (coil.fetch.v)object6;
        }
        if(v1 != null) {
            y y1 = v1.getSource();
            if(y1 != null) {
                q.closeQuietly(y1);
            }
        }
        throw throwable0;
    }

    public static final Object access$fetch(EngineInterceptor engineInterceptor0, c c0, l l0, Object object0, p p0, h h0, kotlin.coroutines.d d0) {
        return engineInterceptor0.a(c0, l0, object0, p0, h0, d0);
    }

    @Override  // coil.intercept.d
    public Object intercept(coil.intercept.c c0, kotlin.coroutines.d d0) {
        EngineInterceptor engineInterceptor0;
        l l0;
        coil.intercept.c c1;
        coil.intercept.EngineInterceptor.intercept.1 engineInterceptor$intercept$10;
        i2.i i0 = this.c;
        if(d0 instanceof coil.intercept.EngineInterceptor.intercept.1) {
            engineInterceptor$intercept$10 = (coil.intercept.EngineInterceptor.intercept.1)d0;
            int v = engineInterceptor$intercept$10.label;
            if((v & 0x80000000) == 0) {
                engineInterceptor$intercept$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        EngineInterceptor.this = engineInterceptor0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return EngineInterceptor.this.intercept(null, this);
                    }
                };
            }
            else {
                engineInterceptor$intercept$10.label = v ^ 0x80000000;
            }
        }
        else {
            engineInterceptor$intercept$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    EngineInterceptor.this = engineInterceptor0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return EngineInterceptor.this.intercept(null, this);
                }
            };
        }
        Object object0 = engineInterceptor$intercept$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(engineInterceptor$intercept$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    c1 = (RealInterceptorChain)c0;
                    l0 = ((RealInterceptorChain)c1).getRequest();
                }
                catch(Throwable throwable0) {
                    c1 = c0;
                    engineInterceptor0 = this;
                    goto label_47;
                }
                try {
                    Object object2 = l0.getData();
                    coil.size.j j0 = ((RealInterceptorChain)c1).getSize();
                    h h0 = q.getEventListener(c1);
                    p p0 = this.b.options(l0, j0);
                    ((coil.d)h0).mapStart(l0, object2);
                    Object object3 = ((RealImageLoader)this.a).getComponents().map(object2, p0);
                    ((coil.d)h0).mapEnd(l0, object3);
                    MemoryCache.Key memoryCache$Key0 = i0.newCacheKey(l0, object3, p0, ((coil.d)h0));
                    i2.f f0 = memoryCache$Key0 == null ? null : i0.getCacheValue(l0, memoryCache$Key0, j0, p0.getScale());
                    if(f0 != null) {
                        return i0.newResult(c1, l0, memoryCache$Key0, f0);
                    }
                    coil.intercept.EngineInterceptor.intercept.2 engineInterceptor$intercept$20 = new U7.p(l0, object3, p0, ((coil.d)h0), memoryCache$Key0, c1, null) {
                        final MemoryCache.Key $cacheKey;
                        final coil.intercept.c $chain;
                        final h $eventListener;
                        final Object $mappedData;
                        final p $options;
                        final l $request;
                        int label;

                        {
                            EngineInterceptor.this = engineInterceptor0;
                            this.$request = l0;
                            this.$mappedData = object0;
                            this.$options = p0;
                            this.$eventListener = h0;
                            this.$cacheKey = memoryCache$Key0;
                            this.$chain = c0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new coil.intercept.EngineInterceptor.intercept.2(EngineInterceptor.this, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((coil.intercept.EngineInterceptor.intercept.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    object0 = EngineInterceptor.access$execute(EngineInterceptor.this, this.$request, this.$mappedData, this.$options, this.$eventListener, this);
                                    if(object0 == object1) {
                                        return object1;
                                    }
                                    break;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            boolean z = EngineInterceptor.this.c.setCacheValue(this.$cacheKey, this.$request, ((b)object0));
                            Drawable drawable0 = ((b)object0).getDrawable();
                            DataSource dataSource0 = ((b)object0).getDataSource();
                            return z ? new coil.request.w(drawable0, this.$request, dataSource0, this.$cacheKey, ((b)object0).getDiskCacheKey(), ((b)object0).isSampled(), q.isPlaceholderCached(this.$chain)) : new coil.request.w(drawable0, this.$request, dataSource0, null, ((b)object0).getDiskCacheKey(), ((b)object0).isSampled(), q.isPlaceholderCached(this.$chain));
                        }
                    };
                    engineInterceptor$intercept$10.L$0 = this;
                    engineInterceptor$intercept$10.L$1 = c1;
                    engineInterceptor$intercept$10.label = 1;
                    object0 = kotlinx.coroutines.j.withContext(l0.getFetcherDispatcher(), engineInterceptor$intercept$20, engineInterceptor$intercept$10);
                    return object0 == object1 ? object1 : object0;
                }
                catch(Throwable throwable0) {
                }
                engineInterceptor0 = this;
                goto label_47;
            }
            case 1: {
                coil.intercept.c c2 = (coil.intercept.c)engineInterceptor$intercept$10.L$1;
                engineInterceptor0 = (EngineInterceptor)engineInterceptor$intercept$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return object0;
                }
                catch(Throwable throwable0) {
                    c1 = c2;
                }
            label_47:
                if(throwable0 instanceof CancellationException) {
                    throw throwable0;
                }
                l l1 = ((RealInterceptorChain)c1).getRequest();
                return engineInterceptor0.b.errorResult(l1, throwable0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object transform$coil_base_release(b b0, l l0, p p0, h h0, kotlin.coroutines.d d0) {
        List list0 = l0.getTransformations();
        if(list0.isEmpty()) {
            return b0;
        }
        return !(b0.getDrawable() instanceof BitmapDrawable) && !l0.getAllowConversionToBitmap() ? b0 : kotlinx.coroutines.j.withContext(l0.getTransformationDispatcher(), new U7.p(b0, p0, list0, h0, l0, null) {
            final h $eventListener;
            final p $options;
            final l $request;
            final b $result;
            final List $transformations;
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                EngineInterceptor.this = engineInterceptor0;
                this.$result = b0;
                this.$options = p0;
                this.$transformations = list0;
                this.$eventListener = h0;
                this.$request = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new coil.intercept.EngineInterceptor.transform.3(EngineInterceptor.this, this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((coil.intercept.EngineInterceptor.transform.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v2;
                int v1;
                p p0;
                List list0;
                Bitmap bitmap0;
                V v0;
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v0 = (V)this.L$0;
                        bitmap0 = EngineInterceptor.access$convertDrawableToBitmap(EngineInterceptor.this, this.$result.getDrawable(), this.$options, this.$transformations);
                        ((coil.d)this.$eventListener).transformStart(this.$request, bitmap0);
                        list0 = this.$transformations;
                        p0 = this.$options;
                        v1 = list0.size();
                        v2 = 0;
                        break;
                    }
                    case 1: {
                        v1 = this.I$1;
                        int v3 = this.I$0;
                        p0 = (p)this.L$2;
                        list0 = (List)this.L$1;
                        v0 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        bitmap0 = (Bitmap)object0;
                        W.ensureActive(v0);
                        v2 = v3 + 1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(v2 >= v1) {
                    ((coil.d)this.$eventListener).transformEnd(this.$request, bitmap0);
                    BitmapDrawable bitmapDrawable0 = new BitmapDrawable(this.$request.getContext().getResources(), bitmap0);
                    return b.copy$default(this.$result, bitmapDrawable0, false, null, null, 14, null);
                }
                z.y(list0.get(v2));
                p0.getSize();
                this.L$0 = v0;
                this.L$1 = list0;
                this.L$2 = p0;
                this.I$0 = v2;
                this.I$1 = v1;
                this.label = 1;
                throw null;
            }
        }, d0);
    }
}

