package ea;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import com.google.common.base.z;
import net.daum.android.cafe.activity.image.adapter.viewholder.PinchImageView;

public final class f extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final PinchImageView e;

    public f(PinchImageView pinchImageView0, RectF rectF0, RectF rectF1, long v) {
        this.e = pinchImageView0;
        super();
        float[] arr_f = new float[4];
        this.b = arr_f;
        float[] arr_f1 = new float[4];
        this.c = arr_f1;
        this.d = new float[4];
        this.setFloatValues(new float[]{0.0f, 1.0f});
        this.setDuration(v);
        this.addUpdateListener(this);
        arr_f[0] = rectF0.left;
        arr_f[1] = rectF0.top;
        arr_f[2] = rectF0.right;
        arr_f[3] = rectF0.bottom;
        arr_f1[0] = rectF1.left;
        arr_f1[1] = rectF1.top;
        arr_f1[2] = rectF1.right;
        arr_f1[3] = rectF1.bottom;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float[] arr_f;
        float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
        for(int v = 0; true; ++v) {
            arr_f = this.d;
            if(v >= 4) {
                break;
            }
            float f1 = this.b[v];
            arr_f[v] = z.a(this.c[v], f1, f, f1);
        }
        PinchImageView pinchImageView0 = this.e;
        if(pinchImageView0.h == null) {
            pinchImageView0.h = new RectF();
        }
        pinchImageView0.h.set(arr_f[0], arr_f[1], arr_f[2], arr_f[3]);
        pinchImageView0.invalidate();
    }
}

