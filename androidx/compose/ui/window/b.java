package androidx.compose.ui.window;

import androidx.compose.runtime.Y;

public final class b implements Y {
    public final DialogWrapper a;

    public b(DialogWrapper dialogWrapper0) {
        this.a = dialogWrapper0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.dismiss();
        this.a.disposeComposition();
    }
}

