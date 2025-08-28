package G1;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class m extends Animation {
    public final p b;

    public m(p p0) {
        this.b = p0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        this.b.setAnimationProgress(-this.b.x * f + this.b.x);
        this.b.d(f);
    }
}

