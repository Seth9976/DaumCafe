package A5;

import G5.m;
import G5.z;
import a6.h;
import android.content.Context;
import c6.c;
import i6.a;

public final class d implements c {
    public final int a;
    public final Object b;
    public final Object c;

    public d(int v, Object object0, Object object1) {
        this.a = v;
        this.b = object0;
        this.c = object1;
        super();
    }

    public d(Context context0, String s) {
        this.a = 2;
        super();
        this.c = context0;
        this.b = s;
    }

    @Override  // c6.c
    public final Object get() {
        switch(this.a) {
            case 0: {
                String s = ((i)this.b).getPersistenceKey();
                Z5.c c0 = (Z5.c)((i)this.b).d.get(Z5.c.class);
                return new a(((Context)this.c), s, c0);
            }
            case 1: {
                ((m)this.b).getClass();
                return ((G5.c)this.c).getFactory().create(new z(((G5.c)this.c), ((m)this.b)));
            }
            default: {
                return new h(((Context)this.c), ((String)this.b));
            }
        }
    }
}

