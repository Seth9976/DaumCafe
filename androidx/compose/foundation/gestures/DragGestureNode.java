package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.m;
import g0.J;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.k;

public abstract class DragGestureNode extends m implements c1, h {
    public static final int $stable = 8;
    public Orientation q;
    public l r;
    public boolean s;
    public o t;
    public k u;
    public b v;
    public boolean w;
    public T x;

    public DragGestureNode(l l0, boolean z, o o0, Orientation orientation0) {
        super();
        this.q = orientation0;
        this.r = l0;
        this.s = z;
        this.t = o0;
        new l() {
            {
                DragGestureNode.this = dragGestureNode0;
                super(1);
            }

            public final Boolean invoke(y y0) {
                return (Boolean)DragGestureNode.this.r.invoke(y0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((y)object0));
            }
        };
    }

    public static final Object access$processDragCancel(DragGestureNode dragGestureNode0, d d0) {
        DragGestureNode.processDragCancel.1 dragGestureNode$processDragCancel$10;
        dragGestureNode0.getClass();
        if(d0 instanceof DragGestureNode.processDragCancel.1) {
            dragGestureNode$processDragCancel$10 = (DragGestureNode.processDragCancel.1)d0;
            int v = dragGestureNode$processDragCancel$10.label;
            if((v & 0x80000000) == 0) {
                dragGestureNode$processDragCancel$10 = new DragGestureNode.processDragCancel.1(dragGestureNode0, d0);
            }
            else {
                dragGestureNode$processDragCancel$10.label = v ^ 0x80000000;
            }
        }
        else {
            dragGestureNode$processDragCancel$10 = new DragGestureNode.processDragCancel.1(dragGestureNode0, d0);
        }
        Object object0 = dragGestureNode$processDragCancel$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureNode$processDragCancel$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = dragGestureNode0.v;
                if(b0 != null) {
                    o o0 = dragGestureNode0.t;
                    if(o0 != null) {
                        androidx.compose.foundation.interaction.a a0 = new androidx.compose.foundation.interaction.a(b0);
                        dragGestureNode$processDragCancel$10.L$0 = dragGestureNode0;
                        dragGestureNode$processDragCancel$10.label = 1;
                        if(o0.emit(a0, dragGestureNode$processDragCancel$10) == object1) {
                            return object1;
                        }
                    }
                    dragGestureNode0.v = null;
                }
                break;
            }
            case 1: {
                dragGestureNode0 = (DragGestureNode)dragGestureNode$processDragCancel$10.L$0;
                r.throwOnFailure(object0);
                dragGestureNode0.v = null;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        dragGestureNode0.onDragStopped-TH1AsA0(J.Companion.getZero-9UxMQ8M());
        return L.INSTANCE;
    }

