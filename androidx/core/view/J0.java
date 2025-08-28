package androidx.core.view;

import G0.k;
import O2.a;
import android.os.Build.VERSION;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

public final class j0 extends a {
    public View b;
    public WindowInsetsController c;

    @Override  // O2.a
    public final void c() {
        WindowInsetsController windowInsetsController0 = this.c;
        View view0 = this.b;
        if(windowInsetsController0 == null) {
            windowInsetsController0 = view0 == null ? null : view0.getWindowInsetsController();
        }
        if(windowInsetsController0 != null) {
            AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
            i0 i00 = new i0(atomicBoolean0, 0);
            windowInsetsController0.addOnControllableInsetsChangedListener(i00);
            if(!atomicBoolean0.get() && view0 != null) {
                ((InputMethodManager)view0.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view0.getWindowToken(), 0);
            }
            windowInsetsController0.removeOnControllableInsetsChangedListener(i00);
            windowInsetsController0.hide(k.a());
            return;
        }
        super.c();
    }

    @Override  // O2.a
    public final void e() {
        View view0 = this.b;
        if(view0 != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager)view0.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsController0 = this.c;
        if(windowInsetsController0 == null) {
            windowInsetsController0 = view0 == null ? null : view0.getWindowInsetsController();
        }
        if(windowInsetsController0 != null) {
            windowInsetsController0.show(k.a());
        }
        super.e();
    }
}

