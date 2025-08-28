package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import kotlinx.coroutines.s;
import w0.q;

public final class c extends q {
    public final s a;
    public final h0 b;

    public c(s s0, h0 h00) {
        this.a = s0;
        this.b = h00;
        super();
    }

    @Override  // w0.q
    public void onFontRetrievalFailed(int v) {
        IllegalStateException illegalStateException0 = new IllegalStateException("Unable to load font " + this.b + " (reason=" + v + ')');
        this.a.cancel(illegalStateException0);
    }

    @Override  // w0.q
    public void onFontRetrieved(Typeface typeface0) {
        this.a.resumeWith(typeface0);
    }
}

