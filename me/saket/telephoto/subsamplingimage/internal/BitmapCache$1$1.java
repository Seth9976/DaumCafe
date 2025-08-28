package me.saket.telephoto.subsamplingimage.internal;

import U7.p;
import androidx.compose.ui.graphics.A0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;

public final class BitmapCache.1.1 implements i {
    public final g b;
    public final V c;

    public BitmapCache.1.1(g g0, V v0) {
        super();
        this.b = g0;
        this.c = v0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((List)object0), d0);
    }

    public final Object emit(List list0, d d0) {
        g g0;
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v2 = 0; true; ++v2) {
            g0 = this.b;
            if(v2 >= v) {
                break;
            }
            Object object0 = list0.get(v2);
            if(!((Map)((StateFlowImpl)g.access$getCachedBitmaps$p(g0)).getValue()).containsKey(((h)object0))) {
                arrayList0.add(object0);
            }
        }
        int v3 = arrayList0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            h h0 = (h)arrayList0.get(v4);
            me.saket.telephoto.subsamplingimage.internal.BitmapCache.1.1.emit.2.job.1 bitmapCache$1$1$emit$2$job$10 = new p(h0, null) {
                final h $region;
                int label;

                {
                    g.this = g0;
                    this.$region = h0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new me.saket.telephoto.subsamplingimage.internal.BitmapCache.1.1.emit.2.job.1(g.this, this.$region, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((me.saket.telephoto.subsamplingimage.internal.BitmapCache.1.1.emit.2.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            object0 = g.access$getDecoder$p(g.this).decodeRegion(this.$region, this);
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
                    P p0 = g.access$getCachedBitmaps$p(g.this);
                    h h0 = this.$region;
                    do {
                        Object object2 = ((StateFlowImpl)p0).getValue();
                    }
                    while(!((StateFlowImpl)p0).compareAndSet(object2, G0.plus(((Map)object2), t.to(h0, new me.saket.telephoto.subsamplingimage.internal.d(((A0)object0))))));
                    return L.INSTANCE;
                }
            };
            N0 n00 = l.launch$default(this.c, null, null, bitmapCache$1$1$emit$2$job$10, 3, null);
            P p0 = g.access$getCachedBitmaps$p(g0);
            do {
                Object object1 = ((StateFlowImpl)p0).getValue();
            }
            while(!((StateFlowImpl)p0).compareAndSet(object1, G0.plus(((Map)object1), t.to(h0, new c(n00)))));
        }
        Iterable iterable0 = ((Map)((StateFlowImpl)g.access$getCachedBitmaps$p(g0)).getValue()).keySet();
        ArrayList arrayList1 = new ArrayList();
        for(Object object2: iterable0) {
            if(!list0.contains(((h)object2))) {
                arrayList1.add(object2);
            }
        }
        int v5 = arrayList1.size();
        for(int v1 = 0; v1 < v5; ++v1) {
            h h1 = (h)arrayList1.get(v1);
            Object object3 = ((Map)((StateFlowImpl)g.access$getCachedBitmaps$p(g0)).getValue()).get(h1);
            c c0 = object3 instanceof c ? ((c)object3) : null;
            if(c0 != null) {
                N0 n01 = c0.getJob();
                if(n01 != null) {
                    L0.cancel$default(n01, null, 1, null);
                }
            }
        }
        P p1 = g.access$getCachedBitmaps$p(g0);
        do {
            Object object4 = ((StateFlowImpl)p1).getValue();
        }
        while(!((StateFlowImpl)p1).compareAndSet(object4, G0.minus(((Map)object4), s0.toSet(arrayList1))));
        return L.INSTANCE;
    }
}

