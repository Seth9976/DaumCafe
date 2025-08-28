package i5;

import android.util.Property;
import android.view.View;
import androidx.core.view.G0;

public final class n extends Property {
    public Float get(View view0) {
        return (float)G0.getPaddingEnd(view0);
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((View)object0));
    }

    public void set(View view0, Float float0) {
        G0.setPaddingRelative(view0, G0.getPaddingStart(view0), view0.getPaddingTop(), float0.intValue(), view0.getPaddingBottom());
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((View)object0), ((Float)object1));
    }
}

