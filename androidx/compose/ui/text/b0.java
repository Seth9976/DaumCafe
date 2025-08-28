package androidx.compose.ui.text;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b0 {
    public static final int $stable;
    public final S a;
    public final S b;
    public final S c;
    public final S d;

    public b0() {
        this(null, null, null, null, 15, null);
    }

    public b0(S s0, S s1, S s2, S s3) {
        super();
        this.a = s0;
        this.b = s1;
        this.c = s2;
        this.d = s3;
    }

    public b0(S s0, S s1, S s2, S s3, int v, s s4) {
        if((v & 1) != 0) {
            s0 = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        if((v & 8) != 0) {
            s3 = null;
        }
        this(s0, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof b0) || !A.areEqual(this.a, ((b0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b0)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((b0)object0).c) ? A.areEqual(this.d, ((b0)object0).d) : false;
    }

    public final S getFocusedStyle() {
        return this.b;
    }

    public final S getHoveredStyle() {
        return this.c;
    }

    public final S getPressedStyle() {
        return this.d;
    }

    public final S getStyle() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        S s0 = this.d;
        if(s0 != null) {
            v = s0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }
}

