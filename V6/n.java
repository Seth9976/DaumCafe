package V6;

import B6.c;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

public final class n implements ValueAnimator.AnimatorUpdateListener {
    public final int b;
    public final p c;

    public n(p p0, int v) {
        this.b = v;
        this.c = p0;
        super();
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        switch(this.b) {
            case 0: {
                this.c.getClass();
                GradientDrawable gradientDrawable0 = new GradientDrawable();
                gradientDrawable0.setCornerRadius(((float)this.c.a.getResources().getDimensionPixelSize(c.emoticon_tab_trash_corner)));
                gradientDrawable0.setColor(((int)(((Integer)valueAnimator0.getAnimatedValue()))));
                this.c.d.setBackground(gradientDrawable0);
                return;
            }
            case 1: {
                this.c.getClass();
                GradientDrawable gradientDrawable1 = new GradientDrawable();
                gradientDrawable1.setCornerRadius(((float)this.c.a.getResources().getDimensionPixelSize(c.emoticon_tab_trash_corner)));
                gradientDrawable1.setColor(((int)(((Integer)valueAnimator0.getAnimatedValue()))));
                this.c.d.setBackground(gradientDrawable1);
                return;
            }
            default: {
                this.c.getClass();
                Integer integer0 = (Integer)valueAnimator0.getAnimatedValue();
                this.c.d.getLayoutParams().width = (int)integer0;
                this.c.d.getLayoutParams().height = (int)integer0;
                this.c.d.requestLayout();
            }
        }
    }
}

