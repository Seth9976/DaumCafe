package H1;

import android.view.ViewGroup;

public final class k extends J {
    public boolean b;
    public final ViewGroup c;

    public k(ViewGroup viewGroup0) {
        this.c = viewGroup0;
        super();
        this.b = false;
    }

    @Override  // H1.J
    public void onTransitionCancel(I i0) {
        B.c(this.c, false);
        this.b = true;
    }

    @Override  // H1.J
    public void onTransitionEnd(I i0) {
        if(!this.b) {
            B.c(this.c, false);
        }
        i0.removeListener(this);
    }

    @Override  // H1.J
    public void onTransitionPause(I i0) {
        B.c(this.c, false);
    }

    @Override  // H1.J
    public void onTransitionResume(I i0) {
        B.c(this.c, true);
    }
}

