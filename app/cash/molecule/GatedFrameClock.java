package app.cash.molecule;

import U7.p;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.u0;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.l;

public final class GatedFrameClock implements u0 {
    public final k b;
    public boolean c;
    public long d;
    public int e;
    public final BroadcastFrameClock f;

    public GatedFrameClock(V v0) {
        A.checkNotNullParameter(v0, "scope");
        super();
        this.b = n.Channel$default(-1, null, null, 6, null);
        l.launch$default(v0, null, null, new p(null) {
            Object L$0;
            int label;

            {
                GatedFrameClock.this = gatedFrameClock0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new app.cash.molecule.GatedFrameClock.1(GatedFrameClock.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((app.cash.molecule.GatedFrameClock.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                m m1;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        m0 = GatedFrameClock.access$getFrameSends$p(GatedFrameClock.this).iterator();
                        goto label_12;
                    }
                    case 1: {
                        m1 = (m)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(((Boolean)object0).booleanValue()) {
                    m0 = (g)m1;
                    ((g)m0).next();
                    GatedFrameClock.access$sendFrame(GatedFrameClock.this);
                label_12:
                    this.L$0 = m0;
                    this.label = 1;
                    m1 = (g)m0;
                    object0 = ((g)m1).hasNext(this);
                    if(object0 != object1) {
                        continue;
                    }
                    return object1;
                }
                return L.INSTANCE;
            }
        }, 3, null);
        this.c = true;
        this.f = new BroadcastFrameClock(new U7.a() {
            {
                GatedFrameClock.this = gatedFrameClock0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(GatedFrameClock.this.isRunning()) {
                    kotlinx.coroutines.channels.r.getOrThrow-impl(GatedFrameClock.access$getFrameSends$p(GatedFrameClock.this).trySend-JP2dKIU(L.INSTANCE));
                }
            }
        });
    }

    public final void a() {
        int v1;
        long v = System.nanoTime();
        if(v == this.d) {
            v1 = this.e + 1;
        }
        else {
            this.d = v;
            v1 = 0;
        }
        this.e = v1;
        this.f.sendFrame(v + ((long)v1));
    }

    public static final k access$getFrameSends$p(GatedFrameClock gatedFrameClock0) {
        return gatedFrameClock0.b;
    }

    public static final void access$sendFrame(GatedFrameClock gatedFrameClock0) {
        gatedFrameClock0.a();
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public kotlin.coroutines.k get(kotlin.coroutines.l l0) {
        return s0.get(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public kotlin.coroutines.l getKey() {
        return u0.super.getKey();
    }

    public final boolean isRunning() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.u0
    public kotlin.coroutines.m minusKey(kotlin.coroutines.l l0) {
        return s0.minusKey(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public kotlin.coroutines.m plus(kotlin.coroutines.m m0) {
        return s0.plus(this, m0);
    }

    public final void setRunning(boolean z) {
        boolean z1 = z && !this.c;
        this.c = z;
        if(z1) {
            this.a();
        }
    }

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        return this.f.withFrameNanos(l0, d0);
    }
}

