package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.w;

public abstract class b {
    public static final w nestedScroll(w w0, a a0, NestedScrollDispatcher nestedScrollDispatcher0) {
        return w0.then(new NestedScrollElement(a0, nestedScrollDispatcher0));
    }

    public static w nestedScroll$default(w w0, a a0, NestedScrollDispatcher nestedScrollDispatcher0, int v, Object object0) {
        if((v & 2) != 0) {
            nestedScrollDispatcher0 = null;
        }
        return b.nestedScroll(w0, a0, nestedScrollDispatcher0);
    }
}

