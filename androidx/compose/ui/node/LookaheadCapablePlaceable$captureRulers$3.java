package androidx.compose.ui.node;

import U7.a;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LookaheadCapablePlaceable.captureRulers.3 extends Lambda implements a {
    final b1 $placeableResult;

    public LookaheadCapablePlaceable.captureRulers.3(b1 b10, j0 j00) {
        this.$placeableResult = b10;
        j0.this = j00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        l l0 = this.$placeableResult.getResult().getRulers();
        if(l0 != null) {
            l0.invoke(j0.this.getRulerScope());
        }
    }
}

