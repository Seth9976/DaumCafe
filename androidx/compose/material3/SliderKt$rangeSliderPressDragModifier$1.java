package androidx.compose.material3;

import O.i;
import O7.d;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.o;
import androidx.compose.material3.internal.DragGestureDetectorCopyKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

@d(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", f = "Slider.kt", i = {}, l = {0x673}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class SliderKt.rangeSliderPressDragModifier.1 extends SuspendLambda implements p {
    final o $endInteractionSource;
    final o $startInteractionSource;
    final RangeSliderState $state;
    private Object L$0;
    int label;

    public SliderKt.rangeSliderPressDragModifier.1(RangeSliderState rangeSliderState0, o o0, o o1, kotlin.coroutines.d d0) {
        this.$state = rangeSliderState0;
        this.$startInteractionSource = o0;
        this.$endInteractionSource = o1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SliderKt.rangeSliderPressDragModifier.1(this.$state, this.$startInteractionSource, this.$endInteractionSource, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((SliderKt.rangeSliderPressDragModifier.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                RangeSliderLogic rangeSliderLogic0 = new RangeSliderLogic(this.$state, this.$startInteractionSource, this.$endInteractionSource);
                androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1 sliderKt$rangeSliderPressDragModifier$1$10 = new p(this.$state, rangeSliderLogic0, null) {
                    final H $$this$pointerInput;
                    final RangeSliderLogic $rangeSliderLogic;
                    final RangeSliderState $state;
                    private Object L$0;
                    int label;

                    {
                        this.$$this$pointerInput = h0;
                        this.$state = rangeSliderState0;
                        this.$rangeSliderLogic = rangeSliderLogic0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1(this.$$this$pointerInput, this.$state, this.$rangeSliderLogic, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1 sliderKt$rangeSliderPressDragModifier$1$1$10 = new p(this.$rangeSliderLogic, ((V)this.L$0), null) {
                                    final V $$this$coroutineScope;
                                    final RangeSliderLogic $rangeSliderLogic;
                                    final RangeSliderState $state;
                                    private Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    int label;

                                    {
                                        this.$state = rangeSliderState0;
                                        this.$rangeSliderLogic = rangeSliderLogic0;
                                        this.$$this$coroutineScope = v0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1(this.$state, this.$rangeSliderLogic, this.$$this$coroutineScope, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        androidx.compose.foundation.interaction.a a0;
                                        b b2;
                                        Ref.BooleanRef ref$BooleanRef2;
                                        Ref.BooleanRef ref$BooleanRef1;
                                        Ref.FloatRef ref$FloatRef1;
                                        b b1;
                                        boolean z1;
                                        y y0;
                                        c c1;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        boolean z = false;
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                c c0 = (c)this.L$0;
                                                this.L$0 = c0;
                                                this.label = 1;
                                                Object object2 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                                                if(object2 == object1) {
                                                    return object1;
                                                }
                                                c1 = c0;
                                                object0 = object2;
                                                goto label_17;
                                            }
                                            case 1: {
                                                c c2 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                                c1 = c2;
                                            label_17:
                                                y0 = (y)object0;
                                                b b0 = new b();
                                                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                                                float f = this.$state.isRtl$material3_release() ? ((float)this.$state.getTotalWidth$material3_release()) - i.getX-impl(y0.getPosition-F1C5BW0()) : i.getX-impl(y0.getPosition-F1C5BW0());
                                                ref$FloatRef0.element = f;
                                                int v = this.$rangeSliderLogic.compareOffsets(f);
                                                Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                                                if(v == 0) {
                                                    z1 = this.$state.getRawOffsetStart$material3_release() > ref$FloatRef0.element;
                                                }
                                                else if(v < 0) {
                                                    z1 = true;
                                                }
                                                else {
                                                    z1 = false;
                                                }
                                                ref$BooleanRef0.element = z1;
                                                this.L$0 = c1;
                                                this.L$1 = y0;
                                                this.L$2 = b0;
                                                this.L$3 = ref$FloatRef0;
                                                this.L$4 = ref$BooleanRef0;
                                                this.label = 2;
                                                Object object3 = SliderKt.access$awaitSlop-8vUncbI(c1, y0.getId-J3iCeTQ(), y0.getType-T8wyACA(), this);
                                                if(object3 == object1) {
                                                    return object1;
                                                }
                                                b1 = b0;
                                                object0 = object3;
                                                ref$FloatRef1 = ref$FloatRef0;
                                                ref$BooleanRef1 = ref$BooleanRef0;
                                                goto label_52;
                                            }
                                            case 2: {
                                                ref$BooleanRef1 = (Ref.BooleanRef)this.L$4;
                                                ref$FloatRef1 = (Ref.FloatRef)this.L$3;
                                                b1 = (b)this.L$2;
                                                y0 = (y)this.L$1;
                                                c1 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                            label_52:
                                                if(((Pair)object0) != null) {
                                                    RangeSliderState rangeSliderState0 = this.$state;
                                                    float f1 = DragGestureDetectorCopyKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration(), y0.getType-T8wyACA());
                                                    if(Math.abs(rangeSliderState0.getRawOffsetEnd$material3_release() - ref$FloatRef1.element) < f1 && Math.abs(rangeSliderState0.getRawOffsetStart$material3_release() - ref$FloatRef1.element) < f1) {
                                                        float f2 = ((Number)((Pair)object0).getSecond()).floatValue();
                                                        if(!rangeSliderState0.isRtl$material3_release()) {
                                                            if(f2 < 0.0f) {
                                                                z = true;
                                                            }
                                                        }
                                                        else if(f2 >= 0.0f) {
                                                            z = true;
                                                        }
                                                        ref$BooleanRef1.element = z;
                                                        ref$FloatRef1.element = i.getX-impl(n.positionChange(((y)((Pair)object0).getFirst()))) + ref$FloatRef1.element;
                                                    }
                                                }
                                                this.$rangeSliderLogic.captureThumb(ref$BooleanRef1.element, ref$FloatRef1.element, b1, this.$$this$coroutineScope);
                                                try {
                                                    androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1.finishInteraction.success.1 sliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$10 = new l(ref$BooleanRef1) {
                                                        final Ref.BooleanRef $draggingStart;
                                                        final RangeSliderState $state;

                                                        {
                                                            this.$state = rangeSliderState0;
                                                            this.$draggingStart = ref$BooleanRef0;
                                                            super(1);
                                                        }

                                                        @Override  // U7.l
                                                        public Object invoke(Object object0) {
                                                            this.invoke(((y)object0));
                                                            return L.INSTANCE;
                                                        }

                                                        public final void invoke(y y0) {
                                                            float f = i.getX-impl(n.positionChange(y0));
                                                            RangeSliderState rangeSliderState0 = this.$state;
                                                            boolean z = this.$draggingStart.element;
                                                            if(rangeSliderState0.isRtl$material3_release()) {
                                                                f = -f;
                                                            }
                                                            rangeSliderState0.onDrag$material3_release(z, f);
                                                        }
                                                    };
                                                    this.L$0 = b1;
                                                    this.L$1 = ref$BooleanRef1;
                                                    this.L$2 = null;
                                                    this.L$3 = null;
                                                    this.L$4 = null;
                                                    this.label = 3;
                                                    object0 = DragGestureDetectorKt.horizontalDrag-jO51t88(c1, y0.getId-J3iCeTQ(), sliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$10, this);
                                                }
                                                catch(CancellationException unused_ex) {
                                                    ref$BooleanRef2 = ref$BooleanRef1;
                                                    b2 = b1;
                                                    break;
                                                }
                                                if(object0 == object1) {
                                                    return object1;
                                                }
                                                ref$BooleanRef2 = ref$BooleanRef1;
                                                b2 = b1;
                                                a0 = ((Boolean)object0).booleanValue() ? new androidx.compose.foundation.interaction.c(b2) : new androidx.compose.foundation.interaction.a(b2);
                                                goto label_92;
                                            }
                                            case 3: {
                                                ref$BooleanRef2 = (Ref.BooleanRef)this.L$1;
                                                b2 = (b)this.L$0;
                                                try {
                                                    r.throwOnFailure(object0);
                                                    a0 = ((Boolean)object0).booleanValue() ? new androidx.compose.foundation.interaction.c(b2) : new androidx.compose.foundation.interaction.a(b2);
                                                    goto label_92;
                                                }
                                                catch(CancellationException unused_ex) {
                                                    break;
                                                }
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        a0 = new androidx.compose.foundation.interaction.a(b2);
                                    label_92:
                                        this.$state.getGestureEndAction$material3_release().invoke(O7.a.boxBoolean(ref$BooleanRef2.element));
                                        androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1.2 sliderKt$rangeSliderPressDragModifier$1$1$1$20 = new p(ref$BooleanRef2, a0, null) {
                                            final Ref.BooleanRef $draggingStart;
                                            final androidx.compose.foundation.interaction.d $finishInteraction;
                                            final RangeSliderLogic $rangeSliderLogic;
                                            int label;

                                            {
                                                this.$rangeSliderLogic = rangeSliderLogic0;
                                                this.$draggingStart = ref$BooleanRef0;
                                                this.$finishInteraction = d0;
                                                super(2, d1);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                return new androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1.2(this.$rangeSliderLogic, this.$draggingStart, this.$finishInteraction, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                return ((androidx.compose.material3.SliderKt.rangeSliderPressDragModifier.1.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        o o0 = this.$rangeSliderLogic.activeInteraction(this.$draggingStart.element);
                                                        this.label = 1;
                                                        return o0.emit(this.$finishInteraction, this) == object1 ? object1 : L.INSTANCE;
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
                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, sliderKt$rangeSliderPressDragModifier$1$1$1$20, 3, null);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ForEachGestureKt.awaitEachGesture(this.$$this$pointerInput, sliderKt$rangeSliderPressDragModifier$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                this.label = 1;
                return W.coroutineScope(sliderKt$rangeSliderPressDragModifier$1$10, this) == object1 ? object1 : L.INSTANCE;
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

