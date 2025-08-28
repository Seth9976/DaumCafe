package androidx.compose.ui.text.font;

import androidx.compose.runtime.a2;

public final class n0 implements a2, p0 {
    public static final int $stable;
    public final AsyncFontListLoader b;

    public n0(AsyncFontListLoader asyncFontListLoader0) {
        super();
        this.b = asyncFontListLoader0;
    }

    @Override  // androidx.compose.ui.text.font.p0
    public boolean getCacheable() {
        return this.b.getCacheable$ui_text_release();
    }

    public final AsyncFontListLoader getCurrent$ui_text_release() {
        return this.b;
    }

    @Override  // androidx.compose.ui.text.font.p0, androidx.compose.runtime.a2
    public Object getValue() {
        return this.b.getValue();
    }
}

