package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class v extends w {
    public final f a;

    public v(f f0) {
        A.checkNotNullParameter(f0, "value");
        super(null);
        this.a = f0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof v ? A.areEqual(this.a, ((v)object0).a) : false;
    }

    public final int getArrayDimensions() {
        return this.a.getArrayNestedness();
    }

    public final c getClassId() {
        return this.a.getClassId();
    }

    public final f getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "NormalClass(value=" + this.a + ')';
    }
}

