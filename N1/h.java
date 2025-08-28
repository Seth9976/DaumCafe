package n1;

import T7.a;
import U7.l;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class h {
    public final d a;
    public final l b;

    public h(Class class0, l l0) {
        A.checkNotNullParameter(class0, "clazz");
        A.checkNotNullParameter(l0, "initializer");
        this(a.getKotlinClass(class0), l0);
    }

    public h(d d0, l l0) {
        A.checkNotNullParameter(d0, "clazz");
        A.checkNotNullParameter(l0, "initializer");
        super();
        this.a = d0;
        this.b = l0;
    }

    public final d getClazz$lifecycle_viewmodel_release() {
        return this.a;
    }

    public final l getInitializer$lifecycle_viewmodel_release() {
        return this.b;
    }
}

