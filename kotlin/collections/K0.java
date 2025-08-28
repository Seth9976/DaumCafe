package kotlin.collections;

import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public class k0 extends i0 {
    public k0() {
        super();
    }

    public static final Iterator iterator(Enumeration enumeration0) {
        A.checkNotNullParameter(enumeration0, "<this>");
        return new j0(enumeration0);
    }
}

