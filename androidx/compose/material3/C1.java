package androidx.compose.material3;

import U7.a;
import android.window.OnBackInvokedCallback;

public final class c1 implements OnBackInvokedCallback {
    public final a a;

    public c1(a a0) {
        super();
        this.a = a0;
    }

    @Override  // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.a.invoke();
    }
}

