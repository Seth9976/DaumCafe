package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import Tc.q;
import java.util.List;
import kotlin.jvm.internal.A;

public final class h implements q {
    public static final int $stable;
    public static final g Companion;
    public List b;
    public boolean c;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
    }

    public h(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userPosts");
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

    public final h copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userPosts");
        return new h(list0, z);
    }

    public static h copy$default(h h0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = h0.b;
        }
        if((v & 2) != 0) {
            z = h0.c;
        }
        return h0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return A.areEqual(this.b, ((h)object0).b) ? this.c == ((h)object0).c : false;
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

    public final List getUserPosts() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + this.b.hashCode() * 0x1F;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setUserPosts(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.b = list0;
    }

    @Override
    public String toString() {
        return "OcafeProfilePosts(userPosts=" + this.b + ", hasMore=" + this.c + ")";
    }
}

