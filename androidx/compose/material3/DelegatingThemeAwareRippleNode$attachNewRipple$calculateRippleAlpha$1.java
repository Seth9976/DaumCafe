package androidx.compose.material3;

import U7.a;
import androidx.compose.material.ripple.e;
import androidx.compose.ui.node.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material/ripple/e;", "invoke", "()Landroidx/compose/material/ripple/e;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DelegatingThemeAwareRippleNode.attachNewRipple.calculateRippleAlpha.1 extends Lambda implements a {
    public DelegatingThemeAwareRippleNode.attachNewRipple.calculateRippleAlpha.1(o0 o00) {
        o0.this = o00;
        super(0);
    }

    public final e invoke() {
        L1 l10 = (L1)i.currentValueOf(o0.this, N1.getLocalRippleConfiguration());
        if(l10 != null) {
            e e0 = l10.getRippleAlpha();
            return e0 == null ? M1.INSTANCE.getRippleAlpha() : e0;
        }
        return M1.INSTANCE.getRippleAlpha();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

