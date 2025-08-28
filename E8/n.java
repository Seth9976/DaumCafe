package e8;

import h8.a;
import i8.l;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r;

public final class n implements a {
    public final r a;

    public n(r r0) {
        A.checkNotNullParameter(r0, "javaElement");
        super();
        this.a = r0;
    }

    @Override  // h8.a
    public q0 getContainingFile() {
        A.checkNotNullExpressionValue(q0.NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return q0.NO_SOURCE_FILE;
    }

    @Override  // h8.a
    public l getJavaElement() {
        return this.getJavaElement();
    }

    public r getJavaElement() {
        return this.a;
    }

    @Override
    public String toString() {
        return n.class.getName() + ": " + this.getJavaElement();
    }
}

