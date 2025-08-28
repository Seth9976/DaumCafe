package androidx.compose.material3;

import O.i;
import O7.d;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1", f = "TimePicker.kt", i = {}, l = {0x59F}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class ClockDialNode.pointerInputTapNode.1 extends SuspendLambda implements p {
    private Object L$0;
    int label;

    public ClockDialNode.pointerInputTapNode.1(ClockDialNode clockDialNode0, kotlin.coroutines.d d0) {
        ClockDialNode.this = clockDialNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ClockDialNode.pointerInputTapNode.1(ClockDialNode.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((ClockDialNode.pointerInputTapNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.1 clockDialNode$pointerInputTapNode$1$10 = new q(null) {
                    long J$0;
                    int label;

                    {
                        ClockDialNode.this = clockDialNode0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, kotlin.coroutines.d d0) {
                        androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.1 clockDialNode$pointerInputTapNode$1$10 = new androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.1(ClockDialNode.this, d0);
                        clockDialNode$pointerInputTapNode$1$10.J$0 = v;
                        return clockDialNode$pointerInputTapNode$1$10.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        long v = this.J$0;
                        ClockDialNode.access$setOffsetX$p(ClockDialNode.this, i.getX-impl(v));
                        ClockDialNode.access$setOffsetY$p(ClockDialNode.this, i.getY-impl(v));
                        return L.INSTANCE;
                    }
                };
                androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.2 clockDialNode$pointerInputTapNode$1$20 = new l() {
                    {
                        ClockDialNode.this = clockDialNode0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-k-4lQ0M(long v) {
                        kotlinx.coroutines.l.launch$default(ClockDialNode.this.getCoroutineScope(), null, null, new p(v, null) {
                            final long $it;
                            int label;

                            {
                                ClockDialNode.this = clockDialNode0;
                                this.$it = v;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.2.1(ClockDialNode.this, this.$it, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.material3.ClockDialNode.pointerInputTapNode.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        float f = ClockDialNode.access$getMaxDist(ClockDialNode.this);
                                        this.label = 1;
                                        return TimePickerKt.access$onTap-rOwcSBo(ClockDialNode.access$getState$p(ClockDialNode.this), i.getX-impl(this.$it), i.getY-impl(this.$it), f, ClockDialNode.access$getAutoSwitchToMinute$p(ClockDialNode.this), ClockDialNode.access$getCenter$p(ClockDialNode.this), this) == object1 ? object1 : L.INSTANCE;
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
                this.label = 1;
                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, clockDialNode$pointerInputTapNode$1$10, clockDialNode$pointerInputTapNode$1$20, this, 3, null) == object1 ? object1 : L.INSTANCE;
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

