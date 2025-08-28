package net.daum.android.cafe.extension;

import U7.l;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public final class b0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final View b;
    public final l c;

    public b0(View view0, l l0) {
        this.b = view0;
        this.c = l0;
        super();
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.c.invoke(this.b);
    }
}

