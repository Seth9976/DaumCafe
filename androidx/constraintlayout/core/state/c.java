package androidx.constraintlayout.core.state;

import N4.i;
import N4.j;
import k6.I;
import k6.L;
import m0.g;

public final class c implements i, b {
    public final int b;
    public final String c;

    public c(String s, int v) {
        this.b = v;
        this.c = s;
        super();
    }

    @Override  // androidx.constraintlayout.core.state.b
    public float getInterpolation(float f) {
        return (float)g.getInterpolator(this.c).get(((double)f));
    }

    @Override  // N4.i
    public j then(Object object0) {
        String s = this.c;
        if(this.b != 1) {
            ((L)object0).getClass();
            j j0 = ((L)object0).d(I.unsubscribe(s));
            ((L)object0).f();
            return j0;
        }
        ((L)object0).getClass();
        j j1 = ((L)object0).d(I.subscribe(s));
        ((L)object0).f();
        return j1;
    }
}

