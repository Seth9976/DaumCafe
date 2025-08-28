package androidx.compose.ui.graphics;

import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.PathDashPathEffect.Style;
import android.graphics.PathDashPathEffect;
import android.graphics.PathEffect;
import kotlin.jvm.internal.A;

public abstract class t {
    public static final W0 actualChainPathEffect(W0 w00, W0 w01) {
        A.checkNotNull(w00, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        PathEffect pathEffect0 = ((s)w00).getNativePathEffect();
        A.checkNotNull(w01, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return new s(new ComposePathEffect(pathEffect0, ((s)w01).getNativePathEffect()));
    }

    public static final W0 actualCornerPathEffect(float f) {
        return new s(new CornerPathEffect(f));
    }

    public static final W0 actualDashPathEffect(float[] arr_f, float f) {
        return new s(new DashPathEffect(arr_f, f));
    }

    public static final W0 actualStampedPathEffect-7aD1DOk(U0 u00, float f, float f1, int v) {
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return new s(new PathDashPathEffect(((r)u00).getInternalPath(), f, f1, t.toAndroidPathDashPathEffectStyle-oQv6xUo(v)));
    }

    public static final PathEffect asAndroidPathEffect(W0 w00) {
        A.checkNotNull(w00, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((s)w00).getNativePathEffect();
    }

    public static final PathDashPathEffect.Style toAndroidPathDashPathEffectStyle-oQv6xUo(int v) {
        y1 y10 = z1.Companion;
        if(z1.equals-impl0(v, y10.getMorph-Ypspkwk())) {
            return PathDashPathEffect.Style.MORPH;
        }
        if(z1.equals-impl0(v, y10.getRotate-Ypspkwk())) {
            return PathDashPathEffect.Style.ROTATE;
        }
        return z1.equals-impl0(v, y10.getTranslate-Ypspkwk()) ? PathDashPathEffect.Style.TRANSLATE : PathDashPathEffect.Style.TRANSLATE;
    }

    public static final W0 toComposePathEffect(PathEffect pathEffect0) {
        return new s(pathEffect0);
    }
}

