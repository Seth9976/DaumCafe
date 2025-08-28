package Bb;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public final class t implements ViewTreeObserver.OnGlobalLayoutListener {
    public final v b;

    public t(v v0) {
        super();
        this.b = v0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        v v0 = this.b;
        v0.f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if(v0.f.getVisibility() == 0) {
            v0.f.getHitRect(v0.i);
            v0.g.setImageByVisibility(v0.i);
        }
    }
}

