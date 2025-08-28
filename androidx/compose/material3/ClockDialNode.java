package androidx.compose.material3;

import U7.p;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import g0.B;
import g0.u;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class ClockDialNode extends m implements F, c1, h {
    public static final int $stable = 8;
    public AnalogTimePickerState q;
    public boolean r;
    public int s;
    public float t;
    public float u;
    public long v;
    public final T w;
    public final T x;

    public ClockDialNode(AnalogTimePickerState analogTimePickerState0, boolean z, int v, s s0) {
        super();
        this.q = analogTimePickerState0;
        this.r = z;
        this.s = v;
        this.v = u.Companion.getZero-nOcc-ac();
        this.w = (T)this.b(Q.SuspendingPointerInputModifierNode(new ClockDialNode.pointerInputTapNode.1(this, null)));
        this.x = (T)this.b(Q.SuspendingPointerInputModifierNode(new ClockDialNode.pointerInputDragNode.1(this, null)));
    }

    public static final boolean access$getAutoSwitchToMinute$p(ClockDialNode clockDialNode0) {
        return clockDialNode0.r;
    }

    public static final long access$getCenter$p(ClockDialNode clockDialNode0) {
        return clockDialNode0.v;
    }

    public static final float access$getMaxDist(ClockDialNode clockDialNode0) {
        clockDialNode0.getClass();
        return k.requireDensity(clockDialNode0).toPx-0680j_4(TimePickerKt.access$getMaxDistance$p());
    }

    public static final float access$getOffsetX$p(ClockDialNode clockDialNode0) {
        return clockDialNode0.t;
    }

    public static final float access$getOffsetY$p(ClockDialNode clockDialNode0) {
        return clockDialNode0.u;
    }

    public static final AnalogTimePickerState access$getState$p(ClockDialNode clockDialNode0) {
        return clockDialNode0.q;
    }

    public static final void access$setOffsetX$p(ClockDialNode clockDialNode0, float f) {
        clockDialNode0.t = f;
    }

    public static final void access$setOffsetY$p(ClockDialNode clockDialNode0, float f) {
        clockDialNode0.u = f;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        ((SuspendingPointerInputModifierNodeImpl)this.w).onCancelPointerInput();
        ((SuspendingPointerInputModifierNodeImpl)this.x).onCancelPointerInput();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        F.super.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        ((SuspendingPointerInputModifierNodeImpl)this.w).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
        ((SuspendingPointerInputModifierNodeImpl)this.x).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        this.v = B.getCenter-ozmzZPI(v);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }

    public final void updateNode-e8ubxrI(AnalogTimePickerState analogTimePickerState0, boolean z, int v) {
        this.q = analogTimePickerState0;
        this.r = z;
        if(!K2.equals-impl0(this.s, v)) {
            this.s = v;
            l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                final AnalogTimePickerState $state;
                int label;

                {
                    this.$state = analogTimePickerState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.ClockDialNode.updateNode.1(this.$state, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.ClockDialNode.updateNode.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return this.$state.animateToCurrent(this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }, 3, null);
        }
    }
}

