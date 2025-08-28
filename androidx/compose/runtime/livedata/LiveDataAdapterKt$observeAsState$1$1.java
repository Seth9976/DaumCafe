package androidx.compose.runtime.livedata;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.lifecycle.F;
import androidx.lifecycle.S;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "T", "Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LiveDataAdapterKt.observeAsState.1.1 extends Lambda implements l {
    final F $lifecycleOwner;
    final D0 $state;
    final S $this_observeAsState;

    public LiveDataAdapterKt.observeAsState.1.1(S s0, F f0, D0 d00) {
        this.$this_observeAsState = s0;
        this.$lifecycleOwner = f0;
        this.$state = d00;
        super(1);
    }

    public final Y invoke(a0 a00) {
        a a0 = new a(this.$state);
        this.$this_observeAsState.observe(this.$lifecycleOwner, a0);
        return new b(this.$this_observeAsState, a0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }

    private static final void invoke$lambda$0(D0 d00, Object object0) {
        d00.setValue(object0);
    }
}

