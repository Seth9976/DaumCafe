package androidx.compose.foundation.relocation;

import androidx.compose.ui.w;

public abstract class d {
    public static final b BringIntoViewRequester() {
        return new BringIntoViewRequesterImpl();
    }

    public static final w bringIntoViewRequester(w w0, b b0) {
        return w0.then(new BringIntoViewRequesterElement(b0));
    }
}

