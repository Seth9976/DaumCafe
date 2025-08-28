package G1;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class i extends Animation {
    public final int b;
    public final int c;
    public final p d;

    public i(p p0, int v, int v1) {
        this.d = p0;
        this.b = v;
        this.c = v1;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        this.d.B.setAlpha(((int)(((float)(this.c - this.b)) * f + ((float)this.b))));
    }
}

