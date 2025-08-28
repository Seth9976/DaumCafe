package H1;

import java.util.ArrayList;

public final class s extends J {
    public final Object b;
    public final ArrayList c;
    public final Object d;
    public final ArrayList e;
    public final Object f;
    public final ArrayList g;
    public final w h;

    public s(w w0, Object object0, ArrayList arrayList0, Object object1, ArrayList arrayList1, Object object2, ArrayList arrayList2) {
        this.h = w0;
        this.b = object0;
        this.c = arrayList0;
        this.d = object1;
        this.e = arrayList1;
        this.f = object2;
        this.g = arrayList2;
        super();
    }

    @Override  // H1.J
    public void onTransitionEnd(I i0) {
        i0.removeListener(this);
    }

    @Override  // H1.J
    public void onTransitionStart(I i0) {
        w w0 = this.h;
        Object object0 = this.b;
        if(object0 != null) {
            w0.replaceTargets(object0, this.c, null);
        }
        Object object1 = this.d;
        if(object1 != null) {
            w0.replaceTargets(object1, this.e, null);
        }
        Object object2 = this.f;
        if(object2 != null) {
            w0.replaceTargets(object2, this.g, null);
        }
    }
}

