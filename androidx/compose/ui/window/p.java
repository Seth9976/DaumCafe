package androidx.compose.ui.window;

import U7.a;

public final class p implements Runnable {
    public final a b;

    public p(a a0) {
        super();
        this.b = a0;
    }

    @Override
    public final void run() {
        androidx.compose.ui.window.PopupLayout.snapshotStateObserver.1.invoke$lambda$0(this.b);
    }
}

