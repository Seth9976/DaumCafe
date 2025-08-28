package dev.chrisbanes.haze;

import U7.a;
import W7.d;
import Z7.B;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w1;
import androidx.core.util.j;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public abstract class b {
    public static final l a;

    static {
        b.a = n.lazy(AndroidHazeNodeKt.pathPool.2.INSTANCE);
    }

    public static final void a(T t0, w1 w10, O.l l0, int v, a a0) {
        if(A.areEqual(w10, m1.getRectangleShape())) {
            t0.clipRect-mtrdD-E(l0, v);
            return;
        }
        j j0 = (j)b.a.getValue();
        U0 u00 = dev.chrisbanes.haze.l.acquireOrCreate(j0);
        try {
            if(!(u00 instanceof r)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            Path path0 = ((r)u00).getInternalPath();
            U0 u01 = (U0)a0.invoke();
            if(!(u01 instanceof r)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            path0.set(((r)u01).getInternalPath());
            path0.offset(l0.getLeft(), l0.getTop());
            t0.clipPath-mtrdD-E(u00, v);
        }
        catch(Throwable throwable0) {
            dev.chrisbanes.haze.l.releasePath(j0, u00);
            throw throwable0;
        }
        dev.chrisbanes.haze.l.releasePath(j0, u00);
    }

    public static final void access$clipShape-SI_Vg3w(T t0, w1 w10, O.l l0, int v, a a0) {
        b.a(t0, w10, l0, v, a0);
    }

    public static final j access$getPathPool() {
        return (j)b.a.getValue();
    }

    public static final Bitmap access$withAlpha(Bitmap bitmap0, float f) {
        Paint paint0 = new Paint();
        paint0.setAlpha(B.coerceIn(d.roundToInt(f * 255.0f), 0, 0xFF));
        Bitmap bitmap1 = Bitmap.createBitmap(bitmap0.getWidth(), bitmap0.getHeight(), Bitmap.Config.ARGB_8888);
        A.checkNotNullExpressionValue(bitmap1, "createBitmap(...)");
        new Canvas(bitmap1).drawBitmap(bitmap0, 0.0f, 0.0f, paint0);
        return bitmap1;
    }
}

