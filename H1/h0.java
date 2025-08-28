package H1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

public final class h0 extends AnimatorListenerAdapter implements H, a {
    public final View b;
    public final int c;
    public final ViewGroup d;
    public final boolean e;
    public boolean f;
    public boolean g;

    public h0(View view0, int v) {
        super();
        this.g = false;
        this.b = view0;
        this.c = v;
        this.d = (ViewGroup)view0.getParent();
        this.e = true;
        this.a(true);
    }

    public final void a(boolean z) {
        if(this.e && this.f != z) {
            ViewGroup viewGroup0 = this.d;
            if(viewGroup0 != null) {
                this.f = z;
                B.c(viewGroup0, z);
            }
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.g = true;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        if(!this.g) {
            Z.a.setTransitionVisibility(this.b, this.c);
            ViewGroup viewGroup0 = this.d;
            if(viewGroup0 != null) {
                viewGroup0.invalidate();
            }
        }
        this.a(false);
    }

    @Override  // android.animation.AnimatorListenerAdapter, H1.a
    public void onAnimationPause(Animator animator0) {
        if(!this.g) {
            Z.a.setTransitionVisibility(this.b, this.c);
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.AnimatorListenerAdapter, H1.a
    public void onAnimationResume(Animator animator0) {
        if(!this.g) {
            Z.a.setTransitionVisibility(this.b, 0);
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
    }

    @Override  // H1.H
    public void onTransitionCancel(I i0) {
    }

    @Override  // H1.H
    public void onTransitionEnd(I i0) {
        if(!this.g) {
            Z.a.setTransitionVisibility(this.b, this.c);
            ViewGroup viewGroup0 = this.d;
            if(viewGroup0 != null) {
                viewGroup0.invalidate();
            }
        }
        this.a(false);
        i0.removeListener(this);
    }

    @Override  // H1.H
    public void onTransitionPause(I i0) {
        this.a(false);
    }

    @Override  // H1.H
    public void onTransitionResume(I i0) {
        this.a(true);
    }

    @Override  // H1.H
    public void onTransitionStart(I i0) {
    }
}

