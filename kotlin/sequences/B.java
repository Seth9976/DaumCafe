package kotlin.sequences;

import U7.l;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class b extends kotlin.collections.b {
    public final Iterator d;
    public final l e;
    public final HashSet f;

    public b(Iterator iterator0, l l0) {
        A.checkNotNullParameter(iterator0, "source");
        A.checkNotNullParameter(l0, "keySelector");
        super();
        this.d = iterator0;
        this.e = l0;
        this.f = new HashSet();
    }

    @Override  // kotlin.collections.b
    public final void a() {
        while(true) {
            Iterator iterator0 = this.d;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            Object object1 = this.e.invoke(object0);
            if(this.f.add(object1)) {
                this.c = object0;
                this.b = 1;
                return;
            }
        }
        this.b = 2;
    }
}

