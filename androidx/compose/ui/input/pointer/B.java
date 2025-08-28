package androidx.compose.ui.input.pointer;

import B.e;
import kotlin.jvm.internal.A;

public final class b implements t {
    public static final int $stable;
    public final int a;

    public b(int v) {
        super();
        this.a = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(b.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.a == ((b)object0).a;
    }

    public final int getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("AndroidPointerIcon(type="), this.a, ')');
    }
}

