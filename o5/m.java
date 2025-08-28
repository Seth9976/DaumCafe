package o5;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.K1;
import androidx.core.view.b0;

public final class m implements b0 {
    public final ViewGroup.MarginLayoutParams b;
    public final int c;
    public final int d;

    public m(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1) {
        super();
        this.b = viewGroup$MarginLayoutParams0;
        this.c = v;
        this.d = v1;
    }

    @Override  // androidx.core.view.b0
    public final K1 onApplyWindowInsets(View view0, K1 k10) {
        this.b.leftMargin = k10.getSystemWindowInsetLeft() + this.c;
        this.b.rightMargin = k10.getSystemWindowInsetRight() + this.d;
        return k10;
    }
}

