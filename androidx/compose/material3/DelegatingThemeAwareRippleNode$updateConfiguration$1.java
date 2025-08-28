package androidx.compose.material3;

import U7.a;
import androidx.compose.ui.node.i;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DelegatingThemeAwareRippleNode.updateConfiguration.1 extends Lambda implements a {
    public DelegatingThemeAwareRippleNode.updateConfiguration.1(o0 o00) {
        o0.this = o00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        if(((L1)i.currentValueOf(o0.this, N1.getLocalRippleConfiguration())) == null) {
            o0.access$removeRipple(o0.this);
            return;
        }
        if(o0.access$getRippleNode$p(o0.this) == null) {
            o0.access$attachNewRipple(o0.this);
        }
    }
}

