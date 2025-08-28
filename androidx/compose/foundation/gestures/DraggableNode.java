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
import kotlin.r;
import kotlinx.coroutines.V;

public final class DraggableNode extends DragGestureNode {
    public static final int $stable = 8;
    public boolean A;
    public q B;
    public q C;
    public boolean D;
    public D y;
    public Orientation z;

    public DraggableNode(D d0, l l0, Orientation orientation0, boolean z, o o0, boolean z1, q q0, q q1, boolean z2) {
        super(l0, z, o0, orientation0);
        this.y = d0;
        this.z = orientation0;
        this.A = z1;
        this.B = q0;
        this.C = q1;
        this.D = z2;
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-AH228Gc(DraggableNode draggableNode0, long v) {
        return draggableNode0.D ? J.times-adjELrA(v, -1.0f) : J.times-adjELrA(v, 1.0f);
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-MK-Hz9U(DraggableNode draggableNode0, long v) {
        return draggableNode0.D ? i.times-tuRUvjQ(v, -1.0f) : i.times-tuRUvjQ(v, 1.0f);
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(p p0, d d0) {
        D d1 = this.y;
        androidx.compose.foundation.gestures.DraggableNode.drag.2 draggableNode$drag$20 = new p(this, null) {
            final p $forEachDelta;
            private Object L$0;
            int label;

            {
                this.$forEachDelta = p0;
                DraggableNode.this = draggableNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.DraggableNode.drag.2(this.$forEachDelta, DraggableNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(w w0, d d0) {
                return ((androidx.compose.foundation.gestures.DraggableNode.drag.2)this.create(w0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((w)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.DraggableNode.drag.2.1 draggableNode$drag$2$10 = new l(DraggableNode.this) {
                            final w $$this$drag;

                            {
                                this.$$this$drag = w0;
                                DraggableNode.this = draggableNode0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((s)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(s s0) {
                                float f = DraggableKt.access$toFloat-3MmeM6k(DraggableNode.access$reverseIfNeeded-MK-Hz9U(DraggableNode.this, s0.getDelta-F1C5BW0()), DraggableNode.this.z);
                                this.$$this$drag.dragBy(f);
                            }
                        };
                        this.label = 1;
                        return this.$forEachDelta.invoke(draggableNode$drag$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        Object object0 = d1.drag(MutatePriority.UserInput, draggableNode$drag$20, d0);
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
        if(this.isAttached() && !A.areEqual(this.B, DraggableKt.a)) {
            kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v, null) {
                final long $startedPosition;
                private Object L$0;
                int label;

                {
                    DraggableNode.this = draggableNode0;
                    this.$startedPosition = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.gestures.DraggableNode.onDragStarted.1(DraggableNode.this, this.$startedPosition, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.gestures.DraggableNode.onDragStarted.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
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
                            return DraggableNode.this.B.invoke(v0, i0, this) == object1 ? object1 : L.INSTANCE;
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
        if(this.isAttached() && !A.areEqual(this.C, DraggableKt.b)) {
            kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v, null) {
                final long $velocity;
                private Object L$0;
                int label;

                {
                    DraggableNode.this = draggableNode0;
                    this.$velocity = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.gestures.DraggableNode.onDragStopped.1(DraggableNode.this, this.$velocity, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.gestures.DraggableNode.onDragStopped.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            V v0 = (V)this.L$0;
                            Float float0 = O7.a.boxFloat(DraggableKt.access$toFloat-sF-c-tU(DraggableNode.access$reverseIfNeeded-AH228Gc(DraggableNode.this, this.$velocity), DraggableNode.this.z));
                            this.label = 1;
                            return DraggableNode.this.C.invoke(v0, float0, this) == object1 ? object1 : L.INSTANCE;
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
        return this.A;
    }

    public final void update(D d0, l l0, Orientation orientation0, boolean z, o o0, boolean z1, q q0, q q1, boolean z2) {
        boolean z4;
        boolean z3;
        if(A.areEqual(this.y, d0)) {
            z3 = false;
        }
        else {
            this.y = d0;
            z3 = true;
        }
        if(this.z != orientation0) {
            this.z = orientation0;
            z3 = true;
        }
        if(this.D == z2) {
            z4 = z3;
        }
        else {
            this.D = z2;
            z4 = true;
        }
        this.B = q0;
        this.C = q1;
        this.A = z1;
        this.update(l0, z, o0, orientation0, z4);
    }
}

