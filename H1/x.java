package H1;

import android.util.Property;
import android.view.View;

public final class X extends Property {
    public Float get(View view0) {
        return Z.a.getTransitionAlpha(view0);
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((View)object0));
    }

    public void set(View view0, Float float0) {
        Z.a.setTransitionAlpha(view0, ((float)float0));
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((View)object0), ((Float)object1));
    }
}

