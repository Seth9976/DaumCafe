package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import android.view.View;

public class u extends t {
    public u(View view0) {
        super(view0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.t
    public void sendKeyEvent(KeyEvent keyEvent0) {
        this.a().dispatchKeyEventFromInputMethod(this.a, keyEvent0);
    }
}

