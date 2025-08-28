package androidx.compose.material3;

import U7.a;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public final class x0 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    public boolean b;
    public final View c;
    public final a d;

    public x0(View view0, a a0) {
        super();
        this.c = view0;
        this.d = a0;
        view0.addOnAttachStateChangeListener(this);
        if(!this.b && view0.isAttachedToWindow()) {
            view0.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.b = true;
        }
    }

    public final void dispose() {
        View view0 = this.c;
        if(this.b) {
            view0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.b = false;
        }
        view0.removeOnAttachStateChangeListener(this);
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.d.invoke();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        if(!this.b) {
            View view1 = this.c;
            if(view1.isAttachedToWindow()) {
                view1.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.b = true;
            }
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        if(this.b) {
            this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.b = false;
        }
    }
}

