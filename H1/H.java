package H1;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;

public final class h extends Property {
    public PointF get(View view0) {
        return null;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((View)object0));
    }

    public void set(View view0, PointF pointF0) {
        int v = Math.round(pointF0.x);
        int v1 = Math.round(pointF0.y);
        Z.a(view0, v, v1, view0.getWidth() + v, view0.getHeight() + v1);
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((View)object0), ((PointF)object1));
    }
}

