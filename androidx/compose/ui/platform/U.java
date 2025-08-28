package androidx.compose.ui.platform;

import S.b;
import android.view.ViewTreeObserver.OnTouchModeChangeListener;

public final class u implements ViewTreeObserver.OnTouchModeChangeListener {
    public final AndroidComposeView b;

    public u(AndroidComposeView androidComposeView0) {
        super();
        this.b = androidComposeView0;
    }

    @Override  // android.view.ViewTreeObserver$OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this.b.l0.setInputMode-iuPiT84((z ? b.Companion.getTouch-aOaMEAU() : b.Companion.getKeyboard-aOaMEAU()));
    }
}

