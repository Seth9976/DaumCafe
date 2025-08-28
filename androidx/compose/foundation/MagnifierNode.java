package androidx.compose.foundation;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import android.view.View;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.r;
import androidx.compose.ui.node.t;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.v;
import g0.A;
import g0.B;
import g0.e;
import g0.j;
import g0.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;

public final class MagnifierNode extends v implements N0, f1, r, t {
    public static final int $stable = 8;
    public n0 A;
    public final D0 B;
    public a2 C;
    public long D;
    public A E;
    public k F;
    public l o;
    public l p;
    public l q;
    public float r;
    public boolean s;
    public long t;
    public float u;
    public float v;
    public boolean w;
    public p0 x;
    public View y;
    public e z;

    public MagnifierNode(l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00, int v1, s s0) {
        this(l0, ((v1 & 2) == 0 ? l1 : null), ((v1 & 4) == 0 ? l2 : null), ((v1 & 8) == 0 ? f : NaNf), ((v1 & 16) == 0 ? z : false), ((v1 & 0x20) == 0 ? v : q.Companion.getUnspecified-MYxV2XQ()), ((v1 & 0x40) == 0 ? f1 : j.Companion.getUnspecified-D9Ej5fM()), ((v1 & 0x80) == 0 ? f2 : j.Companion.getUnspecified-D9Ej5fM()), ((v1 & 0x100) == 0 ? z1 : true), ((v1 & 0x200) == 0 ? p00 : p0.Companion.getForCurrentPlatform()), null);
    }

    public MagnifierNode(l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00, s s0) {
        super();
        this.o = l0;
        this.p = l1;
        this.q = l2;
        this.r = f;
        this.s = z;
        this.t = v;
        this.u = f1;
        this.v = f2;
        this.w = z1;
        this.x = p00;
        this.B = N1.mutableStateOf(null, N1.neverEqualPolicy());
        this.D = i.Companion.getUnspecified-F1C5BW0();
    }

    public static final N access$getLayoutCoordinates(MagnifierNode magnifierNode0) {
        return (N)magnifierNode0.B.getValue();
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        ((o)w0).set(Z.getMagnifierPositionInRoot(), new a() {
            {
                MagnifierNode.this = magnifierNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return i.box-impl(this.invoke-F1C5BW0());
            }

            public final long invoke-F1C5BW0() {
                return MagnifierNode.this.D;
            }
        });
    }

    public final long b() {
        if(this.C == null) {
            this.C = N1.derivedStateOf(new MagnifierNode.anchorPositionInRoot.1(this));
        }
        return this.C == null ? i.Companion.getUnspecified-F1C5BW0() : ((i)this.C.getValue()).unbox-impl();
    }

    public final void c() {
        n0 n00 = this.A;
        if(n00 != null) {
            ((q0)n00).dismiss();
        }
        View view0 = this.y == null ? androidx.compose.ui.node.l.requireView(this) : this.y;
        this.y = view0;
        e e0 = this.z == null ? androidx.compose.ui.node.k.requireDensity(this) : this.z;
        this.z = e0;
        this.A = this.x.create-nHHXs2Y(view0, this.s, this.t, this.u, this.v, this.w, e0, this.r);
        this.e();
    }

