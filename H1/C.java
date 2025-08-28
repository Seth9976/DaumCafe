package H1;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;

public final class c extends Property {
    public Rect a;

    public PointF get(Drawable drawable0) {
        Rect rect0 = this.a;
        drawable0.copyBounds(rect0);
        return new PointF(((float)rect0.left), ((float)rect0.top));
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((Drawable)object0));
    }

    public void set(Drawable drawable0, PointF pointF0) {
        Rect rect0 = this.a;
        drawable0.copyBounds(rect0);
        rect0.offsetTo(Math.round(pointF0.x), Math.round(pointF0.y));
        drawable0.setBounds(rect0);
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((Drawable)object0), ((PointF)object1));
    }
}

