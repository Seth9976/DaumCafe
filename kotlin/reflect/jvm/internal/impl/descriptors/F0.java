package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.A;

public final class f0 {
    public final i a;
    public final List b;
    public final f0 c;

    public f0(i i0, List list0, f0 f00) {
        A.checkNotNullParameter(i0, "classifierDescriptor");
        A.checkNotNullParameter(list0, "arguments");
        super();
        this.a = i0;
        this.b = list0;
        this.c = f00;
    }

    public final List getArguments() {
        return this.b;
    }

    public final i getClassifierDescriptor() {
        return this.a;
    }

    public final f0 getOuterType() {
        return this.c;
    }
}

