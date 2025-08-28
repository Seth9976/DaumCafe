package G1;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class k extends Animation {
    public final p b;

    public k(p p0) {
        this.b = p0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        this.b.setTargetOffsetTopAndBottom(this.b.w + ((int)(((float)((this.b.J ? this.b.z : this.b.z - Math.abs(this.b.y)) - this.b.w)) * f)) - this.b.u.getTop());
        this.b.B.setArrowScale(1.0f - f);
    }
}

