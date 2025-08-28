package androidx.recyclerview.widget;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator;

public abstract class m0 implements Animator.AnimatorListener {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final z1 f;
    public final int g;
    public final ValueAnimator h;
    public boolean i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public float n;

    public m0(z1 z10, int v, float f, float f1, float f2, float f3) {
        super();
        this.l = false;
        this.m = false;
        this.g = v;
        this.f = z10;
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.h = valueAnimator0;
        valueAnimator0.addUpdateListener(new l0(((f0)this)));
        valueAnimator0.setTarget(z10.itemView);
        valueAnimator0.addListener(this);
        this.setFraction(0.0f);
    }

    public void cancel() {
        this.h.cancel();
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        this.setFraction(1.0f);
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        if(!this.m) {
            this.f.setIsRecyclable(true);
        }
        this.m = true;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }

    public void setDuration(long v) {
        this.h.setDuration(v);
    }

    public void setFraction(float f) {
        this.n = f;
    }

    public void start() {
        this.f.setIsRecyclable(false);
        this.h.start();
    }

    public void update() {
        float f = this.b;
        float f1 = this.d;
        z1 z10 = this.f;
        this.j = Float.compare(f, f1) == 0 ? z10.itemView.getTranslationX() : (f1 - f) * this.n + f;
        float f2 = this.c;
        float f3 = this.e;
        if(f2 == f3) {
            this.k = z10.itemView.getTranslationY();
            return;
        }
        this.k = (f3 - f2) * this.n + f2;
    }
}

