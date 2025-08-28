package H1;

import android.view.View;

public final class n extends J {
    public final View b;

    public n(View view0) {
        this.b = view0;
        super();
    }

    @Override  // H1.J
    public void onTransitionEnd(I i0) {
        Z.a.setTransitionAlpha(this.b, 1.0f);
        Z.a.clearNonTransitionAlpha(this.b);
        i0.removeListener(this);
    }
}

