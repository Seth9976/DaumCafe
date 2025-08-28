package androidx.compose.material3;

import O.i;
import O7.d;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material3.internal.y;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", i = {}, l = {731, 741}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class CardElevation.animateElevation.2.1 extends SuspendLambda implements p {
    final Animatable $animatable;
    final boolean $enabled;
    final l $interaction;
    final float $target;
    int label;

    public CardElevation.animateElevation.2.1(Animatable animatable0, float f, boolean z, w w0, l l0, kotlin.coroutines.d d0) {
        this.$animatable = animatable0;
        this.$target = f;
        this.$enabled = z;
        w.this = w0;
        this.$interaction = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CardElevation.animateElevation.2.1(this.$animatable, this.$target, this.$enabled, w.this, this.$interaction, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CardElevation.animateElevation.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!j.equals-impl0(((j)this.$animatable.getTargetValue()).unbox-impl(), this.$target)) {
                    if(this.$enabled) {
                        float f = ((j)this.$animatable.getTargetValue()).unbox-impl();
                        androidx.compose.foundation.interaction.r r0 = null;
                        if(j.equals-impl0(f, w.access$getPressedElevation$p(w.this))) {
                            r0 = new androidx.compose.foundation.interaction.r(i.Companion.getZero-F1C5BW0(), null);
                        }
                        else if(j.equals-impl0(f, w.access$getHoveredElevation$p(w.this))) {
                            r0 = new androidx.compose.foundation.interaction.i();
                        }
                        else if(j.equals-impl0(f, w.access$getFocusedElevation$p(w.this))) {
                            r0 = new f();
                        }
                        else if(j.equals-impl0(f, w.access$getDraggedElevation$p(w.this))) {
                            r0 = new b();
                        }
                        this.label = 2;
                        if(y.animateElevation-rAjV9yQ(this.$animatable, this.$target, r0, this.$interaction, this) == object1) {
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
                }
                return L.INSTANCE;
            }
            case 1: 
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

