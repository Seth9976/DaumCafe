package r;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow.OnDismissListener;

public final class a0 implements PopupWindow.OnDismissListener {
    public final Z b;
    public final b0 c;

    public a0(b0 b00, Z z0) {
        super();
        this.c = b00;
        this.b = z0;
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver0 = this.c.N.getViewTreeObserver();
        if(viewTreeObserver0 != null) {
            viewTreeObserver0.removeGlobalOnLayoutListener(this.b);
        }
    }
}

