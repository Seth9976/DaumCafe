package o2;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import x2.a;
import x2.c;

public final class p extends m {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public o m;

    public p(List list0) {
        super(list0);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    public PointF getValue(a a0, float f) {
        Path path0 = ((o)a0).h;
        if(path0 == null) {
            return (PointF)a0.startValue;
        }
        c c0 = this.e;
        if(c0 != null) {
            float f1 = (float)((o)a0).endFrame;
            PointF pointF0 = (PointF)((o)a0).endValue;
            float f2 = this.d();
            PointF pointF1 = (PointF)c0.getValueInternal(((o)a0).startFrame, f1, ((PointF)((o)a0).startValue), pointF0, f2, f, this.getProgress());
            if(pointF1 != null) {
                return pointF1;
            }
        }
        PathMeasure pathMeasure0 = this.l;
        if(this.m != ((o)a0)) {
            pathMeasure0.setPath(path0, false);
            this.m = (o)a0;
        }
        float f3 = pathMeasure0.getLength();
        float f4 = f * f3;
        float[] arr_f = this.k;
        pathMeasure0.getPosTan(f4, this.j, arr_f);
        PointF pointF2 = this.i;
        pointF2.set(this.j[0], this.j[1]);
        if(f4 < 0.0f) {
            pointF2.offset(arr_f[0] * f4, arr_f[1] * f4);
            return pointF2;
        }
        if(f4 > f3) {
            pointF2.offset(arr_f[0] * (f4 - f3), arr_f[1] * (f4 - f3));
        }
        return pointF2;
    }

    @Override  // o2.f
    public Object getValue(a a0, float f) {
        return this.getValue(a0, f);
    }
}

