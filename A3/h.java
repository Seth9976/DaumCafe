package a3;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.view.View;

public final class h {
    public final View a;
    public final AnimatorSet b;
    public final AnimatorSet c;
    public final float d;
    public final float e;

    public h(View view0, int v, int v1, float f, float f1, int v2) {
        super();
        this.a = view0;
        this.d = f;
        this.e = f1;
        AnimatorSet animatorSet0 = (AnimatorSet)AnimatorInflater.loadAnimator(view0.getContext(), v1);
        this.b = animatorSet0;
        animatorSet0.setStartDelay(((long)v2));
        animatorSet0.setTarget(view0);
        AnimatorSet animatorSet1 = (AnimatorSet)AnimatorInflater.loadAnimator(view0.getContext(), v);
        this.c = animatorSet1;
        animatorSet1.setTarget(view0);
        animatorSet0.addListener(new e(view0));
        this.a();
    }

    public final void a() {
        float f = (float)this.a.getMeasuredWidth();
        this.a.setPivotX(this.d * f);
        float f1 = (float)this.a.getMeasuredHeight();
        this.a.setPivotY(this.e * f1);
    }

    public void hide() {
        this.a();
        this.b.start();
    }

    public void show() {
        this.b.cancel();
        View view0 = this.a;
        if(view0.getVisibility() == 4) {
            view0.setVisibility(0);
            this.a();
            this.c.start();
        }
    }
}

