package androidx.compose.material.ripple;

import U7.a;
import U7.p;
import androidx.collection.c0;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.t;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import g0.B;
import g0.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public abstract class RippleNode extends v implements F, h, r {
    public static final int $stable = 8;
    public final m o;
    public final boolean p;
    public final float q;
    public final i0 r;
    public final a s;
    public StateLayer t;
    public float u;
    public long v;
    public boolean w;
    public final c0 x;

    public RippleNode(m m0, boolean z, float f, i0 i00, a a0, s s0) {
        super();
        this.o = m0;
        this.p = z;
        this.q = f;
        this.r = i00;
        this.s = a0;
        this.v = O.r.Companion.getZero-NH-jbRc();
        this.x = new c0(0, 1, null);
    }

    public static final void access$updateStateLayer(RippleNode rippleNode0, l l0, V v0) {
        StateLayer stateLayer0 = rippleNode0.t;
        if(stateLayer0 == null) {
            stateLayer0 = new StateLayer(rippleNode0.p, rippleNode0.s);
            androidx.compose.ui.node.s.invalidateDraw(rippleNode0);
            rippleNode0.t = stateLayer0;
        }
        stateLayer0.handleInteraction$material_ripple_release(l0, v0);
    }

    public abstract void addRipple-12SF9DM(androidx.compose.foundation.interaction.r arg1, long arg2, float arg3);

    public final void b(t t0) {
        if(t0 instanceof androidx.compose.foundation.interaction.r) {
            this.addRipple-12SF9DM(((androidx.compose.foundation.interaction.r)t0), this.v, this.u);
            return;
        }
        if(t0 instanceof androidx.compose.foundation.interaction.s) {
            this.removeRipple(((androidx.compose.foundation.interaction.s)t0).getPress());
            return;
        }
        if(t0 instanceof q) {
            this.removeRipple(((q)t0).getPress());
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        ((Y)f0).drawContent();
        StateLayer stateLayer0 = this.t;
        if(stateLayer0 != null) {
            stateLayer0.drawStateLayer-mxwnekA(((Y)f0), this.u, this.getRippleColor-0d7_KjU());
        }
        this.drawRipples(((Y)f0));
    }

    public abstract void drawRipples(DrawScope arg1);

    public final long getRippleColor-0d7_KjU() {
        return this.r.invoke-0d7_KjU();
    }

    @Override  // androidx.compose.ui.v
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            private Object L$0;
            int label;

            {
                RippleNode.this = rippleNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.material.ripple.RippleNode.onAttach.1(RippleNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material.ripple.RippleNode.onAttach.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        kotlinx.coroutines.flow.h h0 = RippleNode.this.o.getInteractions();
                        androidx.compose.material.ripple.m m0 = new androidx.compose.material.ripple.m(RippleNode.this, v0);
                        this.label = 1;
                        return h0.collect(m0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        F.super.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        this.w = true;
        e e0 = k.requireDensity(this);
        this.v = B.toSize-ozmzZPI(v);
        this.u = Float.isNaN(this.q) ? androidx.compose.material.ripple.f.getRippleEndRadius-cSwnlzA(e0, this.p, this.v) : e0.toPx-0680j_4(this.q);
        c0 c00 = this.x;
        Object[] arr_object = c00.content;
        int v1 = c00._size;
        for(int v2 = 0; v2 < v1; ++v2) {
            this.b(((t)arr_object[v2]));
        }
        c00.clear();
    }

    public abstract void removeRipple(androidx.compose.foundation.interaction.r arg1);
}