    public static final Object access$processDragStart(DragGestureNode dragGestureNode0, t t0, d d0) {
        b b1;
        DragGestureNode.processDragStart.1 dragGestureNode$processDragStart$10;
        dragGestureNode0.getClass();
        if(d0 instanceof DragGestureNode.processDragStart.1) {
            dragGestureNode$processDragStart$10 = (DragGestureNode.processDragStart.1)d0;
            int v = dragGestureNode$processDragStart$10.label;
            if((v & 0x80000000) == 0) {
                dragGestureNode$processDragStart$10 = new DragGestureNode.processDragStart.1(dragGestureNode0, d0);
            }
            else {
                dragGestureNode$processDragStart$10.label = v ^ 0x80000000;
            }
        }
        else {
            dragGestureNode$processDragStart$10 = new DragGestureNode.processDragStart.1(dragGestureNode0, d0);
        }
        Object object0 = dragGestureNode$processDragStart$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureNode$processDragStart$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = dragGestureNode0.v;
                if(b0 != null) {
                    o o0 = dragGestureNode0.t;
                    if(o0 != null) {
                        androidx.compose.foundation.interaction.a a0 = new androidx.compose.foundation.interaction.a(b0);
                        dragGestureNode$processDragStart$10.L$0 = dragGestureNode0;
                        dragGestureNode$processDragStart$10.L$1 = t0;
                        dragGestureNode$processDragStart$10.label = 1;
                        if(o0.emit(a0, dragGestureNode$processDragStart$10) == object1) {
                            return object1;
                        }
                    }
                }
                goto label_28;
            }
            case 1: {
                t0 = (t)dragGestureNode$processDragStart$10.L$1;
                dragGestureNode0 = (DragGestureNode)dragGestureNode$processDragStart$10.L$0;
                r.throwOnFailure(object0);
            label_28:
                b1 = new b();
                o o1 = dragGestureNode0.t;
                if(o1 != null) {
                    dragGestureNode$processDragStart$10.L$0 = dragGestureNode0;
                    dragGestureNode$processDragStart$10.L$1 = t0;
                    dragGestureNode$processDragStart$10.L$2 = b1;
                    dragGestureNode$processDragStart$10.label = 2;
                    if(o1.emit(b1, dragGestureNode$processDragStart$10) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                b b2 = (b)dragGestureNode$processDragStart$10.L$2;
                t0 = (t)dragGestureNode$processDragStart$10.L$1;
                DragGestureNode dragGestureNode1 = (DragGestureNode)dragGestureNode$processDragStart$10.L$0;
                r.throwOnFailure(object0);
                b1 = b2;
                dragGestureNode0 = dragGestureNode1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        dragGestureNode0.v = b1;
        dragGestureNode0.onDragStarted-k-4lQ0M(t0.getStartPoint-F1C5BW0());
        return L.INSTANCE;
    }

    public static final Object access$processDragStop(DragGestureNode dragGestureNode0, u u0, d d0) {
        DragGestureNode.processDragStop.1 dragGestureNode$processDragStop$10;
        dragGestureNode0.getClass();
        if(d0 instanceof DragGestureNode.processDragStop.1) {
            dragGestureNode$processDragStop$10 = (DragGestureNode.processDragStop.1)d0;
            int v = dragGestureNode$processDragStop$10.label;
            if((v & 0x80000000) == 0) {
                dragGestureNode$processDragStop$10 = new DragGestureNode.processDragStop.1(dragGestureNode0, d0);
            }
            else {
                dragGestureNode$processDragStop$10.label = v ^ 0x80000000;
            }
        }
        else {
            dragGestureNode$processDragStop$10 = new DragGestureNode.processDragStop.1(dragGestureNode0, d0);
        }
        Object object0 = dragGestureNode$processDragStop$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureNode$processDragStop$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = dragGestureNode0.v;
                if(b0 != null) {
                    o o0 = dragGestureNode0.t;
                    if(o0 != null) {
                        c c0 = new c(b0);
                        dragGestureNode$processDragStop$10.L$0 = dragGestureNode0;
                        dragGestureNode$processDragStop$10.L$1 = u0;
                        dragGestureNode$processDragStop$10.label = 1;
                        if(o0.emit(c0, dragGestureNode$processDragStop$10) == object1) {
                            return object1;
                        }
                    }
                    dragGestureNode0.v = null;
                }
                break;
            }
            case 1: {
                u0 = (u)dragGestureNode$processDragStop$10.L$1;
                dragGestureNode0 = (DragGestureNode)dragGestureNode$processDragStop$10.L$0;
                r.throwOnFailure(object0);
                dragGestureNode0.v = null;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        dragGestureNode0.onDragStopped-TH1AsA0(u0.getVelocity-9UxMQ8M());
        return L.INSTANCE;
    }

    public static final void access$startListeningForEvents(DragGestureNode dragGestureNode0) {
        dragGestureNode0.w = true;
        kotlinx.coroutines.l.launch$default(dragGestureNode0.getCoroutineScope(), null, null, new DragGestureNode.startListeningForEvents.1(dragGestureNode0, null), 3, null);
    }

    public final void disposeInteractionSource() {
        b b0 = this.v;
        if(b0 != null) {
            o o0 = this.t;
            if(o0 != null) {
                o0.tryEmit(new androidx.compose.foundation.interaction.a(b0));
            }
            this.v = null;
        }
    }

    public abstract Object drag(p arg1, d arg2);

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        T t0 = this.x;
        if(t0 != null) {
            ((SuspendingPointerInputModifierNodeImpl)t0).onCancelPointerInput();
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.w = false;
        this.disposeInteractionSource();
    }

    public abstract void onDragStarted-k-4lQ0M(long arg1);

    public abstract void onDragStopped-TH1AsA0(long arg1);

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        if(this.s && this.x == null) {
            this.x = (T)this.b(Q.SuspendingPointerInputModifierNode(new DragGestureNode.initializePointerInputNode.1(this, null)));
        }
        T t0 = this.x;
        if(t0 != null) {
            ((SuspendingPointerInputModifierNodeImpl)t0).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }

    public abstract boolean startDragImmediately();

    public final void update(l l0, boolean z, o o0, Orientation orientation0, boolean z1) {
        this.r = l0;
        boolean z2 = true;
        if(this.s != z) {
            this.s = z;
            if(!z) {
                this.disposeInteractionSource();
                T t0 = this.x;
                if(t0 != null) {
                    this.c(t0);
                }
                this.x = null;
            }
            z1 = true;
        }
        if(!A.areEqual(this.t, o0)) {
            this.disposeInteractionSource();
            this.t = o0;
        }
        if(this.q == orientation0) {
            z2 = z1;
        }
        else {
            this.q = orientation0;
        }
        if(z2) {
            T t1 = this.x;
            if(t1 != null) {
                ((SuspendingPointerInputModifierNodeImpl)t1).resetPointerInputHandler();
            }
        }
    }

    public static void update$default(DragGestureNode dragGestureNode0, l l0, boolean z, o o0, Orientation orientation0, boolean z1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if((v & 1) != 0) {
            l0 = dragGestureNode0.r;
        }
        if((v & 2) != 0) {
            z = dragGestureNode0.s;
        }
        if((v & 4) != 0) {
            o0 = dragGestureNode0.t;
        }
        if((v & 8) != 0) {
            orientation0 = dragGestureNode0.q;
        }
        if((v & 16) != 0) {
            z1 = false;
        }
        dragGestureNode0.update(l0, z, o0, orientation0, z1);
    }
}

