package androidx.lifecycle;

import java.util.List;

public final class i0 implements C {
    public final Object b;
    public final d c;

    public i0(Object object0) {
        super();
        this.b = object0;
        f f0 = f.c;
        Class class0 = object0.getClass();
        d d0 = (d)f0.a.get(class0);
        if(d0 == null) {
            d0 = f0.a(class0, null);
        }
        this.c = d0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        d.a(((List)this.c.a.get(lifecycle$Event0)), f0, lifecycle$Event0, this.b);
        d.a(((List)this.c.a.get(Lifecycle.Event.ON_ANY)), f0, lifecycle$Event0, this.b);
    }
}

