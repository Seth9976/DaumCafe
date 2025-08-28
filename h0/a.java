package H0;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

public abstract class a {
    public static Interpolator a(float f, float f1) {
        return new PathInterpolator(f, f1);
    }

    public static Interpolator b(float f, float f1, float f2, float f3) {
        return new PathInterpolator(f, f1, f2, f3);
    }

    public static Interpolator c(Path path0) {
        return new PathInterpolator(path0);
    }
}

