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

@d(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1", f = "Slider.kt", i = {}, l = {0x65B}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class SliderKt.sliderTapModifier.1 extends SuspendLambda implements p {
    final SliderState $state;
    private Object L$0;
    int label;

    public SliderKt.sliderTapModifier.1(SliderState sliderState0, kotlin.coroutines.d d0) {
        this.$state = sliderState0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SliderKt.sliderTapModifier.1(this.$state, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((SliderKt.sliderTapModifier.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                androidx.compose.material3.SliderKt.sliderTapModifier.1.1 sliderKt$sliderTapModifier$1$10 = new q(null) {
                    final SliderState $state;
                    long J$0;
                    int label;

                    {
                        this.$state = sliderState0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, kotlin.coroutines.d d0) {
                        androidx.compose.material3.SliderKt.sliderTapModifier.1.1 sliderKt$sliderTapModifier$1$10 = new androidx.compose.material3.SliderKt.sliderTapModifier.1.1(this.$state, d0);
                        sliderKt$sliderTapModifier$1$10.J$0 = v;
                        return sliderKt$sliderTapModifier$1$10.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$state.onPress-k-4lQ0M$material3_release(this.J$0);
                        return L.INSTANCE;
                    }
                };
                androidx.compose.material3.SliderKt.sliderTapModifier.1.2 sliderKt$sliderTapModifier$1$20 = new l() {
                    final SliderState $state;

                    {
                        this.$state = sliderState0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-k-4lQ0M(long v) {
                        this.$state.dispatchRawDelta(0.0f);
                        this.$state.getGestureEndAction$material3_release().invoke();
                    }
                };
                this.label = 1;
                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, sliderKt$sliderTapModifier$1$10, sliderKt$sliderTapModifier$1$20, this, 3, null) == object1 ? object1 : L.INSTANCE;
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

