package H1;

import android.graphics.PointF;
import android.util.Property;

public final class d extends Property {
    public PointF get(l l0) {
        return null;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((l)object0));
    }

    public void set(l l0, PointF pointF0) {
        l0.getClass();
        l0.a = Math.round(pointF0.x);
        int v = Math.round(pointF0.y);
        l0.b = v;
        int v1 = l0.f + 1;
        l0.f = v1;
        if(v1 == l0.g) {
            Z.a(l0.e, l0.a, v, l0.c, l0.d);
            l0.f = 0;
            l0.g = 0;
        }
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((l)object0), ((PointF)object1));
    }
}

