package kotlin.io;

import U7.l;
import java.util.ArrayList;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class p implements l {
    public final int b;
    public final ArrayList c;

    public p(ArrayList arrayList0, int v) {
        this.b = v;
        this.c = arrayList0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((String)object0), "it");
            this.c.add(((String)object0));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((String)object0), "it");
        this.c.add(((String)object0));
        return L.INSTANCE;
    }
}

