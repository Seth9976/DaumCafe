package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class u extends w {
    public final L a;

    public u(L l0) {
        A.checkNotNullParameter(l0, "type");
        super(null);
        this.a = l0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof u ? A.areEqual(this.a, ((u)object0).a) : false;
    }

    public final L getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "LocalClass(type=" + this.a + ')';
    }
}

