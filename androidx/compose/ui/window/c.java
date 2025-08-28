package androidx.compose.ui.window;

import androidx.compose.runtime.Y;

public final class c implements Y {
    public final PopupLayout a;

    public c(PopupLayout popupLayout0) {
        this.a = popupLayout0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.disposeComposition();
        this.a.dismiss();
    }
}

