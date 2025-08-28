package androidx.compose.ui.platform;

import androidx.compose.ui.input.pointer.t;
import androidx.compose.ui.input.pointer.v;

public final class x implements v {
    public t a;
    public final AndroidComposeView b;

    public x(AndroidComposeView androidComposeView0) {
        super();
        this.b = androidComposeView0;
        this.a = t.Companion.getDefault();
    }

    @Override  // androidx.compose.ui.input.pointer.v
    public t getIcon() {
        return this.a;
    }

    @Override  // androidx.compose.ui.input.pointer.v
    public void setIcon(t t0) {
        if(t0 == null) {
            t0 = t.Companion.getDefault();
        }
        this.a = t0;
        V.INSTANCE.setPointerIcon(this.b, t0);
    }
}

