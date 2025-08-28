package d1;

import android.content.Context;
import com.google.common.base.z;
import f1.k;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c implements a {
    public static final int $stable;
    public static final b Companion;
    public final String a;
    public final f1.a b;
    public final f1.a c;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(String s, f1.a a0, f1.a a1) {
        super();
        this.a = s;
        this.b = a0;
        this.c = a1;
        if(a0 instanceof k || a1 instanceof k) {
            throw new IllegalArgumentException(("Cannot provide resource-backed ColorProviders to " + s).toString());
        }
    }

    public c(String s, f1.a a0, f1.a a1, s s1) {
        this(s, a0, a1);
    }

    public final c copy(String s, f1.a a0, f1.a a1) {
        return new c(s, a0, a1);
    }

    public static c copy$default(c c0, String s, f1.a a0, f1.a a1, int v, Object object0) {
        if((v & 1) != 0) {
            s = c0.a;
        }
        if((v & 2) != 0) {
            a0 = c0.b;
        }
        if((v & 4) != 0) {
            a1 = c0.c;
        }
        return c0.copy(s, a0, a1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(!A.areEqual(this.a, ((c)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((c)object0).b) ? A.areEqual(this.c, ((c)object0).c) : false;
    }

    public final long getColor-XeAY9LY(Context context0, boolean z, boolean z1) {
        if(z1) {
            return this.b instanceof e1.b ? ((e1.b)this.b).getColor-vNxB06k(z) : this.b.getColor-vNxB06k(context0);
        }
        return this.c instanceof e1.b ? ((e1.b)this.c).getColor-vNxB06k(z) : this.c.getColor-vNxB06k(context0);
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + z.b(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "CheckedUncheckedColorProvider(source=" + this.a + ", checked=" + this.b + ", unchecked=" + this.c + ')';
    }
}

