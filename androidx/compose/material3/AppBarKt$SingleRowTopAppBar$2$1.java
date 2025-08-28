package androidx.compose.material3;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.SingleRowTopAppBar.2.1 extends Lambda implements a {
    final float $expandedHeightPx;
    final U2 $scrollBehavior;

    public AppBarKt.SingleRowTopAppBar.2.1(U2 u20, float f) {
        this.$scrollBehavior = u20;
        this.$expandedHeightPx = f;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        Float float0;
        U2 u20 = this.$scrollBehavior;
        W2 w20 = null;
        if(u20 == null) {
            float0 = null;
        }
        else {
            W2 w21 = u20.getState();
            float0 = w21 == null ? null : w21.getHeightOffsetLimit();
        }
        if(!A.areEqual(float0, -this.$expandedHeightPx)) {
            U2 u21 = this.$scrollBehavior;
            if(u21 != null) {
                w20 = u21.getState();
            }
            if(w20 != null) {
                w20.setHeightOffsetLimit(-this.$expandedHeightPx);
            }
        }
    }
}

