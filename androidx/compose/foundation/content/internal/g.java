package androidx.compose.foundation.content.internal;

import androidx.compose.ui.modifier.e;
import androidx.compose.ui.modifier.l;
import androidx.compose.ui.v;

public abstract class g {
    public static final l a;

    static {
        g.a = e.modifierLocalOf(ReceiveContentConfigurationKt.ModifierLocalReceiveContent.1.INSTANCE);
    }

    public static final l getModifierLocalReceiveContent() {
        return g.a;
    }

    // 去混淆评级： 低(20)
    public static final androidx.compose.foundation.content.internal.e getReceiveContentConfiguration(androidx.compose.ui.modifier.g g0) {
        return ((v)g0).getNode().isAttached() ? ((androidx.compose.foundation.content.internal.e)g0.getCurrent(g.a)) : null;
    }
}

