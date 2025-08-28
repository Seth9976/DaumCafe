package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import Tc.n;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class j implements s {
    public static final int $stable;
    public final Integer a;
    public final n b;

    public j() {
        this(null, null, 3, null);
    }

    public j(Integer integer0, n n0) {
        A.checkNotNullParameter(n0, "commentItems");
        super();
        this.a = integer0;
        this.b = n0;
    }

    public j(Integer integer0, n n0, int v, kotlin.jvm.internal.s s0) {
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

    public final j copy(Integer integer0, n n0) {
        A.checkNotNullParameter(n0, "commentItems");
        return new j(integer0, n0);
    }

    public static j copy$default(j j0, Integer integer0, n n0, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = j0.a;
        }
        if((v & 2) != 0) {
            n0 = j0.b;
        }
        return j0.copy(integer0, n0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.a, ((j)object0).a) ? A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final n getCommentItems() {
        return this.b;
    }

    public final Integer getCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeProfileCommentUiState(count=" + this.a + ", commentItems=" + this.b + ")";
    }
}

