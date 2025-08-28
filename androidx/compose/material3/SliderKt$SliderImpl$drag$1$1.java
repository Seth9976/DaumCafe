package androidx.compose.material3;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;F)V"}, k = 3, mv = {1, 8, 0})
final class SliderKt.SliderImpl.drag.1.1 extends SuspendLambda implements q {
    final SliderState $state;
    int label;

    public SliderKt.SliderImpl.drag.1.1(SliderState sliderState0, kotlin.coroutines.d d0) {
        this.$state = sliderState0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((Number)object1).floatValue(), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, float f, kotlin.coroutines.d d0) {
        return new SliderKt.SliderImpl.drag.1.1(this.$state, d0).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        this.$state.getGestureEndAction$material3_release().invoke();
        return L.INSTANCE;
    }
}

