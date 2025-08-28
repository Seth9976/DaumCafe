package H0;

import android.graphics.Path;
import android.view.animation.Interpolator;

public abstract class b {
    public static Interpolator create(float f, float f1) {
        return a.a(f, f1);
    }

    public static Interpolator create(float f, float f1, float f2, float f3) {
        return a.b(f, f1, f2, f3);
    }

    public static Interpolator create(Path path0) {
        return a.c(path0);
    }
}

