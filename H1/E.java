package H1;

import android.graphics.PointF;
import android.util.Property;

public final class e extends Property {
    public PointF get(l l0) {
        return null;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((l)object0));
    }

    public void set(l l0, PointF pointF0) {
        l0.getClass();
        l0.c = Math.round(pointF0.x);
        int v = Math.round(pointF0.y);
        l0.d = v;
        int v1 = l0.g + 1;
        l0.g = v1;
        if(l0.f == v1) {
            Z.a(l0.e, l0.a, l0.b, l0.c, v);
            l0.f = 0;
            l0.g = 0;
        }
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((l)object0), ((PointF)object1));
    }
}

