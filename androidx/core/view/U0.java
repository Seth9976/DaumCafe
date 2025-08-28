package androidx.core.view;

import android.os.Build.VERSION;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;

public final class u0 implements View.OnApplyWindowInsetsListener {
    public K1 a;
    public final View b;
    public final b0 c;

    public u0(View view0, b0 b00) {
        this.b = view0;
        this.c = b00;
        super();
        this.a = null;
    }

    @Override  // android.view.View$OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0, view0);
        int v = Build.VERSION.SDK_INT;
        b0 b00 = this.c;
        if(v < 30) {
            v0.a(windowInsets0, this.b);
            if(k10.equals(this.a)) {
                return b00.onApplyWindowInsets(view0, k10).toWindowInsets();
            }
        }
        this.a = k10;
        K1 k11 = b00.onApplyWindowInsets(view0, k10);
        if(v >= 30) {
            return k11.toWindowInsets();
        }
        G0.requestApplyInsets(view0);
        return k11.toWindowInsets();
    }
}

