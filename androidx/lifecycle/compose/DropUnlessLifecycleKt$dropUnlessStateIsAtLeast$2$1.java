package androidx.lifecycle.compose;

import U7.a;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DropUnlessLifecycleKt.dropUnlessStateIsAtLeast.2.1 extends Lambda implements a {
    final a $block;
    final F $lifecycleOwner;
    final Lifecycle.State $state;

    public DropUnlessLifecycleKt.dropUnlessStateIsAtLeast.2.1(F f0, Lifecycle.State lifecycle$State0, a a0) {
        this.$lifecycleOwner = f0;
        this.$state = lifecycle$State0;
        this.$block = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        if(this.$lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(this.$state)) {
            this.$block.invoke();
        }
    }
}

