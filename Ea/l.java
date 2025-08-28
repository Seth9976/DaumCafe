package ea;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.common.base.z;
import net.daum.android.cafe.activity.image.adapter.viewholder.PinchImageView;

public final class l extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final PinchImageView e;

    public l(PinchImageView pinchImageView0, Matrix matrix0, Matrix matrix1) {
        this(pinchImageView0, matrix0, matrix1, 200L);
    }

    public l(PinchImageView pinchImageView0, Matrix matrix0, Matrix matrix1, long v) {
        this.e = pinchImageView0;
        super();
        float[] arr_f = new float[9];
        this.b = arr_f;
        float[] arr_f1 = new float[9];
        this.c = arr_f1;
        this.d = new float[9];
        this.setFloatValues(new float[]{0.0f, 1.0f});
        this.setDuration(v);
        this.addUpdateListener(this);
        matrix0.getValues(arr_f);
        matrix1.getValues(arr_f1);
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float[] arr_f;
        float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
        for(int v = 0; true; ++v) {
            arr_f = this.d;
            if(v >= 9) {
                break;
            }
            float f1 = this.b[v];
            arr_f[v] = z.a(this.c[v], f1, f, f1);
        }
        this.e.g.setValues(arr_f);
        this.e.c();
        this.e.invalidate();
    }
}

