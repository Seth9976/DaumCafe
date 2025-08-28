package o5;

import android.view.View;
import androidx.core.view.K1;
import androidx.core.view.b0;
import com.google.android.material.internal.T;
import com.google.android.material.internal.U;
import com.google.android.material.internal.V;
import com.google.android.material.search.d;

public final class n implements b0, T {
    public final d b;

    public n(d d0) {
        this.b = d0;
        super();
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        d.a(this.b, k10);
        return k10;
    }

    @Override  // com.google.android.material.internal.T
    public K1 onApplyWindowInsets(View view0, K1 k10, U u0) {
        boolean z = V.isLayoutRtl(this.b.h);
        int v = z ? u0.end : u0.start;
        int v1 = z ? u0.start : u0.end;
        this.b.h.setPadding(k10.getSystemWindowInsetLeft() + v, u0.top, k10.getSystemWindowInsetRight() + v1, u0.bottom);
        return k10;
    }
}

