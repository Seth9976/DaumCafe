package N4;

import java.util.ArrayList;
import java.util.Collection;

public final class p implements c {
    public final Collection b;

    public p(Collection collection0) {
        super();
        this.b = collection0;
    }

    @Override  // N4.c
    public final Object then(j j0) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.addAll(this.b);
        return m.forResult(arrayList0);
    }
}

