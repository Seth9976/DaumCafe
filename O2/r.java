package o2;

import java.util.List;
import w2.i;
import x2.a;
import x2.c;
import x2.d;

public final class r extends m {
    public final d i;

    public r(List list0) {
        super(list0);
        this.i = new d();
    }

    @Override  // o2.f
    public Object getValue(a a0, float f) {
        return this.getValue(a0, f);
    }

    public d getValue(a a0, float f) {
        Object object0 = a0.startValue;
        if(object0 != null) {
            Object object1 = a0.endValue;
            if(object1 != null) {
                c c0 = this.e;
                if(c0 != null) {
                    float f1 = (float)a0.endFrame;
                    float f2 = this.d();
                    d d0 = (d)c0.getValueInternal(a0.startFrame, f1, ((d)object0), ((d)object1), f, f2, this.getProgress());
                    if(d0 != null) {
                        return d0;
                    }
                }
                float f3 = i.lerp(((d)object0).getScaleX(), ((d)object1).getScaleX(), f);
                float f4 = i.lerp(((d)object0).getScaleY(), ((d)object1).getScaleY(), f);
                this.i.set(f3, f4);
                return this.i;
            }
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}

