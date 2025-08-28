package androidx.compose.material3;

import O.i;
import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.y;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", f = "TimePicker.kt", i = {}, l = {0x5B0}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class ClockDialNode.pointerInputDragNode.1 extends SuspendLambda implements p {
    private Object L$0;
    int label;

    public ClockDialNode.pointerInputDragNode.1(ClockDialNode clockDialNode0, kotlin.coroutines.d d0) {
        ClockDialNode.this = clockDialNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ClockDialNode.pointerInputDragNode.1(ClockDialNode.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((ClockDialNode.pointerInputDragNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.1 clockDialNode$pointerInputDragNode$1$10 = new U7.a() {
                    {
                        ClockDialNode.this = clockDialNode0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        l.launch$default(ClockDialNode.this.getCoroutineScope(), null, null, new p(null) {
                            int label;

                            {
                                ClockDialNode.this = clockDialNode0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.1.1(ClockDialNode.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        if(ClockDialNode.access$getAutoSwitchToMinute$p(ClockDialNode.this)) {
                                            ClockDialNode.access$getState$p(ClockDialNode.this).setSelection-6_8s6DQ(K2.Companion.getMinute-yecRtBI());
                                        }
                                        this.label = 1;
                                        return ClockDialNode.access$getState$p(ClockDialNode.this).onGestureEnd(this) == object1 ? object1 : L.INSTANCE;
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
                };
                androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.2 clockDialNode$pointerInputDragNode$1$20 = new p() {
                    {
                        ClockDialNode.this = clockDialNode0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-Uv8p0NA(y y0, long v) {
                        l.launch$default(ClockDialNode.this.getCoroutineScope(), null, null, new p(v, null) {
                            final long $dragAmount;
                            int label;

                            {
                                ClockDialNode.this = clockDialNode0;
                                this.$dragAmount = v;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.2.1(ClockDialNode.this, this.$dragAmount, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.material3.ClockDialNode.pointerInputDragNode.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        ClockDialNode.access$setOffsetX$p(ClockDialNode.this, i.getX-impl(this.$dragAmount) + ClockDialNode.access$getOffsetX$p(ClockDialNode.this));
                                        ClockDialNode.access$setOffsetY$p(ClockDialNode.this, i.getY-impl(this.$dragAmount) + ClockDialNode.access$getOffsetY$p(ClockDialNode.this));
                                        this.label = 1;
                                        return AnalogTimePickerState.rotateTo$default(ClockDialNode.access$getState$p(ClockDialNode.this), TimePickerKt.access$atan(ClockDialNode.access$getOffsetY$p(ClockDialNode.this) - ((float)u.getY-impl(ClockDialNode.access$getCenter$p(ClockDialNode.this))), ClockDialNode.access$getOffsetX$p(ClockDialNode.this) - ((float)u.getX-impl(ClockDialNode.access$getCenter$p(ClockDialNode.this)))), false, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
                        float f = ClockDialNode.access$getOffsetX$p(ClockDialNode.this);
                        float f1 = ClockDialNode.access$getOffsetY$p(ClockDialNode.this);
                        float f2 = ClockDialNode.access$getMaxDist(ClockDialNode.this);
                        long v1 = ClockDialNode.access$getCenter$p(ClockDialNode.this);
                        TimePickerKt.access$moveSelector-d3b8Pxo(ClockDialNode.access$getState$p(ClockDialNode.this), f, f1, f2, v1);
                    }
                };
                this.label = 1;
                return DragGestureDetectorKt.detectDragGestures$default(h0, null, clockDialNode$pointerInputDragNode$1$10, null, clockDialNode$pointerInputDragNode$1$20, this, 5, null) == object1 ? object1 : L.INSTANCE;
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

