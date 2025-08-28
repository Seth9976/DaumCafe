package androidx.compose.foundation.gestures;

import O.i;
import O7.d;
import U.e;
import U.f;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.Z0;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.F1;
import g0.K;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;

@d(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1", f = "Draggable.kt", i = {}, l = {0x20C}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class DragGestureNode.initializePointerInputNode.1 extends SuspendLambda implements p {
    private Object L$0;
    int label;

    public DragGestureNode.initializePointerInputNode.1(DragGestureNode dragGestureNode0, kotlin.coroutines.d d0) {
        DragGestureNode.this = dragGestureNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DragGestureNode.initializePointerInputNode.1(DragGestureNode.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((DragGestureNode.initializePointerInputNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                H h0 = (H)this.L$0;
                e e0 = new e();
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.onDragStart.1 dragGestureNode$initializePointerInputNode$1$onDragStart$10 = new q(e0) {
                    final e $velocityTracker;

                    {
                        DragGestureNode.this = dragGestureNode0;
                        this.$velocityTracker = e0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke-0AR0LA0(((y)object0), ((y)object1), ((i)object2).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-0AR0LA0(y y0, y y1, long v) {
                        if(((Boolean)DragGestureNode.this.r.invoke(y0)).booleanValue()) {
                            if(!DragGestureNode.this.w) {
                                if(DragGestureNode.this.u == null) {
                                    k k0 = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
                                    DragGestureNode.this.u = k0;
                                }
                                DragGestureNode.access$startListeningForEvents(DragGestureNode.this);
                            }
                            f.addPointerInputChange(this.$velocityTracker, y0);
                            long v1 = i.minus-MK-Hz9U(y1.getPosition-F1C5BW0(), v);
                            k k1 = DragGestureNode.this.u;
                            if(k1 != null) {
                                kotlinx.coroutines.channels.r.box-impl(k1.trySend-JP2dKIU(new t(v1, null)));
                            }
                        }
                    }
                };
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.onDragEnd.1 dragGestureNode$initializePointerInputNode$1$onDragEnd$10 = new l(DragGestureNode.this) {
                    final e $velocityTracker;

                    {
                        this.$velocityTracker = e0;
                        DragGestureNode.this = dragGestureNode0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((y)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(y y0) {
                        f.addPointerInputChange(this.$velocityTracker, y0);
                        Z0 z00 = CompositionLocalsKt.getLocalViewConfiguration();
                        float f = ((F1)androidx.compose.ui.node.i.currentValueOf(DragGestureNode.this, z00)).getMaximumFlingVelocity();
                        long v = this.$velocityTracker.calculateVelocity-AH228Gc(K.Velocity(f, f));
                        this.$velocityTracker.resetTracking();
                        k k0 = DragGestureNode.this.u;
                        if(k0 != null) {
                            kotlinx.coroutines.channels.r.box-impl(k0.trySend-JP2dKIU(new u(DraggableKt.access$toValidVelocity-TH1AsA0(v), null)));
                        }
                    }
                };
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.onDragCancel.1 dragGestureNode$initializePointerInputNode$1$onDragCancel$10 = new U7.a() {
                    {
                        DragGestureNode.this = dragGestureNode0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        k k0 = DragGestureNode.this.u;
                        if(k0 != null) {
                            kotlinx.coroutines.channels.r.box-impl(k0.trySend-JP2dKIU(androidx.compose.foundation.gestures.r.INSTANCE));
                        }
                    }
                };
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.shouldAwaitTouchSlop.1 dragGestureNode$initializePointerInputNode$1$shouldAwaitTouchSlop$10 = new U7.a() {
                    {
                        DragGestureNode.this = dragGestureNode0;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return Boolean.valueOf(!DragGestureNode.this.startDragImmediately());
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.onDrag.1 dragGestureNode$initializePointerInputNode$1$onDrag$10 = new p(DragGestureNode.this) {
                    final e $velocityTracker;

                    {
                        this.$velocityTracker = e0;
                        DragGestureNode.this = dragGestureNode0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-Uv8p0NA(y y0, long v) {
                        f.addPointerInputChange(this.$velocityTracker, y0);
                        k k0 = DragGestureNode.this.u;
                        if(k0 != null) {
                            kotlinx.coroutines.channels.r.box-impl(k0.trySend-JP2dKIU(new s(v, null)));
                        }
                    }
                };
                androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.1 dragGestureNode$initializePointerInputNode$1$10 = new p(h0, dragGestureNode$initializePointerInputNode$1$onDragStart$10, dragGestureNode$initializePointerInputNode$1$onDragEnd$10, dragGestureNode$initializePointerInputNode$1$onDragCancel$10, dragGestureNode$initializePointerInputNode$1$shouldAwaitTouchSlop$10, dragGestureNode$initializePointerInputNode$1$onDrag$10, null) {
                    final H $$this$SuspendingPointerInputModifierNode;
                    final p $onDrag;
                    final U7.a $onDragCancel;
                    final l $onDragEnd;
                    final q $onDragStart;
                    final U7.a $shouldAwaitTouchSlop;
                    private Object L$0;
                    int label;

                    {
                        DragGestureNode.this = dragGestureNode0;
                        this.$$this$SuspendingPointerInputModifierNode = h0;
                        this.$onDragStart = q0;
                        this.$onDragEnd = l0;
                        this.$onDragCancel = a0;
                        this.$shouldAwaitTouchSlop = a1;
                        this.$onDrag = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.1(DragGestureNode.this, this.$$this$SuspendingPointerInputModifierNode, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, this.$onDrag, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.gestures.DragGestureNode.initializePointerInputNode.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        V v0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                V v1 = (V)this.L$0;
                                try {
                                    this.L$0 = v1;
                                    this.label = 1;
                                    return DragGestureDetectorKt.detectDragGestures(this.$$this$SuspendingPointerInputModifierNode, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, DragGestureNode.this.q, this.$onDrag, this) == object1 ? object1 : L.INSTANCE;
                                }
                                catch(CancellationException cancellationException1) {
                                    v0 = v1;
                                    cancellationException0 = cancellationException1;
                                }
                            label_17:
                                k k0 = DragGestureNode.this.u;
                                if(k0 != null) {
                                    kotlinx.coroutines.channels.r.box-impl(k0.trySend-JP2dKIU(androidx.compose.foundation.gestures.r.INSTANCE));
                                }
                                if(!W.isActive(v0)) {
                                    throw cancellationException0;
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                v0 = (V)this.L$0;
                                try {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                catch(CancellationException cancellationException0) {
                                    goto label_17;
                                }
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                this.label = 1;
                return W.coroutineScope(dragGestureNode$initializePointerInputNode$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

