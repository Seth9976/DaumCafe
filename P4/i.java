package P4;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

public final class i {
    public final long a;
    public final long b;
    public final TimeInterpolator c;
    public int d;
    public int e;

    public i(long v, long v1) {
        super();
        this.c = null;
        this.d = 0;
        this.e = 1;
        this.a = v;
        this.b = v1;
    }

    public i(long v, long v1, TimeInterpolator timeInterpolator0) {
        super();
        this.d = 0;
        this.e = 1;
        this.a = v;
        this.b = v1;
        this.c = timeInterpolator0;
    }

    public void apply(Animator animator0) {
        animator0.setStartDelay(this.getDelay());
        animator0.setDuration(this.getDuration());
        animator0.setInterpolator(this.getInterpolator());
        if(animator0 instanceof ValueAnimator) {
            ((ValueAnimator)animator0).setRepeatCount(this.getRepeatCount());
            ((ValueAnimator)animator0).setRepeatMode(this.getRepeatMode());
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(this.getDelay() != ((i)object0).getDelay()) {
            return false;
        }
        if(this.getDuration() != ((i)object0).getDuration()) {
            return false;
        }
        if(this.getRepeatCount() != ((i)object0).getRepeatCount()) {
            return false;
        }
        return this.getRepeatMode() == ((i)object0).getRepeatMode() ? this.getInterpolator().getClass().equals(((i)object0).getInterpolator().getClass()) : false;
    }

    public long getDelay() {
        return this.a;
    }

    public long getDuration() {
        return this.b;
    }

    public TimeInterpolator getInterpolator() {
        return this.c == null ? a.FAST_OUT_SLOW_IN_INTERPOLATOR : this.c;
    }

    public int getRepeatCount() {
        return this.d;
    }

    public int getRepeatMode() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return this.getRepeatMode() + (this.getRepeatCount() + (this.getInterpolator().getClass().hashCode() + (((int)(this.getDelay() ^ this.getDelay() >>> 0x20)) * 0x1F + ((int)(this.getDuration() ^ this.getDuration() >>> 0x20))) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "\n" + i.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.getDelay() + " duration: " + this.getDuration() + " interpolator: " + this.getInterpolator().getClass() + " repeatCount: " + this.getRepeatCount() + " repeatMode: " + this.getRepeatMode() + "}\n";
    }
}

