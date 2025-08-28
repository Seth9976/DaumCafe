package androidx.room.coroutines;

import B1.b;
import B1.c;
import U7.a;

public final class h implements a {
    public final int b;
    public final c c;
    public final String d;

    public h(c c0, String s, int v) {
        this.b = v;
        this.c = c0;
        this.d = s;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                Object object0 = this.c.open(this.d);
                B1.a.execSQL(((b)object0), "PRAGMA query_only = 1");
                return object0;
            }
            case 1: {
                return this.c.open(this.d);
            }
            default: {
                return this.c.open(this.d);
            }
        }
    }
}

