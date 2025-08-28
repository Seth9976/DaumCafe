package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.interaction.o;
import g0.J;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;

public final class Draggable2DNode extends DragGestureNode {
    public static final int $stable = 8;
    public boolean A;
    public q B;
    public l C;
    public q D;
    public l E;
    public z y;
    public boolean z;

    public Draggable2DNode(z z0, l l0, boolean z1, o o0, boolean z2, boolean z3, q q0, l l1, q q1, l l2) {
        super(l0, z1, o0, null);
        this.y = z0;
        this.z = z2;
        this.A = z3;
        this.B = q0;
        this.C = l1;
        this.D = q1;
        this.E = l2;
    }

    public Draggable2DNode(z z0, l l0, boolean z1, o o0, boolean z2, boolean z3, q q0, l l1, q q1, l l2, int v, s s0) {
        this(z0, l0, z1, o0, z2, z3, ((v & 0x40) == 0 ? q0 : Draggable2DKt.a), ((v & 0x80) == 0 ? l1 : Draggable2DKt.b), ((v & 0x100) == 0 ? q1 : Draggable2DKt.c), ((v & 0x200) == 0 ? l2 : Draggable2DKt.d));
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-AH228Gc(Draggable2DNode draggable2DNode0, long v) {
        return draggable2DNode0.A ? J.times-adjELrA(v, -1.0f) : J.times-adjELrA(v, 1.0f);
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-MK-Hz9U(Draggable2DNode draggable2DNode0, long v) {
        return draggable2DNode0.A ? i.times-tuRUvjQ(v, -1.0f) : i.times-tuRUvjQ(v, 1.0f);
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(p p0, d d0) {
        z z0 = this.y;
        androidx.compose.foundation.gestures.Draggable2DNode.drag.2 draggable2DNode$drag$20 = new p(this, null) {
            final p $forEachDelta;
            private Object L$0;
            int label;

            {
                this.$forEachDelta = p0;
                Draggable2DNode.this = draggable2DNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.Draggable2DNode.drag.2(this.$forEachDelta, Draggable2DNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(androidx.compose.foundation.gestures.q q0, d d0) {
                return ((androidx.compose.foundation.gestures.Draggable2DNode.drag.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.foundation.gestures.q)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.Draggable2DNode.drag.2.1 draggable2DNode$drag$2$10 = new l(Draggable2DNode.this) {
                            final androidx.compose.foundation.gestures.q $$this$drag;

                            {
                                this.$$this$drag = q0;
                                Draggable2DNode.this = draggable2DNode0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.foundation.gestures.s)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.gestures.s s0) {
                                long v = Draggable2DNode.access$reverseIfNeeded-MK-Hz9U(Draggable2DNode.this, s0.getDelta-F1C5BW0());
                                ((m)this.$$this$drag).dragBy-k-4lQ0M(v);
                            }
                        };
                        this.label = 1;
                        return this.$forEachDelta.invoke(draggable2DNode$drag$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        };
        Object object0 = ((DefaultDraggable2DState)z0).drag(MutatePriority.UserInput, draggable2DNode$drag$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStarted-k-4lQ0M(long v) {
        this.C.invoke(i.box-impl(v));
        if(this.isAttached() && this.B != Draggable2DKt.a) {
            kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v, null) {
                final long $startedPosition;
                private Object L$0;
                int label;

                {
                    Draggable2DNode.this = draggable2DNode0;
                    this.$startedPosition = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.gestures.Draggable2DNode.onDragStarted.1(Draggable2DNode.this, this.$startedPosition, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.gestures.Draggable2DNode.onDragStarted.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            V v0 = (V)this.L$0;
                            i i0 = i.box-impl(this.$startedPosition);
                            this.label = 1;
                            return Draggable2DNode.this.B.invoke(v0, i0, this) == object1 ? object1 : L.INSTANCE;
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

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStopped-TH1AsA0(long v) {
        this.E.invoke(J.box-impl(v));
        if(this.isAttached() && this.D != Draggable2DKt.c) {
            kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v, null) {
                final long $velocity;
                private Object L$0;
                int label;

                {
                    Draggable2DNode.this = draggable2DNode0;
                    this.$velocity = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.gestures.Draggable2DNode.onDragStopped.1(Draggable2DNode.this, this.$velocity, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.gestures.Draggable2DNode.onDragStopped.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            V v0 = (V)this.L$0;
                            J j0 = J.box-impl(Draggable2DNode.access$reverseIfNeeded-AH228Gc(Draggable2DNode.this, this.$velocity));
                            this.label = 1;
                            return Draggable2DNode.this.D.invoke(v0, j0, this) == object1 ? object1 : L.INSTANCE;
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

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.z;
    }

    public final void update(z z0, l l0, boolean z1, o o0, boolean z2, boolean z3, q q0, q q1, l l1, l l2) {
        boolean z4;
        if(A.areEqual(this.y, z0)) {
            z4 = false;
        }
        else {
            this.y = z0;
            z4 = true;
        }
        if(this.A != z3) {
            this.A = z3;
            z4 = true;
        }
        this.B = q0;
        this.D = q1;
        this.C = l1;
        this.E = l2;
        this.z = z2;
        this.update(l0, z1, o0, null, z4);
    }

    public static void update$default(Draggable2DNode draggable2DNode0, z z0, l l0, boolean z1, o o0, boolean z2, boolean z3, q q0, q q1, l l1, l l2, int v, Object object0) {
        draggable2DNode0.update(z0, l0, z1, o0, z2, z3, ((v & 0x40) == 0 ? q0 : draggable2DNode0.B), ((v & 0x80) == 0 ? q1 : draggable2DNode0.D), ((v & 0x100) == 0 ? l1 : draggable2DNode0.C), ((v & 0x200) == 0 ? l2 : draggable2DNode0.E));
    }
}

