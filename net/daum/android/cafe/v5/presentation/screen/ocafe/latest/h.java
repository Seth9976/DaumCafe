package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Tc.n;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class h implements s {
    public static final int $stable;
    public final String a;
    public final n b;

    public h() {
        this(null, null, 3, null);
    }

    public h(String s, n n0) {
        A.checkNotNullParameter(n0, "latestPostItems");
        super();
        this.a = s;
        this.b = n0;
    }

    public h(String s, n n0, int v, kotlin.jvm.internal.s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            n0 = new n(null, null, 3, null);
        }
        this(s, n0);
    }

    public final String component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final h copy(String s, n n0) {
        A.checkNotNullParameter(n0, "latestPostItems");
        return new h(s, n0);
    }

    public static h copy$default(h h0, String s, n n0, int v, Object object0) {
        if((v & 1) != 0) {
            s = h0.a;
        }
        if((v & 2) != 0) {
            n0 = h0.b;
        }
        return h0.copy(s, n0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return A.areEqual(this.a, ((h)object0).a) ? A.areEqual(this.b, ((h)object0).b) : false;
    }

    public final String getLastToken() {
        return this.a;
    }

    public final n getLatestPostItems() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "LatestPostResultUiState(lastToken=" + this.a + ", latestPostItems=" + this.b + ")";
    }
}

