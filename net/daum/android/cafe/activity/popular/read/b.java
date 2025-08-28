package net.daum.android.cafe.activity.popular.read;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class b {
    public static final int $stable;
    public final l a;
    public final l b;

    public b(l l0, l l1) {
        A.checkNotNullParameter(l0, "contain");
        super();
        this.a = l0;
        this.b = l1;
    }

    public b(l l0, l l1, int v, s s0) {
        if((v & 2) != 0) {
            l1 = null;
        }
        this(l0, l1);
    }

    public final h commentRead(Object object0, String s) {
        A.checkNotNullParameter(s, "latestCommentId");
        l l0 = this.b;
        if(l0 != null) {
            h h0 = (h)l0.invoke(object0);
            if(h0 != null) {
                h h1 = new a(h0, s);
                return h1 == null ? j.flowOf(Boolean.TRUE) : h1;
            }
        }
        return j.flowOf(Boolean.TRUE);
    }

    public final l component1() {
        return this.a;
    }

    public final b copy(l l0, l l1) {
        A.checkNotNullParameter(l0, "contain");
        return new b(l0, l1);
    }

    public static b copy$default(b b0, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = b0.a;
        }
        if((v & 2) != 0) {
            l1 = b0.b;
        }
        return b0.copy(l0, l1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return A.areEqual(this.a, ((b)object0).a) ? A.areEqual(this.b, ((b)object0).b) : false;
    }

    public final l getContain() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    @Override
    public String toString() {
        return "ReadState(contain=" + this.a + ", getLatestCommentId=" + this.b + ")";
    }
}

