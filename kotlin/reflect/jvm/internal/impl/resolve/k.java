package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

public abstract class k {
    public k() {
        super();
    }

    public abstract void addFakeOverride(c arg1);

    public abstract void inheritanceConflict(c arg1, c arg2);

    public abstract void overrideConflict(c arg1, c arg2);

    public void setOverriddenDescriptors(c c0, Collection collection0) {
        A.checkNotNullParameter(c0, "member");
        A.checkNotNullParameter(collection0, "overridden");
        c0.setOverriddenDescriptors(collection0);
    }
}

