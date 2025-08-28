package w2;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator.AnimatorPauseListener;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class a extends ValueAnimator {
    public final CopyOnWriteArraySet b;
    public final CopyOnWriteArraySet c;
    public final CopyOnWriteArraySet d;

    public a() {
        super();
        this.b = new CopyOnWriteArraySet();
        this.c = new CopyOnWriteArraySet();
        this.d = new CopyOnWriteArraySet();
    }

    public final void a(boolean z) {
        for(Object object0: this.c) {
            ((Animator.AnimatorListener)object0).onAnimationEnd(this, z);
        }
    }

    @Override  // android.animation.Animator
    public void addListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.c.add(animator$AnimatorListener0);
    }

    @Override  // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animator$AnimatorPauseListener0) {
        this.d.add(animator$AnimatorPauseListener0);
    }

    @Override  // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
        this.b.add(valueAnimator$AnimatorUpdateListener0);
    }

    public final void b() {
        for(Object object0: this.b) {
            ((ValueAnimator.AnimatorUpdateListener)object0).onAnimationUpdate(this);
        }
    }

    @Override  // android.animation.ValueAnimator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override  // android.animation.Animator
    public void removeAllListeners() {
        this.c.clear();
    }

    @Override  // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.b.clear();
    }

    @Override  // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.c.remove(animator$AnimatorListener0);
    }

    @Override  // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animator$AnimatorPauseListener0) {
        this.d.remove(animator$AnimatorPauseListener0);
    }

    @Override  // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
        this.b.remove(valueAnimator$AnimatorUpdateListener0);
    }

    @Override  // android.animation.ValueAnimator
    public Animator setDuration(long v) {
        return this.setDuration(v);
    }

    @Override  // android.animation.ValueAnimator
    public ValueAnimator setDuration(long v) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override  // android.animation.ValueAnimator
    public void setInterpolator(TimeInterpolator timeInterpolator0) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override  // android.animation.ValueAnimator
    public void setStartDelay(long v) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }
}

