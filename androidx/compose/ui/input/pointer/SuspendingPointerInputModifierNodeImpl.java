package androidx.compose.ui.input.pointer;

import O.r;
import O7.f;
import U7.l;
import U7.p;
import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.v;
import g0.A;
import g0.e;
import g0.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.h;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;

public final class SuspendingPointerInputModifierNodeImpl extends v implements H, T, e {
    public static final int $stable;
    public Object o;
    public Object p;
    public Object[] q;
    public p r;
    public N0 s;
    public m t;
    public final androidx.compose.runtime.collection.e u;
    public final androidx.compose.runtime.collection.e v;
    public m w;
    public long x;
    public boolean y;

    public SuspendingPointerInputModifierNodeImpl(Object object0, Object object1, Object[] arr_object, p p0) {
        super();
        this.o = object0;
        this.p = object1;
        this.q = arr_object;
        this.r = p0;
        this.t = Q.a;
        this.u = new androidx.compose.runtime.collection.e(new SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine[16], 0);
        this.v = new androidx.compose.runtime.collection.e(new SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine[16], 0);
        this.x = A.Companion.getZero-YbymL2g();
    }

    public SuspendingPointerInputModifierNodeImpl(Object object0, Object object1, Object[] arr_object, p p0, int v, s s0) {
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        if((v & 4) != 0) {
            arr_object = null;
        }
        this(object0, object1, arr_object, p0);
    }

    public static final long access$getBoundsSize$p(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl0) {
        return suspendingPointerInputModifierNodeImpl0.x;
    }

