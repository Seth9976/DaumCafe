package q;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver;

public final class f implements View.OnAttachStateChangeListener {
    public final j b;

    public f(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        j j0 = this.b;
        ViewTreeObserver viewTreeObserver0 = j0.z;
        if(viewTreeObserver0 != null) {
            if(!viewTreeObserver0.isAlive()) {
                j0.z = view0.getViewTreeObserver();
            }
            j0.z.removeGlobalOnLayoutListener(j0.k);
        }
        view0.removeOnAttachStateChangeListener(this);
    }
}

