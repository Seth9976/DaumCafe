package he;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public static final j access$build(i i0, Class class0) {
        i0.getClass();
        Class class1 = class0;
        while(class1 != null && !A.areEqual(class1.getSimpleName(), "OpenSSLSocketImpl")) {
            class1 = class1.getSuperclass();
            if(class1 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + class0);
            }
            if(false) {
                break;
            }
        }
        A.checkNotNull(class1);
        return new j(class1);
    }

    public final he.s factory(String s) {
        A.checkNotNullParameter(s, "packageName");
        return new h(s);
    }

    public final he.s getPlayProviderFactory() {
        return j.access$getPlayProviderFactory$cp();
    }
}

