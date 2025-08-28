package androidx.compose.ui.platform;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public final class s implements ViewTreeObserver.OnGlobalLayoutListener {
    public final AndroidComposeView b;

    public s(AndroidComposeView androidComposeView0) {
        super();
        this.b = androidComposeView0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.b.p();
    }
}

