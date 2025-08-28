package o2;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import x2.a;
import x2.c;

public final class t extends f {
    public final PointF i;
    public final PointF j;
    public final f k;
    public final f l;
    public c m;
    public c n;

    public t(f f0, f f1) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = new PointF();
        this.k = f0;
        this.l = f1;
        this.setProgress(this.getProgress());
    }

    public PointF getValue() {
        return this.getValue(null, 0.0f);
    }

    public final PointF getValue(a a0, float f) {
        Float float1;
        Float float0 = null;
        if(this.m == null) {
            float1 = null;
        }
        else {
            f f1 = this.k;
            a a1 = f1.a();
            if(a1 == null) {
                float1 = null;
            }
            else {
                float f2 = f1.c();
                float1 = (Float)this.m.getValueInternal(a1.startFrame, (a1.endFrame == null ? a1.startFrame : ((float)a1.endFrame)), ((Float)a1.startValue), ((Float)a1.endValue), f, f, f2);
            }
        }
        if(this.n != null) {
            f f3 = this.l;
            a a2 = f3.a();
            if(a2 != null) {
                float f4 = f3.c();
                float0 = (Float)this.n.getValueInternal(a2.startFrame, (a2.endFrame == null ? a2.startFrame : ((float)a2.endFrame)), ((Float)a2.startValue), ((Float)a2.endValue), f, f, f4);
            }
        }
        PointF pointF0 = this.i;
        PointF pointF1 = this.j;
        if(float1 == null) {
            pointF1.set(pointF0.x, 0.0f);
        }
        else {
            pointF1.set(((float)float1), 0.0f);
        }
        if(float0 == null) {
            pointF1.set(pointF1.x, pointF0.y);
            return pointF1;
        }
        pointF1.set(pointF1.x, ((float)float0));
        return pointF1;
    }

    @Override  // o2.f
    public Object getValue() {
        return this.getValue();
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        return this.getValue(a0, f);
    }

    @Override  // o2.f
    public void setProgress(float f) {
        this.k.setProgress(f);
        this.l.setProgress(f);
        float f1 = (float)(((Float)this.k.getValue()));
        float f2 = (float)(((Float)this.l.getValue()));
        this.i.set(f1, f2);
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.a;
            if(v >= arrayList0.size()) {
                break;
            }
            ((o2.a)arrayList0.get(v)).onValueChanged();
        }
    }

    public void setXValueCallback(c c0) {
        c c1 = this.m;
        if(c1 != null) {
            c1.setAnimation(null);
        }
        this.m = c0;
        if(c0 != null) {
            c0.setAnimation(this);
        }
    }

    public void setYValueCallback(c c0) {
        c c1 = this.n;
        if(c1 != null) {
            c1.setAnimation(null);
        }
        this.n = c0;
        if(c0 != null) {
            c0.setAnimation(this);
        }
    }
}

