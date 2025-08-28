package androidx.compose.ui.text.platform;

import androidx.compose.runtime.a2;

public final class r implements a2 {
    public final boolean b;

    public r(boolean z) {
        super();
        this.b = z;
    }

    public Boolean getValue() {
        return Boolean.valueOf(this.b);
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.getValue();
    }
}

