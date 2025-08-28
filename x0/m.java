package x0;

import D0.q;
import android.graphics.Typeface;

public final class m extends q {
    public final w0.q a;

    public m(w0.q q0) {
        super();
        this.a = q0;
    }

    @Override  // D0.q
    public void onTypefaceRequestFailed(int v) {
        w0.q q0 = this.a;
        if(q0 != null) {
            q0.onFontRetrievalFailed(v);
        }
    }

    @Override  // D0.q
    public void onTypefaceRetrieved(Typeface typeface0) {
        w0.q q0 = this.a;
        if(q0 != null) {
            q0.onFontRetrieved(typeface0);
        }
    }
}

