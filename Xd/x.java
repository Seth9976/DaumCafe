package xd;

import P7.d;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseArray;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class x {
    public static final int $stable = 0;
    public static final x INSTANCE = null;
    public static final int LEFT_BOTTOM_3 = 2;
    public static final int LEFT_TOP_2 = 1;
    public static final int RIGHT_BEHIND = 4;
    public static final int RIGHT_BOTTOM_3 = 3;
    public static final int WHOLE;
    public static final SparseArray a;
    public static final PointF[] b;
    public static final PointF[] c;
    public static final PointF[] d;
    public static final PointF[] e;
    public static final PointF[] f;
    public static final PointF[] g;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        x.a = new SparseArray();
        x.b = new PointF[]{new PointF(5.029533f, 29.660559f), new PointF(7.855174f, 27.023523f), new PointF(9.0f, 22.659832f), new PointF(9.0f, 16.0f), new PointF(9.0f, 9.340168f), new PointF(7.855174f, 4.976478f), new PointF(5.029533f, 2.339442f), new PointF(7.543037f, 0.695258f), new PointF(11.115303f, 0.0f), new PointF(16.0f, 0.0f), new PointF(27.884445f, 0.0f), new PointF(32.0f, 4.115556f), new PointF(32.0f, 16.0f), new PointF(32.0f, 27.884445f), new PointF(27.884445f, 32.0f), new PointF(16.0f, 32.0f), new PointF(11.115303f, 32.0f), new PointF(7.543037f, 31.304743f), new PointF(5.029533f, 29.660559f)};
        x.c = new PointF[]{new PointF(383.81601f, 206.345001f), new PointF(270.334991f, 215.990005f), new PointF(215.891006f, 271.21701f), new PointF(206.341003f, 383.81601f), new PointF(201.667999f, 383.938995f), new PointF(196.888f, 383.998993f), new PointF(192.0f, 383.998993f), new PointF(50.667f, 383.998993f), new PointF(0.0f, 333.332001f), new PointF(0.0f, 191.998993f), new PointF(0.0f, 55.999001f), new PointF(50.666698f, -0.001f), new PointF(192.0f, -0.001f), new PointF(333.333008f, -0.001f), new PointF(384.0f, 50.665699f), new PointF(384.0f, 191.998993f), new PointF(384.0f, 196.889008f), new PointF(383.938995f, 201.669998f), new PointF(383.81601f, 206.343994f)};
        x.d = new PointF[]{new PointF(189.123001f, 0.0f), new PointF(221.468994f, 38.961601f), new PointF(273.006012f, 58.104301f), new PointF(347.337006f, 61.034401f), new PointF(330.268005f, 94.668198f), new PointF(322.234009f, 138.050003f), new PointF(322.234009f, 191.996994f), new PointF(322.234009f, 250.410004f), new PointF(330.997009f, 296.040985f), new PointF(350.0f, 330.368988f), new PointF(320.604004f, 368.401001f), new PointF(270.14801f, 384.001007f), new PointF(191.806f, 384.001007f), new PointF(50.616001f, 384.001007f), new PointF(0.0f, 333.333008f), new PointF(0.0f, 191.998001f), new PointF(0.0f, 56.860001f), new PointF(49.973801f, 0.71f), new PointF(189.123001f, 0.001f)};
        x.e = new PointF[]{new PointF(384.0f, 191.996994f)};
        x.f = new PointF[]{new PointF(194.686005f, 0.0f), new PointF(333.976013f, 0.642036f), new PointF(384.0f, 51.560299f), new PointF(384.0f, 191.996994f), new PointF(384.0f, 333.333008f), new PointF(333.333008f, 384.0f), new PointF(192.0f, 384.0f), new PointF(50.667f, 384.0f), new PointF(0.0f, 333.333008f), new PointF(0.0f, 191.996994f), new PointF(0.0f, 134.912003f), new PointF(8.92644f, 91.920998f), new PointF(29.737301f, 61.25f), new PointF(107.690002f, 59.205299f), new PointF(161.362f, 40.099098f), new PointF(194.686005f, -0.0002f)};
        x.g = new PointF[]{new PointF(270.0f, 540.0f), new PointF(71.250999f, 540.0f), new PointF(0.0f, 468.753998f), new PointF(0.0f, 270.0f), new PointF(0.0f, 71.251099f), new PointF(71.251099f, 0.0f), new PointF(270.0f, 0.0f), new PointF(468.753998f, 0.0f), new PointF(540.0f, 71.251099f), new PointF(540.0f, 270.0f), new PointF(540.0f, 468.753998f), new PointF(468.753998f, 540.0f), new PointF(270.0f, 540.0f)};
        x.$stable = 8;
    }

    public static final Path getScaledPath(int v, int v1) {
        Matrix matrix0 = new Matrix();
        RectF rectF0 = new RectF();
        Path path0 = new Path();
        path0.set(x.getSquircleProfilePath(0));
        path0.computeBounds(rectF0, true);
        float f = (float)Math.min(v, v1);
        matrix0.setScale(f / rectF0.width(), f / rectF0.height());
        path0.close();
        path0.transform(matrix0);
        return path0;
    }

    public static final Path getSquircleProfilePath(int v) {
        PointF[] arr_pointF;
        SparseArray sparseArray0 = x.a;
        Object object0 = sparseArray0.get(v);
        if(object0 == null) {
            x.INSTANCE.getClass();
            switch(v) {
                case 1: {
                    arr_pointF = x.c;
                    break;
                }
                case 2: {
                    arr_pointF = x.d;
                    break;
                }
                case 3: {
                    arr_pointF = x.f;
                    break;
                }
                case 4: {
                    arr_pointF = x.b;
                    break;
                }
                default: {
                    arr_pointF = x.g;
                }
            }
            Path path0 = new Path();
            path0.moveTo(arr_pointF[0].x, arr_pointF[0].y);
            int v2 = d.getProgressionLastElement(1, b0.getLastIndex(arr_pointF), 3);
            if(1 <= v2) {
                for(int v1 = 1; true; v1 += 3) {
                    PointF pointF0 = arr_pointF[v1];
                    PointF pointF1 = arr_pointF[v1 + 1];
                    PointF pointF2 = arr_pointF[v1 + 2];
                    path0.cubicTo(pointF0.x, pointF0.y, pointF1.x, pointF1.y, pointF2.x, pointF2.y);
                    if(v1 == v2) {
                        break;
                    }
                }
            }
            if(v == 2) {
                path0.moveTo(x.e[0].x, x.e[0].y);
                path0.lineTo(x.e[0].x, x.e[0].y);
            }
            if(v == 4) {
                path0.moveTo(0.0f, 16.0f);
                path0.lineTo(0.0f, 16.0f);
            }
            path0.close();
            sparseArray0.put(v, path0);
            object0 = path0;
        }
        return (Path)object0;
    }

    public static final Path makeScale(Path path0, float f, float f1, float f2) {
        A.checkNotNullParameter(path0, "path");
        RectF rectF0 = new RectF();
        Matrix matrix0 = new Matrix();
        float f3 = Math.min(f, f1);
        path0.computeBounds(rectF0, true);
        matrix0.setScale(f3 / rectF0.width() * 100.0f / 100.0f, f3 / rectF0.height() * 100.0f / 100.0f);
        matrix0.postTranslate(f2, f2);
        path0.transform(matrix0);
        return path0;
    }
}

