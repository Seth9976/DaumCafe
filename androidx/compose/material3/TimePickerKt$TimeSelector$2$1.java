package androidx.compose.material3;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimeSelector.2.1 extends Lambda implements a {
    final int $selection;
    final L2 $state;

    public TimePickerKt.TimeSelector.2.1(int v, L2 l20) {
        this.$selection = v;
        this.$state = l20;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        int v = this.$state.getSelection-yecRtBI();
        if(!K2.equals-impl0(this.$selection, v)) {
            this.$state.setSelection-6_8s6DQ(this.$selection);
        }
    }
}

