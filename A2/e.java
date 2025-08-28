package a2;

import b.s;
import kotlin.jvm.internal.A;

public final class e extends q {
    public final s a;

    public e(s s0) {
        A.checkNotNullParameter(s0, "screen");
        super(0);
        this.a = s0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "ChangeScreen(screen=" + this.a + ")";
    }
}

