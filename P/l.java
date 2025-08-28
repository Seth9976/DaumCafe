package p;

import android.view.View;
import androidx.core.view.b1;
import androidx.core.view.c1;

public final class l extends c1 {
    public boolean a;
    public int b;
    public final m c;

    public l(m m0) {
        this.c = m0;
        super();
        this.a = false;
        this.b = 0;
    }

    @Override  // androidx.core.view.c1
    public void onAnimationEnd(View view0) {
        int v = this.b + 1;
        this.b = v;
        m m0 = this.c;
        if(v == m0.a.size()) {
            b1 b10 = m0.d;
            if(b10 != null) {
                b10.onAnimationEnd(null);
            }
            this.b = 0;
            this.a = false;
            m0.e = false;
        }
    }

    @Override  // androidx.core.view.c1
    public void onAnimationStart(View view0) {
        if(this.a) {
            return;
        }
        this.a = true;
        b1 b10 = this.c.d;
        if(b10 != null) {
            b10.onAnimationStart(null);
        }
    }
}

