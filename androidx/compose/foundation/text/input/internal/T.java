package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

public class t extends s {
    public BaseInputConnection d;

    public t(View view0) {
        super(view0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.s
    public void sendKeyEvent(KeyEvent keyEvent0) {
        BaseInputConnection baseInputConnection0 = this.d;
        if(baseInputConnection0 == null) {
            baseInputConnection0 = new BaseInputConnection(this.a, false);
            this.d = baseInputConnection0;
        }
        baseInputConnection0.sendKeyEvent(keyEvent0);
    }
}

