package androidx.compose.material3;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AppBarKt.SingleRowTopAppBar.colorTransitionFraction.2.1 extends Lambda implements a {
    final U2 $scrollBehavior;

    public AppBarKt.SingleRowTopAppBar.colorTransitionFraction.2.1(U2 u20) {
        this.$scrollBehavior = u20;
        super(0);
    }

    public final Float invoke() {
        float f1;
        U2 u20 = this.$scrollBehavior;
        float f = 0.0f;
        if(u20 == null) {
            f1 = 0.0f;
        }
        else {
            W2 w20 = u20.getState();
            f1 = w20 == null ? 0.0f : w20.getOverlappedFraction();
        }
        if(f1 > 0.01f) {
            f = 1.0f;
        }
        return f;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

