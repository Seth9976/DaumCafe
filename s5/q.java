package s5;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.google.android.material.internal.V;
import java.lang.ref.WeakReference;

public final class q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    public final WeakReference b;
    public final WeakReference c;

    public q(v v0, View view0) {
        super();
        this.b = new WeakReference(v0);
        this.c = new WeakReference(view0);
    }

    public final void a() {
        WeakReference weakReference0 = this.c;
        if(weakReference0.get() != null) {
            ((View)weakReference0.get()).removeOnAttachStateChangeListener(this);
            V.removeOnGlobalLayoutListener(((View)weakReference0.get()), this);
        }
        weakReference0.clear();
        this.b.clear();
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        WeakReference weakReference0 = this.b;
        if(weakReference0.get() == null) {
            this.a();
            return;
        }
        if(!((v)weakReference0.get()).n) {
            return;
        }
        ((v)weakReference0.get()).c();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        if(this.b.get() == null) {
            this.a();
            return;
        }
        V.addOnGlobalLayoutListener(view0, this);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        if(this.b.get() == null) {
            this.a();
            return;
        }
        V.removeOnGlobalLayoutListener(view0, this);
    }
}

