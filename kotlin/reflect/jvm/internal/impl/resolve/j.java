package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

public abstract class j extends k {
    public j() {
        super();
    }

    public abstract void conflict(c arg1, c arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void inheritanceConflict(c c0, c c1) {
        A.checkNotNullParameter(c0, "first");
        A.checkNotNullParameter(c1, "second");
        this.conflict(c0, c1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void overrideConflict(c c0, c c1) {
        A.checkNotNullParameter(c0, "fromSuper");
        A.checkNotNullParameter(c1, "fromCurrent");
        this.conflict(c0, c1);
    }
}

