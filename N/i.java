package N;

import O.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public static final int $stable;
    public static final h Companion;
    public final List a;
    public l b;
    public final U7.l c;
    public final int d;
    public static int e;

    static {
        i.Companion = new h(null);
        i.$stable = 8;
    }

    public i(List list0, l l0, U7.l l1) {
        super();
        this.a = list0;
        this.b = l0;
        this.c = l1;
        this.d = h.access$generateId(i.Companion);
    }

    public i(List list0, l l0, U7.l l1, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        this(list0, l0, l1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(!A.areEqual(this.a, ((i)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((i)object0).b) ? this.c == ((i)object0).c : false;
    }

    public final List getAutofillTypes() {
        return this.a;
    }

    public final l getBoundingBox() {
        return this.b;
    }

    public final int getId() {
        return this.d;
    }

    public final U7.l getOnFill() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        U7.l l0 = this.c;
        if(l0 != null) {
            v1 = l0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    public final void setBoundingBox(l l0) {
        this.b = l0;
    }
}

