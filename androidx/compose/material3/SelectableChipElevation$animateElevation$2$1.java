package androidx.compose.material3;

import O7.d;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material3.internal.y;
import androidx.compose.runtime.D0;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", f = "Chip.kt", i = {}, l = {2380, 0x94E}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SelectableChipElevation.animateElevation.2.1 extends SuspendLambda implements p {
    final Animatable $animatable;
    final boolean $enabled;
    final l $interaction;
    final D0 $lastInteraction$delegate;
    final float $target;
    int label;

    public SelectableChipElevation.animateElevation.2.1(Animatable animatable0, float f, boolean z, l l0, D0 d00, kotlin.coroutines.d d0) {
        this.$animatable = animatable0;
        this.$target = f;
        this.$enabled = z;
        this.$interaction = l0;
        this.$lastInteraction$delegate = d00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SelectableChipElevation.animateElevation.2.1(this.$animatable, this.$target, this.$enabled, this.$interaction, this.$lastInteraction$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SelectableChipElevation.animateElevation.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!j.equals-impl0(((j)this.$animatable.getTargetValue()).unbox-impl(), this.$target)) {
                    if(this.$enabled) {
                        l l0 = Y1.access$animateElevation$lambda$2(this.$lastInteraction$delegate);
                        this.label = 2;
                        if(y.animateElevation-rAjV9yQ(this.$animatable, this.$target, l0, this.$interaction, this) == object1) {
                            return object1;
                        }
                    }
                    else {
                        j j0 = j.box-impl(this.$target);
                        this.label = 1;
                        if(this.$animatable.snapTo(j0, this) == object1) {
                            return object1;
                        }
                    }
                    Y1.access$animateElevation$lambda$3(this.$lastInteraction$delegate, this.$interaction);
                    return L.INSTANCE;
                }
                break;
            }
            case 1: 
            case 2: {
                r.throwOnFailure(object0);
                Y1.access$animateElevation$lambda$3(this.$lastInteraction$delegate, this.$interaction);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

