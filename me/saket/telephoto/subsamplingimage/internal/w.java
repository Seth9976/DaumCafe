package me.saket.telephoto.subsamplingimage.internal;

import android.graphics.Matrix;
import androidx.compose.ui.graphics.A0;
import g0.B;
import g0.u;
import g0.x;
import g0.y;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public abstract class w {
    public static final float[] a;
    public static final float[] b;
    public static final l c;

    static {
        w.a = new float[8];
        w.b = new float[8];
        w.c = n.lazy(LazyThreadSafetyMode.NONE, RotationKt.matrix.2.INSTANCE);
    }

    public static final Matrix access$getMatrix() {
        return (Matrix)w.c.getValue();
    }

    public static final Matrix createRotationMatrix(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        A0 a00 = m0.getBitmap();
        if(a00 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        w.access$getMatrix().reset();
        float[] arr_f = w.a;
        int v = ((androidx.compose.ui.graphics.l)a00).getWidth();
        int v1 = ((androidx.compose.ui.graphics.l)a00).getWidth();
        int v2 = ((androidx.compose.ui.graphics.l)a00).getHeight();
        int v3 = ((androidx.compose.ui.graphics.l)a00).getHeight();
        arr_f[0] = 0.0f;
        arr_f[1] = 0.0f;
        arr_f[2] = (float)v;
        arr_f[3] = 0.0f;
        arr_f[4] = (float)v1;
        arr_f[5] = (float)v2;
        arr_f[6] = 0.0f;
        arr_f[7] = (float)v3;
        switch(v.$EnumSwitchMapping$0[m0.getOrientation().ordinal()]) {
            case 1: {
                float[] arr_f1 = w.b;
                arr_f1[0] = (float)m0.getBounds().getLeft();
                arr_f1[1] = (float)m0.getBounds().getTop();
                arr_f1[2] = (float)m0.getBounds().getRight();
                arr_f1[3] = (float)m0.getBounds().getTop();
                arr_f1[4] = (float)m0.getBounds().getRight();
                arr_f1[5] = (float)m0.getBounds().getBottom();
                arr_f1[6] = (float)m0.getBounds().getLeft();
                arr_f1[7] = (float)m0.getBounds().getBottom();
                break;
            }
            case 2: {
                float[] arr_f2 = w.b;
                arr_f2[0] = (float)m0.getBounds().getRight();
                arr_f2[1] = (float)m0.getBounds().getTop();
                arr_f2[2] = (float)m0.getBounds().getRight();
                arr_f2[3] = (float)m0.getBounds().getBottom();
                arr_f2[4] = (float)m0.getBounds().getLeft();
                arr_f2[5] = (float)m0.getBounds().getBottom();
                arr_f2[6] = (float)m0.getBounds().getLeft();
                arr_f2[7] = (float)m0.getBounds().getTop();
                break;
            }
            case 3: {
                float[] arr_f3 = w.b;
                arr_f3[0] = (float)m0.getBounds().getRight();
                arr_f3[1] = (float)m0.getBounds().getBottom();
                arr_f3[2] = (float)m0.getBounds().getLeft();
                arr_f3[3] = (float)m0.getBounds().getBottom();
                arr_f3[4] = (float)m0.getBounds().getLeft();
                arr_f3[5] = (float)m0.getBounds().getTop();
                arr_f3[6] = (float)m0.getBounds().getRight();
                arr_f3[7] = (float)m0.getBounds().getTop();
                break;
            }
            case 4: {
                float[] arr_f4 = w.b;
                arr_f4[0] = (float)m0.getBounds().getLeft();
                arr_f4[1] = (float)m0.getBounds().getBottom();
                arr_f4[2] = (float)m0.getBounds().getLeft();
                arr_f4[3] = (float)m0.getBounds().getTop();
                arr_f4[4] = (float)m0.getBounds().getRight();
                arr_f4[5] = (float)m0.getBounds().getTop();
                arr_f4[6] = (float)m0.getBounds().getRight();
                arr_f4[7] = (float)m0.getBounds().getBottom();
            }
        }
        w.access$getMatrix().setPolyToPoly(w.a, 0, w.b, 0, 4);
        return w.access$getMatrix();
    }

    public static final x rotateBy(x x0, int v, x x1) {
        long v1;
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(x1, "unRotatedParent");
        switch(v) {
            case -270: 
            case 90: {
                long v7 = x1.getBottomLeft-nOcc-ac();
                long v8 = x0.getBottomLeft-nOcc-ac();
                long v9 = g0.v.IntOffset(u.getX-impl(v7) - u.getX-impl(v8), u.getY-impl(v7) - u.getY-impl(v8));
                v1 = g0.v.IntOffset(u.getX-impl(g0.v.IntOffset(u.getY-impl(v9), u.getX-impl(v9))), -u.getY-impl(g0.v.IntOffset(u.getY-impl(v9), u.getX-impl(v9))));
                break;
            }
            case -180: 
            case 180: {
                long v5 = x1.getBottomRight-nOcc-ac();
                long v6 = x0.getBottomRight-nOcc-ac();
                v1 = g0.v.IntOffset(u.getX-impl(v5) - u.getX-impl(v6), u.getY-impl(v5) - u.getY-impl(v6));
                break;
            }
            case -90: 
            case 270: {
                long v2 = x1.getTopRight-nOcc-ac();
                long v3 = x0.getTopRight-nOcc-ac();
                long v4 = g0.v.IntOffset(u.getX-impl(v2) - u.getX-impl(v3), u.getY-impl(v2) - u.getY-impl(v3));
                v1 = g0.v.IntOffset(-u.getX-impl(g0.v.IntOffset(u.getY-impl(v4), u.getX-impl(v4))), u.getY-impl(g0.v.IntOffset(u.getY-impl(v4), u.getX-impl(v4))));
                break;
            }
            case 0: 
            case 360: {
                v1 = x0.getTopLeft-nOcc-ac();
                break;
            }
            default: {
                throw new IllegalStateException(("unsupported orientation = " + v).toString());
            }
        }
        switch(v) {
            case -270: 
            case 90: {
                long v11 = x0.getSize-YbymL2g();
                return y.IntRect-VbeCjmY(v1, B.IntSize(g0.A.getHeight-impl(v11), g0.A.getWidth-impl(v11)));
            }
            case -180: 
            case 180: {
                return y.IntRect-VbeCjmY(v1, x0.getSize-YbymL2g());
            }
            case -90: 
            case 270: {
                long v10 = x0.getSize-YbymL2g();
                return y.IntRect-VbeCjmY(v1, B.IntSize(g0.A.getHeight-impl(v10), g0.A.getWidth-impl(v10)));
            }
            case 0: 
            case 360: {
                return y.IntRect-VbeCjmY(v1, x0.getSize-YbymL2g());
            }
            default: {
                throw new IllegalStateException(("unsupported orientation = " + v).toString());
            }
        }
    }
}

