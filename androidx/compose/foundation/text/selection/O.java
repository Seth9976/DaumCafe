package androidx.compose.foundation.text.selection;

import B.e;
import androidx.compose.ui.text.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public static final int $stable;
    public final n a;
    public final n b;
    public final boolean c;

    public o(n n0, n n1, boolean z) {
        super();
        this.a = n0;
        this.b = n1;
        this.c = z;
    }

    public o(n n0, n n1, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = false;
        }
        this(n0, n1, z);
    }

    public final n component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final o copy(n n0, n n1, boolean z) {
        return new o(n0, n1, z);
    }

    public static o copy$default(o o0, n n0, n n1, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            n0 = o0.a;
        }
        if((v & 2) != 0) {
            n1 = o0.b;
        }
        if((v & 4) != 0) {
            z = o0.c;
        }
        return o0.copy(n0, n1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!A.areEqual(this.a, ((o)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((o)object0).b) ? this.c == ((o)object0).c : false;
    }

    public final n getEnd() {
        return this.b;
    }

    public final boolean getHandlesCrossed() {
        return this.c;
    }

    public final n getStart() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    public final o merge(o o0) {
        if(o0 == null) {
            return this;
        }
        boolean z = o0.c;
        boolean z1 = this.c;
        if(!z1 && !z) {
            return o.copy$default(this, null, o0.b, false, 5, null);
        }
        n n0 = z ? o0.a : o0.b;
        return z1 ? new o(n0, this.b, true) : new o(n0, this.a, true);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Selection(start=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", end=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", handlesCrossed=");
        return e.s(stringBuilder0, this.c, ')');
    }

    public final long toTextRange-d9O1mEE() {
        return i0.TextRange(this.a.getOffset(), this.b.getOffset());
    }
}

