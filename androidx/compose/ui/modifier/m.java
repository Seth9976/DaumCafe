package androidx.compose.ui.modifier;

import W.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;

public final class m extends f {
    public static final int $stable;
    public final c a;
    public final D0 b;

    public m(c c0) {
        super(null);
        this.a = c0;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
    }

    @Override  // androidx.compose.ui.modifier.f
    public boolean contains$ui_release(c c0) {
        return c0 == this.a;
    }

    public final void forceValue$ui_release(Object object0) {
        this.b.setValue(object0);
    }

    @Override  // androidx.compose.ui.modifier.f
    public Object get$ui_release(c c0) {
        if(c0 != this.a) {
            a.throwIllegalStateException("Check failed.");
        }
        Object object0 = this.b.getValue();
        return object0 == null ? null : object0;
    }

    @Override  // androidx.compose.ui.modifier.f
    public void set$ui_release(c c0, Object object0) {
        if(c0 != this.a) {
            a.throwIllegalStateException("Check failed.");
        }
        this.b.setValue(object0);
    }
}

