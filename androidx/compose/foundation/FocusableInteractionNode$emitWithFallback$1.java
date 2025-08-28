package androidx.compose.foundation;

import O7.d;
import U7.p;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l0;

@d(c = "androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1", f = "Focusable.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class FocusableInteractionNode.emitWithFallback.1 extends SuspendLambda implements p {
    final l0 $handler;
    final l $interaction;
    final o $this_emitWithFallback;
    int label;

    public FocusableInteractionNode.emitWithFallback.1(o o0, l l0, l0 l00, kotlin.coroutines.d d0) {
        this.$this_emitWithFallback = o0;
        this.$interaction = l0;
        this.$handler = l00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new FocusableInteractionNode.emitWithFallback.1(this.$this_emitWithFallback, this.$interaction, this.$handler, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((FocusableInteractionNode.emitWithFallback.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                if(this.$this_emitWithFallback.emit(this.$interaction, this) == object1) {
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
        l0 l00 = this.$handler;
        if(l00 != null) {
            l00.dispose();
        }
        return L.INSTANCE;
    }
}

