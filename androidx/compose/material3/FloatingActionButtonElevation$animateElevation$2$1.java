package androidx.compose.material3;

import O7.d;
import U7.p;
import androidx.compose.foundation.interaction.m;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$2$1", f = "FloatingActionButton.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class FloatingActionButtonElevation.animateElevation.2.1 extends SuspendLambda implements p {
    final FloatingActionButtonElevationAnimatable $animatable;
    final m $interactionSource;
    private Object L$0;
    int label;

    public FloatingActionButtonElevation.animateElevation.2.1(m m0, FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0, kotlin.coroutines.d d0) {
        this.$interactionSource = m0;
        this.$animatable = floatingActionButtonElevationAnimatable0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new FloatingActionButtonElevation.animateElevation.2.1(this.$interactionSource, this.$animatable, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((FloatingActionButtonElevation.animateElevation.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                ArrayList arrayList0 = new ArrayList();
                h h0 = this.$interactionSource.getInteractions();
                FloatingActionButtonElevation.animateElevation.2.1.1 floatingActionButtonElevation$animateElevation$2$1$10 = new FloatingActionButtonElevation.animateElevation.2.1.1(arrayList0, v0, this.$animatable);
                this.label = 1;
                return h0.collect(floatingActionButtonElevation$animateElevation$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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

