package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class i {
    public final c a;
    public final g b;

    public i(c c0, g g0) {
        A.checkNotNullParameter(c0, "classId");
        super();
        this.a = c0;
        this.b = g0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof i && A.areEqual(this.a, ((i)object0).a);
    }

    public final g getClassData() {
        return this.b;
    }

    public final c getClassId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