    public final void d() {
        long v1;
        e e0 = this.z;
        if(e0 == null) {
            e0 = androidx.compose.ui.node.k.requireDensity(this);
            this.z = e0;
        }
        long v = ((i)this.o.invoke(e0)).unbox-impl();
        if(O.j.isSpecified-k-4lQ0M(v) && O.j.isSpecified-k-4lQ0M(this.b())) {
            this.D = i.plus-MK-Hz9U(this.b(), v);
            l l0 = this.p;
            if(l0 == null) {
                v1 = i.Companion.getUnspecified-F1C5BW0();
            }
            else {
                i i0 = i.box-impl(((i)l0.invoke(e0)).unbox-impl());
                if(!O.j.isSpecified-k-4lQ0M(i0.unbox-impl())) {
                    i0 = null;
                }
                v1 = i0 == null ? i.Companion.getUnspecified-F1C5BW0() : i.plus-MK-Hz9U(this.b(), i0.unbox-impl());
            }
            if(this.A == null) {
                this.c();
            }
            n0 n00 = this.A;
            if(n00 != null) {
                n00.update-Wko1d7g(this.D, v1, this.r);
            }
            this.e();
            return;
        }
        this.D = i.Companion.getUnspecified-F1C5BW0();
        n0 n01 = this.A;
        if(n01 != null) {
            ((q0)n01).dismiss();
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        ((Y)f0).drawContent();
        k k0 = this.F;
        if(k0 != null) {
            kotlinx.coroutines.channels.r.box-impl(k0.trySend-JP2dKIU(L.INSTANCE));
        }
    }

    public final void e() {
        n0 n00 = this.A;
        if(n00 == null) {
            return;
        }
        e e0 = this.z;
        if(e0 == null) {
            return;
        }
        if(!A.equals-impl(((q0)n00).getSize-YbymL2g(), this.E)) {
            l l0 = this.q;
            if(l0 != null) {
                l0.invoke(q.box-impl(e0.toDpSize-k-rfVVM(B.toSize-ozmzZPI(((q0)n00).getSize-YbymL2g()))));
            }
            this.E = A.box-impl(((q0)n00).getSize-YbymL2g());
        }
    }

    public final boolean getClippingEnabled() {
        return this.w;
    }

    public final float getCornerRadius-D9Ej5fM() {
        return this.u;
    }

    public final float getElevation-D9Ej5fM() {
        return this.v;
    }

    public final l getMagnifierCenter() {
        return this.p;
    }

    public final l getOnSizeChanged() {
        return this.q;
    }

    public final p0 getPlatformMagnifierFactory() {
        return this.x;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    public final long getSize-MYxV2XQ() {
        return this.t;
    }

    public final l getSourceCenter() {
        return this.o;
    }

    public final boolean getUseTextDefault() {
        return this.s;
    }

    public final float getZoom() {
        return this.r;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.onObservedReadsChanged();
        this.F = n.Channel$default(0, null, null, 7, null);
        kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            int label;

            {
                MagnifierNode.this = magnifierNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.MagnifierNode.onAttach.1(MagnifierNode.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.MagnifierNode.onAttach.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        goto label_11;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        goto label_16;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                do {
                    n0 n00 = MagnifierNode.this.A;
                    if(n00 != null) {
                        ((q0)n00).updateContent();
                    }
                    do {
                    label_11:
                        k k0 = MagnifierNode.this.F;
                        if(k0 != null) {
                            this.label = 1;
                            if(k0.receive(this) == object1) {
                                return object1;
                            }
                        }
                    label_16:
                    }
                    while(MagnifierNode.this.A == null);
                    this.label = 2;
                }
                while(MonotonicFrameClockKt.withFrameMillis(androidx.compose.foundation.MagnifierNode.onAttach.1.1.INSTANCE, this) != object1);
                return object1;

                @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.foundation.MagnifierNode.onAttach.1.1 extends Lambda implements l {
                    public static final androidx.compose.foundation.MagnifierNode.onAttach.1.1 INSTANCE;

                    static {
                        androidx.compose.foundation.MagnifierNode.onAttach.1.1.INSTANCE = new androidx.compose.foundation.MagnifierNode.onAttach.1.1();
                    }

                    public androidx.compose.foundation.MagnifierNode.onAttach.1.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).longValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(long v) {
                    }
                }

            }
        }, 3, null);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        n0 n00 = this.A;
        if(n00 != null) {
            ((q0)n00).dismiss();
        }
        this.A = null;
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.B.setValue(n0);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        O0.observeReads(this, new a() {
            {
                MagnifierNode.this = magnifierNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                MagnifierNode.this.d();
            }
        });
    }

    public final void setClippingEnabled(boolean z) {
        this.w = z;
    }

    public final void setCornerRadius-0680j_4(float f) {
        this.u = f;
    }

    public final void setElevation-0680j_4(float f) {
        this.v = f;
    }

    public final void setMagnifierCenter(l l0) {
        this.p = l0;
    }

    public final void setOnSizeChanged(l l0) {
        this.q = l0;
    }

    public final void setPlatformMagnifierFactory(p0 p00) {
        this.x = p00;
    }

    public final void setSize-EaSLcWc(long v) {
        this.t = v;
    }

    public final void setSourceCenter(l l0) {
        this.o = l0;
    }

    public final void setUseTextDefault(boolean z) {
        this.s = z;
    }

    public final void setZoom(float f) {
        this.r = f;
    }

    public final void update-5F03MCQ(l l0, l l1, float f, boolean z, long v, float f1, float f2, boolean z1, l l2, p0 p00) {
        float f3 = this.r;
        long v1 = this.t;
        float f4 = this.u;
        boolean z2 = this.s;
        float f5 = this.v;
        boolean z3 = this.w;
        p0 p01 = this.x;
        View view0 = this.y;
        e e0 = this.z;
        this.o = l0;
        this.p = l1;
        this.r = f;
        this.s = z;
        this.t = v;
        this.u = f1;
        this.v = f2;
        this.w = z1;
        this.q = l2;
        this.x = p00;
        View view1 = androidx.compose.ui.node.l.requireView(this);
        e e1 = androidx.compose.ui.node.k.requireDensity(this);
        if(this.A != null && (!Z.equalsIncludingNaN(f, f3) && !p00.getCanUpdateZoom() || !q.equals-impl0(v, v1) || !j.equals-impl0(f1, f4) || !j.equals-impl0(f2, f5) || z != z2 || z1 != z3 || !kotlin.jvm.internal.A.areEqual(p00, p01) || !kotlin.jvm.internal.A.areEqual(view1, view0) || !kotlin.jvm.internal.A.areEqual(e1, e0))) {
            this.c();
        }
        this.d();
    }
}