    public static final m access$getCurrentEvent$p(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl0) {
        return suspendingPointerInputModifierNodeImpl0.t;
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public Object awaitPointerEventScope(p p0, d d0) {
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0 = new SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine(this, s0);
        androidx.compose.runtime.collection.e e0 = this.u;
        __monitor_enter(e0);
        try {
            this.u.add(suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0);
            h.createCoroutine(p0, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0).resumeWith(L.INSTANCE);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        s0.invokeOnCancellation(new l() {
            final SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine $handlerCoroutine;

            {
                this.$handlerCoroutine = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$handlerCoroutine.cancel(throwable0);
            }
        });
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public final void b(m m0, PointerEventPass pointerEventPass0) {
        androidx.compose.runtime.collection.e e0 = this.u;
        __monitor_enter(e0);
        try {
            this.v.addAll(this.v.getSize(), this.u);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        try {
            switch(U.$EnumSwitchMapping$0[pointerEventPass0.ordinal()]) {
                case 1: 
                case 2: {
                    androidx.compose.runtime.collection.e e1 = this.v;
                    int v = e1.getSize();
                    if(v > 0) {
                        Object[] arr_object = e1.getContent();
                        int v1 = 0;
                        do {
                            ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)arr_object[v1]).offerPointerEvent(m0, pointerEventPass0);
                            ++v1;
                        }
                        while(v1 < v);
                    }
                    goto label_31;
                }
                case 3: {
                    androidx.compose.runtime.collection.e e2 = this.v;
                    int v2 = e2.getSize();
                    if(v2 > 0) {
                        int v3 = v2 - 1;
                        Object[] arr_object1 = e2.getContent();
                        do {
                            ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)arr_object1[v3]).offerPointerEvent(m0, pointerEventPass0);
                            --v3;
                        }
                        while(v3 >= 0);
                    }
                    goto label_31;
                }
                default: {
                    goto label_31;
                }
            }
        }
        catch(Throwable throwable1) {
        }
        this.v.clear();
        throw throwable1;
    label_31:
        this.v.clear();
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float getDensity() {
        return k.requireLayoutNode(this).getDensity().getDensity();
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public long getExtendedTouchPadding-NH-jbRc() {
        long v = this.toSize-XkaWNTQ(this.getViewConfiguration().getMinimumTouchTargetSize-MYxV2XQ());
        long v1 = this.getSize-YbymL2g();
        return O.s.Size(Math.max(0.0f, r.getWidth-impl(v) - ((float)A.getWidth-impl(v1))) / 2.0f, Math.max(0.0f, r.getHeight-impl(v) - ((float)A.getHeight-impl(v1))) / 2.0f);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float getFontScale() {
        return k.requireLayoutNode(this).getDensity().getFontScale();
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public boolean getInterceptOutOfBoundsChildEvents() {
        return this.y;
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public p getPointerInputHandler() {
        return this.r;
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public long getSize-YbymL2g() {
        return this.x;
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public F1 getViewConfiguration() {
        return k.requireLayoutNode(this).getViewConfiguration();
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void onCancelPointerInput() {
        m m0 = this.w;
        if(m0 == null) {
            return;
        }
        List list0 = m0.getChanges();
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            if(((y)list0.get(v2)).getPressed()) {
                List list1 = m0.getChanges();
                ArrayList arrayList0 = new ArrayList(list1.size());
                int v3 = list1.size();
                for(int v1 = 0; v1 < v3; ++v1) {
                    y y0 = (y)list1.get(v1);
                    arrayList0.add(new y(y0.getId-J3iCeTQ(), y0.getUptimeMillis(), y0.getPosition-F1C5BW0(), false, y0.getPressure(), y0.getUptimeMillis(), y0.getPosition-F1C5BW0(), y0.getPressed(), y0.getPressed(), 0, 0L, 0x600, null));
                }
                m m1 = new m(arrayList0);
                this.t = m1;
                this.b(m1, PointerEventPass.Initial);
                this.b(m1, PointerEventPass.Main);
                this.b(m1, PointerEventPass.Final);
                this.w = null;
                return;
            }
        }
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void onDensityChange() {
        this.resetPointerInputHandler();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.resetPointerInputHandler();
        super.onDetach();
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void onPointerEvent-H0pRuoY(m m0, PointerEventPass pointerEventPass0, long v) {
        this.x = v;
        if(pointerEventPass0 == PointerEventPass.Initial) {
            this.t = m0;
        }
        if(this.s == null) {
            V v1 = this.getCoroutineScope();
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.onPointerEvent.1 suspendingPointerInputModifierNodeImpl$onPointerEvent$10 = new p(null) {
                int label;

                {
                    SuspendingPointerInputModifierNodeImpl.this = suspendingPointerInputModifierNodeImpl0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.onPointerEvent.1(SuspendingPointerInputModifierNodeImpl.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.onPointerEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            this.label = 1;
                            return SuspendingPointerInputModifierNodeImpl.this.getPointerInputHandler().invoke(SuspendingPointerInputModifierNodeImpl.this, this) == object1 ? object1 : L.INSTANCE;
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
            };
            this.s = kotlinx.coroutines.l.launch$default(v1, null, CoroutineStart.UNDISPATCHED, suspendingPointerInputModifierNodeImpl$onPointerEvent$10, 1, null);
        }
        this.b(m0, pointerEventPass0);
        List list0 = m0.getChanges();
        int v2 = list0.size();
        boolean z = false;
        for(int v3 = 0; true; ++v3) {
            if(v3 >= v2) {
                z = true;
                break;
            }
            if(!n.changedToUpIgnoreConsumed(((y)list0.get(v3)))) {
                break;
            }
        }
        if(z) {
            m0 = null;
        }
        this.w = m0;
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void onViewConfigurationChange() {
        this.resetPointerInputHandler();
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void resetPointerInputHandler() {
        N0 n00 = this.s;
        if(n00 != null) {
            n00.cancel(new PointerInputResetException());
            this.s = null;
        }
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public int roundToPx--R2X_6o(long v) {
        return e.super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public int roundToPx-0680j_4(float f) {
        return e.super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    public void setInterceptOutOfBoundsChildEvents(boolean z) {
        this.y = z;
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public void setPointerInputHandler(p p0) {
        this.resetPointerInputHandler();
        this.r = p0;
    }

    @Override  // androidx.compose.ui.input.pointer.T
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float toDp-u2uoSUM(float f) {
        return e.super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float toDp-u2uoSUM(int v) {
        return e.super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public long toDpSize-k-rfVVM(long v) {
        return e.super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float toPx--R2X_6o(long v) {
        return e.super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public float toPx-0680j_4(float f) {
        return e.super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public O.l toRect(o o0) {
        return e.super.toRect(o0);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public long toSize-XkaWNTQ(long v) {
        return e.super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public long toSp-kPz2Gy4(float f) {
        return e.super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H, g0.e
    public long toSp-kPz2Gy4(int v) {
        return e.super.toSp-kPz2Gy4(v);
    }

    public final void update$ui_release(Object object0, Object object1, Object[] arr_object, p p0) {
        int v = 1;
        int v1 = !kotlin.jvm.internal.A.areEqual(this.o, object0);
        this.o = object0;
        if(!kotlin.jvm.internal.A.areEqual(this.p, object1)) {
            v1 = 1;
        }
        this.p = object1;
        Object[] arr_object1 = this.q;
        if(arr_object1 != null && arr_object == null) {
            v1 = 1;
        }
        if(arr_object1 == null && arr_object != null) {
            v1 = 1;
        }
        if(arr_object1 == null || arr_object == null || Arrays.equals(arr_object, arr_object1)) {
            v = v1;
        }
        this.q = arr_object;
        if(v != 0) {
            this.resetPointerInputHandler();
        }
        this.r = p0;
    }
}

