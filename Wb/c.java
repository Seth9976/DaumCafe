package wb;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.A;

public final class c implements View.OnAttachStateChangeListener {
    public final e b;

    public c(e e0) {
        super();
        this.b = e0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
        e.access$setVto(this.b, viewTreeObserver0);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        e.access$setVto(this.b, null);
    }
}

