package a2;

import O.l;
import kotlin.jvm.internal.A;

public final class n extends q {
    public final l a;

    public n(l l0) {
        A.checkNotNullParameter(l0, "bounds");
        super(0);
        this.a = l0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof n ? A.areEqual(this.a, ((n)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "UpdateContentBounds(bounds=" + this.a + ")";
    }
}

