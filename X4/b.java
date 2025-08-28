package X4;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import com.airbnb.lottie.C;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.o;
import com.kakao.kphotopicker.PickerFragment;
import f4.c;
import t2.e;
import v5.l;

public final class b implements ValueAnimator.AnimatorUpdateListener {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        switch(this.b) {
            case 0: {
                ((d)this.c).getClass();
                float f1 = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((d)this.c).j.setAlpha(((int)(255.0f * f1)));
                ((d)this.c).y = f1;
                return;
            }
            case 1: {
                C c0 = (C)this.c;
                if(c0.getAsyncUpdatesEnabled()) {
                    c0.invalidateSelf();
                    return;
                }
                e e0 = c0.s;
                if(e0 != null) {
                    e0.setProgress(c0.c.getAnimatedValueAbsolute());
                }
                return;
            }
            case 2: {
                PickerFragment.t(((PickerFragment)this.c), valueAnimator0);
                return;
            }
            case 3: {
                ((c)this.c).getClass();
                ((c)this.c).F = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((c)this.c).invalidate(((c)this.c).b);
                return;
            }
            case 4: {
                float f2 = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((ClippableRoundedCornerLayout)this.c).updateCornerRadius(f2);
                return;
            }
            case 5: {
                float f3 = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((n.b)this.c).setProgress(f3);
                return;
            }
            case 6: {
                float f4 = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((o)this.c).setProgress(f4);
                return;
            }
            default: {
                ((l)this.c).getClass();
                float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
                ((l)this.c).d.setAlpha(f);
            }
        }
    }
}

