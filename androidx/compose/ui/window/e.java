package androidx.compose.ui.window;

import U7.a;
import android.window.OnBackInvokedCallback;

public final class e implements OnBackInvokedCallback {
    public final a a;

    public e(a a0) {
        super();
        this.a = a0;
    }

    @Override  // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        a a0 = this.a;
        if(a0 != null) {
            a0.invoke();
        }
    }
}

