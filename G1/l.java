package G1;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class l extends Animation {
    public final p b;

    public l(p p0) {
        this.b = p0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        this.b.d(f);
    }
}

