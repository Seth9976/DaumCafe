package androidx.compose.ui.platform;

import android.view.ViewTreeObserver.OnScrollChangedListener;

public final class t implements ViewTreeObserver.OnScrollChangedListener {
    public final AndroidComposeView a;

    public t(AndroidComposeView androidComposeView0) {
        super();
        this.a = androidComposeView0;
    }

    @Override  // android.view.ViewTreeObserver$OnScrollChangedListener
    public final void onScrollChanged() {
        this.a.p();
    }
}

