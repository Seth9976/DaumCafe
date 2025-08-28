package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import Tc.n;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class f implements s {
    public static final int $stable;
    public final Integer a;
    public final n b;

    public f() {
        this(null, null, 3, null);
    }

    public f(Integer integer0, n n0) {
        A.checkNotNullParameter(n0, "postItems");
        super();
        this.a = integer0;
        this.b = n0;
    }

    public f(Integer integer0, n n0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            integer0 = null;
        }
        if((v & 2) != 0) {
            n0 = new n(null, null, 3, null);
        }
        this(integer0, n0);
    }

    public final Integer component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final f copy(Integer integer0, n n0) {
        A.checkNotNullParameter(n0, "postItems");
        return new f(integer0, n0);
    }

    public static f copy$default(f f0, Integer integer0, n n0, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = f0.a;
        }
        if((v & 2) != 0) {
            n0 = f0.b;
        }
        return f0.copy(integer0, n0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return A.areEqual(this.a, ((f)object0).a) ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final Integer getCount() {
        return this.a;
    }

    public final n getPostItems() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeProfilePostUiState(count=" + this.a + ", postItems=" + this.b + ")";
    }
}

