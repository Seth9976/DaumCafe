package t7;

import U7.l;
import java.util.ArrayList;
import kotlin.coroutines.d;

public final class k implements l {
    public final int b;
    public final t7.l c;
    public final ArrayList d;

    public k(t7.l l0, ArrayList arrayList0, int v) {
        this.b = v;
        this.c = l0;
        this.d = arrayList0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return this.c.d(this.d, ((d)object0));
            }
            case 1: {
                return this.c.a(this.d, ((d)object0));
            }
            case 2: {
                return this.c.e(this.d, ((d)object0));
            }
            default: {
                return this.c.b(this.d, ((d)object0));
            }
        }
    }
}

