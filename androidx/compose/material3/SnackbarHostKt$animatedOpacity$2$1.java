package androidx.compose.material3;

import O7.d;
import U7.a;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SnackbarHostKt.animatedOpacity.2.1 extends SuspendLambda implements p {
    final Animatable $alpha;
    final e $animation;
    final a $onAnimationFinish;
    final boolean $visible;
    int label;

    public SnackbarHostKt.animatedOpacity.2.1(Animatable animatable0, boolean z, e e0, a a0, kotlin.coroutines.d d0) {
        this.$alpha = animatable0;
        this.$visible = z;
        this.$animation = e0;
        this.$onAnimationFinish = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SnackbarHostKt.animatedOpacity.2.1(this.$alpha, this.$visible, this.$animation, this.$onAnimationFinish, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SnackbarHostKt.animatedOpacity.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                if(Animatable.animateTo$default(this.$alpha, O7.a.boxFloat((this.$visible ? 1.0f : 0.0f)), this.$animation, null, null, this, 12, null) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.$onAnimationFinish.invoke();
        return L.INSTANCE;
    }
}

