package androidx.compose.material3;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", f = "FloatingActionButton.kt", i = {}, l = {538}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class FloatingActionButtonElevation.animateElevation.1.1 extends SuspendLambda implements p {
    final FloatingActionButtonElevationAnimatable $animatable;
    int label;

    public FloatingActionButtonElevation.animateElevation.1.1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0, H0 h00, kotlin.coroutines.d d0) {
        this.$animatable = floatingActionButtonElevationAnimatable0;
        H0.this = h00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new FloatingActionButtonElevation.animateElevation.1.1(this.$animatable, H0.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((FloatingActionButtonElevation.animateElevation.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                return this.$animatable.updateElevation-lDy3nrA(H0.access$getDefaultElevation$p(H0.this), H0.access$getPressedElevation$p(H0.this), H0.access$getHoveredElevation$p(H0.this), H0.access$getFocusedElevation$p(H0.this), this) == object1 ? object1 : L.INSTANCE;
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

