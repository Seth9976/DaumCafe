package i5;

import android.animation.Animator;

public final class r extends c {
    public final t g;

    public r(t t0, a a0) {
        this.g = t0;
        super(t0, a0);
    }

    @Override  // i5.c
    public int getDefaultMotionSpecResource() {
        return O4.a.mtrl_extended_fab_show_motion_spec;
    }

    @Override  // i5.c
    public void onAnimationEnd() {
        super.onAnimationEnd();
        this.g.v = 0;
    }

    @Override  // i5.c
    public void onAnimationStart(Animator animator0) {
        super.onAnimationStart(animator0);
        this.g.setVisibility(0);
        this.g.v = 2;
    }

    @Override  // i5.c
    public void onChange(q q0) {
        if(q0 != null) {
            q0.onShown(this.g);
        }
    }

    @Override  // i5.c
    public void performNow() {
        this.g.setVisibility(0);
        this.g.setAlpha(1.0f);
        this.g.setScaleY(1.0f);
        this.g.setScaleX(1.0f);
    }

    @Override  // i5.c
    public boolean shouldCancel() {
        return this.g.getVisibility() == 0 ? this.g.v != 1 : this.g.v == 2;
    }
}

