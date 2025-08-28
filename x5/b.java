package X5;

import V5.g;
import V5.h;

public final class b implements g {
    public final int a;

    public b(int v) {
        this.a = v;
        super();
    }

    @Override  // V5.g
    public final void encode(Object object0, Object object1) {
        if(this.a != 0) {
            ((h)object1).add(((Boolean)object0).booleanValue());
            return;
        }
        ((h)object1).add(((String)object0));
    }
}

