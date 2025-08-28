package o2;

import android.graphics.PointF;
import com.google.common.base.z;
import java.util.List;
import x2.a;
import x2.c;

public final class q extends m {
    public final PointF i;

    public q(List list0) {
        super(list0);
        this.i = new PointF();
    }

    @Override  // o2.f
    public final Object e(a a0, float f, float f1, float f2) {
        return this.f(a0, f, f1, f2);
    }

    public final PointF f(a a0, float f, float f1, float f2) {
        Object object0 = a0.startValue;
        if(object0 != null) {
            Object object1 = a0.endValue;
            if(object1 != null) {
                c c0 = this.e;
                if(c0 != null) {
                    float f3 = (float)a0.endFrame;
                    float f4 = this.d();
                    PointF pointF0 = (PointF)c0.getValueInternal(a0.startFrame, f3, ((PointF)object0), ((PointF)object1), f, f4, this.getProgress());
                    if(pointF0 != null) {
                        return pointF0;
                    }
                }
                float f5 = ((PointF)object0).x;
                float f6 = z.a(((PointF)object1).x, f5, f1, f5);
                float f7 = ((PointF)object0).y;
                this.i.set(f6, z.a(((PointF)object1).y, f7, f2, f7));
                return this.i;
            }
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    public PointF getValue(a a0, float f) {
        return this.f(a0, f, f, f);
    }

    @Override  // o2.f
    public Object getValue(a a0, float f) {
        return this.getValue(a0, f);
    }
}

