package androidx.compose.ui.text.font;

import U7.l;
import androidx.compose.ui.text.platform.s;
import androidx.compose.ui.text.platform.t;
import e0.b;
import e0.c;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class AsyncTypefaceCache {
    public static final int $stable = 8;
    public final Object a;
    public final b b;
    public final c c;
    public final t d;

    public AsyncTypefaceCache() {
        super();
        this.a = null;
        this.b = new b(16);
        this.c = new c(0, 1, null);
        this.d = s.createSynchronizedObject();
    }

    public final h get-1ASDuI8(q q0, a0 a00) {
        h h0;
        i i0 = new i(q0, a00.getCacheKey());
        t t0 = this.d;
        __monitor_enter(t0);
        try {
            h0 = (h)this.b.get(i0);
            if(h0 == null) {
                h0 = (h)this.c.get(i0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return h0;
    }

    public final void put(q q0, a0 a00, Object object0, boolean z) {
        i i0 = new i(q0, a00.getCacheKey());
        t t0 = this.d;
        __monitor_enter(t0);
        try {
            if(object0 == null) {
                h h4 = h.box-impl(this.a);
                h h5 = (h)this.c.put(i0, h4);
            }
            else if(z) {
                h h0 = h.box-impl(object0);
                h h1 = (h)this.c.put(i0, h0);
            }
            else {
                h h2 = h.box-impl(object0);
                h h3 = (h)this.b.put(i0, h2);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
    }

    public static void put$default(AsyncTypefaceCache asyncTypefaceCache0, q q0, a0 a00, Object object0, boolean z, int v, Object object1) {
        if((v & 8) != 0) {
            z = false;
        }
        asyncTypefaceCache0.put(q0, a00, object0, z);
    }

    public final Object runCached(q q0, a0 a00, boolean z, l l0, d d0) {
        i i1;
        AsyncTypefaceCache asyncTypefaceCache0;
        Object object2;
        androidx.compose.ui.text.font.AsyncTypefaceCache.runCached.1 asyncTypefaceCache$runCached$10;
        if(d0 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.runCached.1) {
            asyncTypefaceCache$runCached$10 = (androidx.compose.ui.text.font.AsyncTypefaceCache.runCached.1)d0;
            int v = asyncTypefaceCache$runCached$10.label;
            if((v & 0x80000000) == 0) {
                asyncTypefaceCache$runCached$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        AsyncTypefaceCache.this = asyncTypefaceCache0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AsyncTypefaceCache.this.runCached(null, null, false, null, this);
                    }
                };
            }
            else {
                asyncTypefaceCache$runCached$10.label = v ^ 0x80000000;
            }
        }
        else {
            asyncTypefaceCache$runCached$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                boolean Z$0;
                int label;
                Object result;

                {
                    AsyncTypefaceCache.this = asyncTypefaceCache0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AsyncTypefaceCache.this.runCached(null, null, false, null, this);
                }
            };
        }
        Object object0 = asyncTypefaceCache$runCached$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(asyncTypefaceCache$runCached$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = new i(q0, a00.getCacheKey());
                t t0 = this.d;
                __monitor_enter(t0);
                try {
                    h h0 = (h)this.b.get(i0);
                    if(h0 == null) {
                        h0 = (h)this.c.get(i0);
                    }
                    if(h0 != null) {
                        object2 = h0.unbox-impl();
                        goto label_26;
                    }
                    goto label_28;
                }
                catch(Throwable throwable0) {
                }
                __monitor_exit(t0);
                throw throwable0;
            label_26:
                __monitor_exit(t0);
                return object2;
            label_28:
                __monitor_exit(t0);
                asyncTypefaceCache$runCached$10.L$0 = this;
                asyncTypefaceCache$runCached$10.L$1 = i0;
                asyncTypefaceCache$runCached$10.Z$0 = z;
                asyncTypefaceCache$runCached$10.label = 1;
                Object object3 = l0.invoke(asyncTypefaceCache$runCached$10);
                if(object3 == object1) {
                    return object1;
                }
                asyncTypefaceCache0 = this;
                object0 = object3;
                i1 = i0;
                break;
            }
            case 1: {
                z = asyncTypefaceCache$runCached$10.Z$0;
                i1 = (i)asyncTypefaceCache$runCached$10.L$1;
                asyncTypefaceCache0 = (AsyncTypefaceCache)asyncTypefaceCache$runCached$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        t t1 = asyncTypefaceCache0.d;
        __monitor_enter(t1);
        try {
            if(object0 == null) {
                h h3 = h.box-impl(asyncTypefaceCache0.a);
                asyncTypefaceCache0.c.put(i1, h3);
            }
            else if(z) {
                h h1 = h.box-impl(object0);
                asyncTypefaceCache0.c.put(i1, h1);
            }
            else {
                h h2 = h.box-impl(object0);
                asyncTypefaceCache0.b.put(i1, h2);
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(t1);
            throw throwable1;
        }
        __monitor_exit(t1);
        return object0;
    }

    public final Object runCachedBlocking(q q0, a0 a00, U7.a a0) {
        Object object0;
        t t0 = this.d;
        __monitor_enter(t0);
        try {
            i i0 = new i(q0, a00.getCacheKey());
            h h0 = (h)this.b.get(i0);
            if(h0 == null) {
                h0 = (h)this.c.get(i0);
            }
            if(h0 != null) {
                object0 = h0.unbox-impl();
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(t0);
        throw throwable0;
    label_12:
        __monitor_exit(t0);
        return object0;
    label_14:
        __monitor_exit(t0);
        Object object1 = a0.invoke();
        AsyncTypefaceCache.put$default(this, q0, a00, object1, false, 8, null);
        return object1;
    }
}

