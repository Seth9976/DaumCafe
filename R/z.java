package r;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public final class Z implements ViewTreeObserver.OnGlobalLayoutListener {
    public final b0 b;

    public Z(b0 b00) {
        super();
        this.b = b00;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        b0 b00 = this.b;
        b00.getClass();
        if(b00.N.isAttachedToWindow() && b00.N.getGlobalVisibleRect(b00.L)) {
            b00.c();
            b0.b(b00);
            return;
        }
        b00.dismiss();
    }
}

