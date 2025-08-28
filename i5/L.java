package i5;

import android.util.Property;
import android.view.View;

public final class l extends Property {
    public Float get(View view0) {
        return (float)view0.getLayoutParams().height;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((View)object0));
    }

    public void set(View view0, Float float0) {
        view0.getLayoutParams().height = float0.intValue();
        view0.requestLayout();
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((View)object0), ((Float)object1));
    }
}

