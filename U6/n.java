package U6;

import android.widget.PopupWindow.OnDismissListener;
import android.widget.PopupWindow;

public final class n implements PopupWindow.OnDismissListener {
    public final p b;
    public final PopupWindow c;

    public n(p p0, PopupWindow popupWindow0) {
        super();
        this.b = p0;
        this.c = popupWindow0;
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public final void onDismiss() {
        PopupWindow popupWindow0 = (PopupWindow)this.b.k.remove(this.c.getContentView());
    }
}

