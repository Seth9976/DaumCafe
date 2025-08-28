package androidx.compose.ui.platform;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;

public final class A1 implements View.OnAttachStateChangeListener {
    public final a b;

    public A1(a a0) {
        super();
        this.b = a0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        a a0 = this.b;
        if(!M0.a.isWithinPoolingContainer(a0)) {
            a0.disposeComposition();
        }
    }
}

