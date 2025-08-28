package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import Tc.q;
import java.util.List;
import kotlin.jvm.internal.A;

public final class l implements q {
    public static final int $stable;
    public static final k Companion;
    public List b;
    public boolean c;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userComments");
        super();
        this.b = list0;
        this.c = z;
    }

    public final List component1() {
        return this.b;
    }

    public final boolean component2() {
        return this.c;
    }

    public final l copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userComments");
        return new l(list0, z);
    }

    public static l copy$default(l l0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = l0.b;
        }
        if((v & 2) != 0) {
            z = l0.c;
        }
        return l0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        return A.areEqual(this.b, ((l)object0).b) ? this.c == ((l)object0).c : false;
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.b;
    }

    public final List getUserComments() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + this.b.hashCode() * 0x1F;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setUserComments(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.b = list0;
    }

    @Override
    public String toString() {
        return "OcafeProfileComments(userComments=" + this.b + ", hasMore=" + this.c + ")";
    }
}

