package r;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.d;

public final class U implements ViewTreeObserver.OnGlobalLayoutListener {
    public final d b;

    public U(d d0) {
        super();
        this.b = d0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        d d0 = this.b;
        if(!d0.getInternalPopup().isShowing()) {
            int v = d0.getTextDirection();
            int v1 = d0.getTextAlignment();
            d0.g.show(v, v1);
        }
        ViewTreeObserver viewTreeObserver0 = d0.getViewTreeObserver();
        if(viewTreeObserver0 != null) {
            viewTreeObserver0.removeOnGlobalLayoutListener(this);
        }
    }
}

