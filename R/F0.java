package r;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import w0.q;

public final class f0 extends q {
    public final int a;
    public final int b;
    public final WeakReference c;
    public final k0 d;

    public f0(k0 k00, int v, int v1, WeakReference weakReference0) {
        this.d = k00;
        this.a = v;
        this.b = v1;
        this.c = weakReference0;
        super();
    }

    @Override  // w0.q
    public void onFontRetrievalFailed(int v) {
    }

    @Override  // w0.q
    public void onFontRetrieved(Typeface typeface0) {
        int v = this.a;
        if(v != -1) {
            typeface0 = j0.a(typeface0, v, (this.b & 2) != 0);
        }
        k0 k00 = this.d;
        if(k00.m) {
            k00.l = typeface0;
            TextView textView0 = (TextView)this.c.get();
            if(textView0 != null) {
                if(textView0.isAttachedToWindow()) {
                    textView0.post(new g0(textView0, typeface0, k00.j));
                    return;
                }
                textView0.setTypeface(typeface0, k00.j);
            }
        }
    }
}

