package ea;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import net.daum.android.cafe.activity.image.adapter.viewholder.PinchImageView;

public final class e extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] b;
    public final PinchImageView c;

    public e(PinchImageView pinchImageView0, float f, float f1) {
        this.c = pinchImageView0;
        super();
        this.setFloatValues(new float[]{0.0f, 1.0f});
        this.setDuration(1000000L);
        this.addUpdateListener(this);
        this.b = new float[]{f, f1};
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        boolean z = this.c.h(this.b[0], this.b[1]);
        float f = this.b[0] * 0.9f;
        this.b[0] = f;
        float f1 = this.b[1] * 0.9f;
        this.b[1] = f1;
        if(!z || g.getDistance(0.0f, 0.0f, f, f1) < 1.0f) {
            valueAnimator0.cancel();
        }
    }
}

