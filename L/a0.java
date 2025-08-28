package l;

import android.view.KeyEvent;
import androidx.core.view.B;

public final class a0 implements B {
    public final b0 b;

    public a0(b0 b00) {
        super();
        this.b = b00;
    }

    @Override  // androidx.core.view.B
    public final boolean superDispatchKeyEvent(KeyEvent keyEvent0) {
        return this.b.d(keyEvent0);
    }
}

