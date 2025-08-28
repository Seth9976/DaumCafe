package kotlin.reflect.full;

import kotlin.reflect.A;
import kotlin.reflect.jvm.internal.impl.utils.d;

public final class c extends d {
    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public boolean beforeChildren(Object object0) {
        return this.beforeChildren(((A)object0));
    }

    public boolean beforeChildren(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "current");
        this.a.add(a0);
        return true;
    }
}

