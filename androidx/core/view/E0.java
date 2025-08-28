package androidx.core.view;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;

public final class e0 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public final View b;
    public ViewTreeObserver c;
    public final Runnable d;

    public e0(View view0, Runnable runnable0) {
        super();
        this.b = view0;
        this.c = view0.getViewTreeObserver();
        this.d = runnable0;
    }

    public static e0 add(View view0, Runnable runnable0) {
        if(view0 == null) {
            throw new NullPointerException("view == null");
        }
        if(runnable0 == null) {
            throw new NullPointerException("runnable == null");
        }
        e0 e00 = new e0(view0, runnable0);
        view0.getViewTreeObserver().addOnPreDrawListener(e00);
        view0.addOnAttachStateChangeListener(e00);
        return e00;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        this.removeListener();
        this.d.run();
        return true;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        this.c = view0.getViewTreeObserver();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        this.removeListener();
    }

    public void removeListener() {
        boolean z = this.c.isAlive();
        View view0 = this.b;
        if(z) {
            this.c.removeOnPreDrawListener(this);
        }
        else {
            view0.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view0.removeOnAttachStateChangeListener(this);
    }
}

