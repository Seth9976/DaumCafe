package k5;

import O4.d;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import k1.b;

public final class j extends a {
    public final float g;
    public final float h;

    public j(View view0) {
        super(view0);
        Resources resources0 = view0.getResources();
        this.g = resources0.getDimension(d.m3_back_progress_bottom_container_max_scale_x_distance);
        this.h = resources0.getDimension(d.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet b() {
        AnimatorSet animatorSet0 = new AnimatorSet();
        View view0 = this.b;
        animatorSet0.playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view0, View.SCALE_Y, new float[]{1.0f})});
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                animatorSet0.playTogether(new Animator[]{ObjectAnimator.ofFloat(((ViewGroup)view0).getChildAt(v), View.SCALE_Y, new float[]{1.0f})});
            }
        }
        animatorSet0.setInterpolator(new b());
        return animatorSet0;
    }

    public void cancelBackProgress() {
        if(this.a() == null) {
            return;
        }
        AnimatorSet animatorSet0 = this.b();
        animatorSet0.setDuration(((long)this.e));
        animatorSet0.start();
    }

    public void finishBackProgressNotPersistent(androidx.activity.d d0, Animator.AnimatorListener animator$AnimatorListener0) {
        float f = (float)this.b.getHeight();
        float[] arr_f = {this.b.getScaleY() * f};
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(this.b, View.TRANSLATION_Y, arr_f);
        objectAnimator0.setInterpolator(new b());
        objectAnimator0.setDuration(((long)P4.a.lerp(this.c, this.d, d0.getProgress())));
        objectAnimator0.addListener(new i(this));
        if(animator$AnimatorListener0 != null) {
            objectAnimator0.addListener(animator$AnimatorListener0);
        }
        objectAnimator0.start();
    }

    public void finishBackProgressPersistent(androidx.activity.d d0, Animator.AnimatorListener animator$AnimatorListener0) {
        AnimatorSet animatorSet0 = this.b();
        animatorSet0.setDuration(((long)P4.a.lerp(this.c, this.d, d0.getProgress())));
        if(animator$AnimatorListener0 != null) {
            animatorSet0.addListener(animator$AnimatorListener0);
        }
        animatorSet0.start();
    }

    public void startBackProgress(androidx.activity.d d0) {
        this.f = d0;
    }

    public void updateBackProgress(float f) {
        float f1 = this.a.getInterpolation(f);
        View view0 = this.b;
        float f2 = (float)view0.getWidth();
        float f3 = (float)view0.getHeight();
        if(f2 > 0.0f && f3 > 0.0f) {
            float f4 = P4.a.lerp(0.0f, this.g / f2, f1);
            float f5 = P4.a.lerp(0.0f, this.h / f3, f1);
            view0.setScaleX(1.0f - f4);
            view0.setPivotY(f3);
            view0.setScaleY(1.0f - f5);
            if(view0 instanceof ViewGroup) {
                for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                    View view1 = ((ViewGroup)view0).getChildAt(v);
                    view1.setPivotY(((float)(-view1.getTop())));
                    view1.setScaleY((1.0f - f5 == 0.0f ? 1.0f : (1.0f - f4) / (1.0f - f5)));
                }
            }
        }
    }

    public void updateBackProgress(androidx.activity.d d0) {
        if(this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.activity.d d1 = this.f;
        this.f = d0;
        if(d1 == null) {
            return;
        }
        this.updateBackProgress(d0.getProgress());
    }
}

