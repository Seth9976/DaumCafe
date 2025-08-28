package i5;

import android.animation.Animator;

public final class p extends c {
    public boolean g;
    public final t h;

    public p(t t0, a a0) {
        this.h = t0;
        super(t0, a0);
    }

    @Override  // i5.c
    public int getDefaultMotionSpecResource() {
        return O4.a.mtrl_extended_fab_hide_motion_spec;
    }

    @Override  // i5.c
    public void onAnimationCancel() {
        super.onAnimationCancel();
        this.g = true;
    }

    @Override  // i5.c
    public void onAnimationEnd() {
        super.onAnimationEnd();
        t t0 = this.h;
        t0.v = 0;
        if(!this.g) {
            t0.setVisibility(8);
        }
    }

    @Override  // i5.c
    public void onAnimationStart(Animator animator0) {
        super.onAnimationStart(animator0);
        this.g = false;
        this.h.setVisibility(0);
        this.h.v = 1;
    }

    @Override  // i5.c
    public void onChange(q q0) {
        if(q0 != null) {
            q0.onHidden(this.h);
        }
    }

    @Override  // i5.c
    public void performNow() {
        this.h.setVisibility(8);
    }

    @Override  // i5.c
    public boolean shouldCancel() {
        return this.h.getVisibility() == 0 ? this.h.v == 1 : this.h.v != 2;
    }
}

