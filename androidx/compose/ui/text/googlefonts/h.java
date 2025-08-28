package androidx.compose.ui.text.googlefonts;

import D0.q;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.b;
import kotlinx.coroutines.s;

public final class h extends q {
    public final s a;
    public final b b;

    public h(s s0, b b0) {
        this.a = s0;
        this.b = b0;
        super();
    }

    @Override  // D0.q
    public void onTypefaceRequestFailed(int v) {
        IllegalStateException illegalStateException0 = new IllegalStateException("Failed to load " + this.b + " (reason=" + v + ", " + g.access$reasonToString(v) + ')');
        this.a.cancel(illegalStateException0);
    }

    @Override  // D0.q
    public void onTypefaceRetrieved(Typeface typeface0) {
        this.a.resumeWith(typeface0);
    }
}

