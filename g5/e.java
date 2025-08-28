package G5;

import A5.i;
import c6.c;
import com.google.firebase.components.ComponentRegistrar;

public final class e implements c {
    public final int a;
    public final Object b;

    public e(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // c6.c
    public final Object get() {
        switch(this.a) {
            case 0: {
                return h.a(((String)this.b));
            }
            case 1: {
                return (ComponentRegistrar)this.b;
            }
            default: {
                return new f6.c(((i)this.b));
            }
        }
    }
}

