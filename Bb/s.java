package Bb;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.EditText;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.util.z0;

public final class s implements ViewTreeObserver.OnGlobalLayoutListener {
    public final EditText b;
    public final v c;

    public s(v v0, EditText editText0) {
        super();
        this.c = v0;
        this.b = editText0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.c.f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int v = z0.getDeviceHeightWithoutStatusBar();
        int v1 = this.c.c.getResources().getDimensionPixelOffset(R0.navigation_bar_height);
        int v2 = this.c.l.getTop();
        int v3 = z0.getPx(45.330002f);
        int v4 = z0.getPx(10);
        this.b.setMinimumHeight(v - v1 - v2 - v3 - v4);
    }
}

