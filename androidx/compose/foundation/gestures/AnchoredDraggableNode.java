package androidx.compose.foundation.gestures;

import O.i;
import O.j;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.l0;
import androidx.compose.ui.input.nestedscroll.e;
import androidx.compose.ui.node.k;
import androidx.compose.ui.unit.LayoutDirection;
import g0.J;
import g0.K;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;

public final class AnchoredDraggableNode extends DragGestureNode {
    public Boolean A;
    public l0 B;
    public boolean C;
    public AnchoredDraggableState y;
    public Orientation z;

    public AnchoredDraggableNode(AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, Boolean boolean0, o o0, l0 l00, boolean z1) {
        super(AnchoredDraggableKt.a, z, o0, orientation0);
        this.y = anchoredDraggableState0;
        this.z = orientation0;
        this.A = boolean0;
        this.B = l00;
        this.C = z1;
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-AH228Gc(AnchoredDraggableNode anchoredDraggableNode0, long v) {
        return anchoredDraggableNode0.e() ? J.times-adjELrA(v, -1.0f) : J.times-adjELrA(v, 1.0f);
    }

    // 去混淆评级： 低(20)
    public static final long access$reverseIfNeeded-MK-Hz9U(AnchoredDraggableNode anchoredDraggableNode0, long v) {
        return anchoredDraggableNode0.e() ? i.times-tuRUvjQ(v, -1.0f) : i.times-tuRUvjQ(v, 1.0f);
    }

    public static final float access$toFloat-TH1AsA0(AnchoredDraggableNode anchoredDraggableNode0, long v) {
        return anchoredDraggableNode0.z == Orientation.Vertical ? J.getY-impl(v) : J.getX-impl(v);
    }

    public static final float access$toFloat-k-4lQ0M(AnchoredDraggableNode anchoredDraggableNode0, long v) {
        return anchoredDraggableNode0.z == Orientation.Vertical ? i.getY-impl(v) : i.getX-impl(v);
    }

    public static final long access$toOffset-tuRUvjQ(AnchoredDraggableNode anchoredDraggableNode0, float f) {
        float f1 = anchoredDraggableNode0.z == Orientation.Horizontal ? f : 0.0f;
        if(anchoredDraggableNode0.z != Orientation.Vertical) {
            f = 0.0f;
        }
        return j.Offset(f1, f);
    }

    public static final long access$toVelocity-adjELrA(AnchoredDraggableNode anchoredDraggableNode0, float f) {
        float f1 = anchoredDraggableNode0.z == Orientation.Horizontal ? f : 0.0f;
        if(anchoredDraggableNode0.z != Orientation.Vertical) {
            f = 0.0f;
        }
        return K.Velocity(f1, f);
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(p p0, d d0) {
        Object object0 = AnchoredDraggableState.anchoredDrag$default(this.y, null, new q(this, null) {
            final p $forEachDelta;
            private Object L$0;
            int label;

            {
                this.$forEachDelta = p0;
                AnchoredDraggableNode.this = anchoredDraggableNode0;
                super(3, d0);
            }

            public final Object invoke(a a0, A a1, d d0) {
                androidx.compose.foundation.gestures.AnchoredDraggableNode.drag.2 anchoredDraggableNode$drag$20 = new androidx.compose.foundation.gestures.AnchoredDraggableNode.drag.2(this.$forEachDelta, AnchoredDraggableNode.this, d0);
                anchoredDraggableNode$drag$20.L$0 = a0;
                return anchoredDraggableNode$drag$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((a)object0), ((A)object1), ((d)object2));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.AnchoredDraggableNode.drag.2.1 anchoredDraggableNode$drag$2$10 = new l(((a)this.L$0)) {
                            final a $$this$anchoredDrag;

                            {
                                AnchoredDraggableNode.this = anchoredDraggableNode0;
                                this.$$this$anchoredDrag = a0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((s)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(s s0) {
                                if(AnchoredDraggableNode.this.B == null) {
                                    long v = AnchoredDraggableNode.access$reverseIfNeeded-MK-Hz9U(AnchoredDraggableNode.this, s0.getDelta-F1C5BW0());
                                    float f = AnchoredDraggableNode.this.y.newOffsetForDelta$foundation_release(AnchoredDraggableNode.access$toFloat-k-4lQ0M(AnchoredDraggableNode.this, v));
                                    a.dragTo$default(this.$$this$anchoredDrag, f, 0.0f, 2, null);
                                    return;
                                }
                                l0 l00 = AnchoredDraggableNode.this.B;
                                kotlin.jvm.internal.A.checkNotNull(l00);
                                l00.applyToScroll-Rhakbz0(AnchoredDraggableNode.access$reverseIfNeeded-MK-Hz9U(AnchoredDraggableNode.this, s0.getDelta-F1C5BW0()), e.Companion.getUserInput-WNlRxjI(), new l(this.$$this$anchoredDrag) {
                                    final a $$this$anchoredDrag;

                                    {
                                        AnchoredDraggableNode.this = anchoredDraggableNode0;
                                        this.$$this$anchoredDrag = a0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        return i.box-impl(this.invoke-MK-Hz9U(((i)object0).unbox-impl()));
                                    }

                                    public final long invoke-MK-Hz9U(long v) {
                                        float f = AnchoredDraggableNode.access$toFloat-k-4lQ0M(AnchoredDraggableNode.this, v);
                                        float f1 = AnchoredDraggableNode.this.y.newOffsetForDelta$foundation_release(f);
                                        float f2 = AnchoredDraggableNode.this.y.requireOffset();
                                        long v1 = AnchoredDraggableNode.access$toOffset-tuRUvjQ(AnchoredDraggableNode.this, f1 - f2);
                                        a.dragTo$default(this.$$this$anchoredDrag, f1, 0.0f, 2, null);
                                        return v1;
                                    }
                                });
                            }
                        };
                        this.label = 1;
                        return this.$forEachDelta.invoke(anchoredDraggableNode$drag$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final boolean e() {
        Boolean boolean0 = this.A;
        if(boolean0 == null) {
            return k.requireLayoutDirection(this) == LayoutDirection.Rtl && this.z == Orientation.Horizontal;
        }
        kotlin.jvm.internal.A.checkNotNull(boolean0);
        return boolean0.booleanValue();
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
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStopped-TH1AsA0(long v) {
        if(!this.isAttached()) {
            return;
        }
        kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v, null) {
            final long $velocity;
            Object L$0;
            int label;

            {
                AnchoredDraggableNode.this = anchoredDraggableNode0;
                this.$velocity = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.AnchoredDraggableNode.onDragStopped.1(AnchoredDraggableNode.this, this.$velocity, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.AnchoredDraggableNode.onDragStopped.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                AnchoredDraggableNode anchoredDraggableNode1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(AnchoredDraggableNode.this.B == null) {
                            AnchoredDraggableNode anchoredDraggableNode0 = AnchoredDraggableNode.this;
                            long v = AnchoredDraggableNode.access$reverseIfNeeded-AH228Gc(AnchoredDraggableNode.this, this.$velocity);
                            float f = AnchoredDraggableNode.access$toFloat-TH1AsA0(AnchoredDraggableNode.this, v);
                            this.L$0 = anchoredDraggableNode0;
                            this.label = 1;
                            Object object2 = anchoredDraggableNode0.y.settle(f, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            anchoredDraggableNode1 = anchoredDraggableNode0;
                            object0 = object2;
                            break;
                        }
                        l0 l00 = AnchoredDraggableNode.this.B;
                        kotlin.jvm.internal.A.checkNotNull(l00);
                        long v1 = AnchoredDraggableNode.access$reverseIfNeeded-AH228Gc(AnchoredDraggableNode.this, this.$velocity);
                        androidx.compose.foundation.gestures.AnchoredDraggableNode.onDragStopped.1.1 anchoredDraggableNode$onDragStopped$1$10 = new p(null) {
                            long J$0;
                            Object L$0;
                            int label;

                            {
                                AnchoredDraggableNode.this = anchoredDraggableNode0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.AnchoredDraggableNode.onDragStopped.1.1(AnchoredDraggableNode.this, d0);
                                d1.J$0 = ((J)object0).unbox-impl();
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke-sF-c-tU(((J)object0).unbox-impl(), ((d)object1));
                            }

                            public final Object invoke-sF-c-tU(long v, d d0) {
                                return ((androidx.compose.foundation.gestures.AnchoredDraggableNode.onDragStopped.1.1)this.create(J.box-impl(v), d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                long v1;
                                AnchoredDraggableNode anchoredDraggableNode1;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        long v = this.J$0;
                                        AnchoredDraggableNode anchoredDraggableNode0 = AnchoredDraggableNode.this;
                                        float f = AnchoredDraggableNode.access$toFloat-TH1AsA0(AnchoredDraggableNode.this, v);
                                        this.L$0 = anchoredDraggableNode0;
                                        this.J$0 = v;
                                        this.label = 1;
                                        Object object2 = anchoredDraggableNode0.y.settle(f, this);
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        anchoredDraggableNode1 = anchoredDraggableNode0;
                                        object0 = object2;
                                        v1 = v;
                                        break;
                                    }
                                    case 1: {
                                        v1 = this.J$0;
                                        anchoredDraggableNode1 = (AnchoredDraggableNode)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                long v2 = AnchoredDraggableNode.access$toVelocity-adjELrA(anchoredDraggableNode1, ((Number)object0).floatValue());
                                float f1 = AnchoredDraggableNode.this.y.requireOffset();
                                float f2 = ((F)AnchoredDraggableNode.this.y.getAnchors()).minAnchor();
                                if(f1 >= ((F)AnchoredDraggableNode.this.y.getAnchors()).maxAnchor() || f1 <= f2) {
                                    v1 = v2;
                                }
                                return J.box-impl(v1);
                            }
                        };
                        this.label = 2;
                        return l00.applyToFling-BMRW4eQ(v1, anchoredDraggableNode$onDragStopped$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        anchoredDraggableNode1 = (AnchoredDraggableNode)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                AnchoredDraggableNode.access$toVelocity-adjELrA(anchoredDraggableNode1, ((Number)object0).floatValue());
                return L.INSTANCE;
            }
        }, 3, null);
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
        return this.C;
    }

    public final void update(AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, Boolean boolean0, o o0, l0 l00, boolean z1) {
        boolean z3;
        boolean z2;
        if(kotlin.jvm.internal.A.areEqual(this.y, anchoredDraggableState0)) {
            z2 = false;
        }
        else {
            this.y = anchoredDraggableState0;
            z2 = true;
        }
        if(this.z != orientation0) {
            this.z = orientation0;
            z2 = true;
        }
        if(kotlin.jvm.internal.A.areEqual(this.A, boolean0)) {
            z3 = z2;
        }
        else {
            this.A = boolean0;
            z3 = true;
        }
        this.C = z1;
        this.B = l00;
        DragGestureNode.update$default(this, null, z, o0, orientation0, z3, 1, null);
    }
}

