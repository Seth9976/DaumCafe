package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;

public final class i {
    public final Collection a;
    public List b;

    public i(Collection collection0) {
        A.checkNotNullParameter(collection0, "allSupertypes");
        super();
        this.a = collection0;
        this.b = f0.listOf(v8.i.INSTANCE.getErrorTypeForLoopInSupertypes());
    }

    public final Collection getAllSupertypes() {
        return this.a;
    }

    public final List getSupertypesWithoutCycles() {
        return this.b;
    }

    public final void setSupertypesWithoutCycles(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.b = list0;
    }
}

