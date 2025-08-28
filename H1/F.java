package H1;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;

public final class f extends Property {
    public PointF get(View view0) {
        return null;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((View)object0));
    }

    public void set(View view0, PointF pointF0) {
        Z.a(view0, view0.getLeft(), view0.getTop(), Math.round(pointF0.x), Math.round(pointF0.y));
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((View)object0), ((PointF)object1));
    }
}

