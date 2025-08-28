package T2;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import com.bumptech.glide.request.e;

public final class o implements View.OnAttachStateChangeListener {
    public final r b;

    public o(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        e e0 = this.b.getRequest();
        if(e0 != null && e0.isCleared()) {
            e0.begin();
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        r r0 = this.b;
        e e0 = r0.getRequest();
        if(e0 != null) {
            r0.f = true;
            e0.clear();
            r0.f = false;
        }
    }
}

