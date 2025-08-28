package w2;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import n2.l;
import q2.a;
import q2.e;
import s2.n;

public final class i {
    public static final PointF a;

    static {
        i.a = new PointF();
    }

    public i() {
        super();
    }

    public static int a(float f, float f1) {
        int v = ((int)f) / ((int)f1);
        if((((int)f) ^ ((int)f1)) < 0 && ((int)f) % ((int)f1) != 0) {
            --v;
        }
        return ((int)f) - ((int)f1) * v;
    }

    public static PointF addPoints(PointF pointF0, PointF pointF1) {
        return new PointF(pointF0.x + pointF1.x, pointF0.y + pointF1.y);
    }

    public static double clamp(double f, double f1, double f2) {
        return Math.max(f1, Math.min(f2, f));
    }

    public static float clamp(float f, float f1, float f2) {
        return Math.max(f1, Math.min(f2, f));
    }

    public static int clamp(int v, int v1, int v2) {
        return Math.max(v1, Math.min(v2, v));
    }

    public static boolean contains(float f, float f1, float f2) {
        return f >= f1 && f <= f2;
    }

    public static void getPathFromData(n n0, Path path0) {
        path0.reset();
        PointF pointF0 = n0.getInitialPoint();
        path0.moveTo(pointF0.x, pointF0.y);
        PointF pointF1 = i.a;
        pointF1.set(pointF0.x, pointF0.y);
        for(int v = 0; v < n0.getCurves().size(); ++v) {
            a a0 = (a)n0.getCurves().get(v);
            PointF pointF2 = a0.getControlPoint1();
            PointF pointF3 = a0.getControlPoint2();
            PointF pointF4 = a0.getVertex();
            if(!pointF2.equals(pointF1) || !pointF3.equals(pointF4)) {
                path0.cubicTo(pointF2.x, pointF2.y, pointF3.x, pointF3.y, pointF4.x, pointF4.y);
            }
            else {
                path0.lineTo(pointF4.x, pointF4.y);
            }
            pointF1.set(pointF4.x, pointF4.y);
        }
        if(n0.isClosed()) {
            path0.close();
        }
    }

    public static double lerp(double f, double f1, double f2) {
        return (f1 - f) * f2 + f;
    }

    public static float lerp(float f, float f1, float f2) {
        return (f1 - f) * f2 + f;
    }

    public static int lerp(int v, int v1, float f) {
        return (int)(f * ((float)(v1 - v)) + ((float)v));
    }

    public static void resolveKeyPath(e e0, int v, List list0, e e1, l l0) {
        if(e0.fullyResolvesTo(l0.getName(), v)) {
            list0.add(e1.addKey(l0.getName()).resolve(l0));
        }
    }
}

