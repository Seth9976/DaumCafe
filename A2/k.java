package a2;

import b.s;
import kotlin.jvm.internal.A;

public final class k extends q {
    public final s a;
    public final int b;

    public k(s s0, int v) {
        A.checkNotNullParameter(s0, "screen");
        super(0);
        this.a = s0;
        this.b = v;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k)) {
            return false;
        }
        return this.a == ((k)object0).a ? this.b == ((k)object0).b : false;
    }

    @Override
    public final int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public final String toString() {
        return "RestoreUIState(screen=" + this.a + ", selectedIndex=" + this.b + ")";
    }
}

