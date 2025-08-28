package retrofit2;

import java.lang.reflect.Array;

public final class K extends m0 {
    public final int b;
    public final m0 c;

    public K(m0 m00, int v) {
        this.b = v;
        this.c = m00;
        super();
    }

    @Override  // retrofit2.m0
    public final void a(a0 a00, Object object0) {
        if(this.b != 0) {
            if(object0 != null) {
                int v = Array.getLength(object0);
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object1 = Array.get(object0, v1);
                    this.c.a(a00, object1);
                }
            }
            return;
        }
        if(((Iterable)object0) != null) {
            for(Object object2: ((Iterable)object0)) {
                this.c.a(a00, object2);
            }
        }
    }
}

