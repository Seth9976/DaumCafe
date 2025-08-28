package kotlin.collections;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public class l0 extends k0 {
    public l0() {
        super();
    }

    public static final void forEach(Iterator iterator0, l l0) {
        A.checkNotNullParameter(iterator0, "<this>");
        A.checkNotNullParameter(l0, "operation");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            l0.invoke(object0);
        }
    }

    public static final Iterator withIndex(Iterator iterator0) {
        A.checkNotNullParameter(iterator0, "<this>");
        return new z0(iterator0);
    }
}

