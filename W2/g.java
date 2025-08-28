package w2;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator.AnimatorPauseListener;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import com.airbnb.lottie.c;
import com.airbnb.lottie.j;

public final class g extends a implements Choreographer.FrameCallback {
    public float e;
    public boolean f;
    public long g;
    public float h;
    public float i;
    public int j;
    public float k;
    public float l;
    public j m;
    public boolean n;
    public boolean o;

    public g() {
        super();
        this.e = 1.0f;
        this.f = false;
        this.g = 0L;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0;
        this.k = -2147483648.0f;
        this.l = 2147483648.0f;
        this.n = false;
        this.o = false;
    }

    public final boolean c() {
        return this.getSpeed() < 0.0f;
    }

    @Override  // android.animation.ValueAnimator
    public void cancel() {
        for(Object object0: this.c) {
            ((Animator.AnimatorListener)object0).onAnimationCancel(this);
        }
        this.a(this.c());
        this.e(true);
    }

    public void clearComposition() {
        this.m = null;
        this.k = -2147483648.0f;
        this.l = 2147483648.0f;
    }

    public final void d() {
        if(this.isRunning()) {
            this.e(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        this.d();
        if(this.m != null && this.isRunning()) {
            if(c.isTraceEnabled()) {
                c.beginSection("LottieValueAnimator#doFrame");
            }
            float f = ((float)(this.g == 0L ? 0L : v - this.g)) / (this.m == null ? 3.402823E+38f : 1000000000.0f / this.m.getFrameRate() / Math.abs(this.e));
            float f1 = this.h;
            if(this.c()) {
                f = -f;
            }
            float f2 = f1 + f;
            boolean z = i.contains(f2, this.getMinFrame(), this.getMaxFrame());
            float f3 = this.h;
            float f4 = i.clamp(f2, this.getMinFrame(), this.getMaxFrame());
            this.h = f4;
            if(this.o) {
                f4 = (float)Math.floor(f4);
            }
            this.i = f4;
            this.g = v;
            if(!this.o || this.h != f3) {
                this.b();
            }
            if(!z) {
                if(this.getRepeatCount() == -1 || this.j < this.getRepeatCount()) {
                    for(Object object0: this.c) {
                        ((Animator.AnimatorListener)object0).onAnimationRepeat(this);
                    }
                    ++this.j;
                    if(this.getRepeatMode() == 2) {
                        this.f = !this.f;
                        this.reverseAnimationSpeed();
                    }
                    else {
                        float f6 = this.c() ? this.getMaxFrame() : this.getMinFrame();
                        this.h = f6;
                        this.i = f6;
                    }
                    this.g = v;
                }
                else {
                    float f5 = this.e < 0.0f ? this.getMinFrame() : this.getMaxFrame();
                    this.h = f5;
                    this.i = f5;
                    this.e(true);
                    this.a(this.c());
                }
            }
            if(this.m != null && (this.i < this.k || this.i > this.l)) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", this.k, this.l, this.i));
            }
            if(c.isTraceEnabled()) {
                c.endSection("LottieValueAnimator#doFrame");
            }
        }
    }

    public final void e(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if(z) {
            this.n = false;
        }
    }

    public void endAnimation() {
        this.e(true);
        this.a(this.c());
    }

    @Override  // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        if(this.m == null) {
            return 0.0f;
        }
        return this.c() ? (this.getMaxFrame() - this.i) / (this.getMaxFrame() - this.getMinFrame()) : (this.i - this.getMinFrame()) / (this.getMaxFrame() - this.getMinFrame());
    }

    @Override  // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return this.getAnimatedValueAbsolute();
    }

    public float getAnimatedValueAbsolute() {
        return this.m == null ? 0.0f : (this.i - this.m.getStartFrame()) / (this.m.getEndFrame() - this.m.getStartFrame());
    }

    @Override  // android.animation.ValueAnimator
    public long getDuration() {
        return this.m == null ? 0L : ((long)this.m.getDuration());
    }

    public float getFrame() {
        return this.i;
    }

    public float getMaxFrame() {
        j j0 = this.m;
        if(j0 == null) {
            return 0.0f;
        }
        return this.l == 2147483648.0f ? j0.getEndFrame() : this.l;
    }

    public float getMinFrame() {
        j j0 = this.m;
        if(j0 == null) {
            return 0.0f;
        }
        return this.k == -2147483648.0f ? j0.getStartFrame() : this.k;
    }

    public float getSpeed() {
        return this.e;
    }

    @Override  // android.animation.ValueAnimator
    public boolean isRunning() {
        return this.n;
    }

    public void pauseAnimation() {
        this.e(true);
        for(Object object0: this.d) {
            ((Animator.AnimatorPauseListener)object0).onAnimationPause(this);
        }
    }

    public void playAnimation() {
        this.n = true;
        boolean z = this.c();
        for(Object object0: this.c) {
            ((Animator.AnimatorListener)object0).onAnimationStart(this, z);
        }
        this.setFrame(((float)(((int)(this.c() ? this.getMaxFrame() : this.getMinFrame())))));
        this.g = 0L;
        this.j = 0;
        this.d();
    }

    public void resumeAnimation() {
        this.n = true;
        this.d();
        this.g = 0L;
        if(this.c() && this.getFrame() == this.getMinFrame()) {
            this.setFrame(this.getMaxFrame());
        }
        else if(!this.c() && this.getFrame() == this.getMaxFrame()) {
            this.setFrame(this.getMinFrame());
        }
        for(Object object0: this.d) {
            ((Animator.AnimatorPauseListener)object0).onAnimationResume(this);
        }
    }

    public void reverseAnimationSpeed() {
        this.setSpeed(-this.getSpeed());
    }

    public void setComposition(j j0) {
        boolean z = this.m == null;
        this.m = j0;
        if(z) {
            this.setMinAndMaxFrames(Math.max(this.k, j0.getStartFrame()), Math.min(this.l, j0.getEndFrame()));
        }
        else {
            this.setMinAndMaxFrames(((float)(((int)j0.getStartFrame()))), ((float)(((int)j0.getEndFrame()))));
        }
        float f = this.i;
        this.i = 0.0f;
        this.h = 0.0f;
        this.setFrame(((float)(((int)f))));
        this.b();
    }

    public void setFrame(float f) {
        if(this.h == f) {
            return;
        }
        float f1 = i.clamp(f, this.getMinFrame(), this.getMaxFrame());
        this.h = f1;
        if(this.o) {
            f1 = (float)Math.floor(f1);
        }
        this.i = f1;
        this.g = 0L;
        this.b();
    }

    public void setMaxFrame(float f) {
        this.setMinAndMaxFrames(this.k, f);
    }

    public void setMinAndMaxFrames(float f, float f1) {
        if(f > f1) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f1 + ")");
        }
        float f2 = this.m == null ? -3.402823E+38f : this.m.getStartFrame();
        float f3 = this.m == null ? 3.402823E+38f : this.m.getEndFrame();
        float f4 = i.clamp(f, f2, f3);
        float f5 = i.clamp(f1, f2, f3);
        if(f4 != this.k || f5 != this.l) {
            this.k = f4;
            this.l = f5;
            this.setFrame(((float)(((int)i.clamp(this.i, f4, f5)))));
        }
    }

    public void setMinFrame(int v) {
        this.setMinAndMaxFrames(((float)v), ((float)(((int)this.l))));
    }

    @Override  // android.animation.ValueAnimator
    public void setRepeatMode(int v) {
        super.setRepeatMode(v);
        if(v != 2 && this.f) {
            this.f = false;
            this.reverseAnimationSpeed();
        }
    }

    public void setSpeed(float f) {
        this.e = f;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.o = z;
    }
}

