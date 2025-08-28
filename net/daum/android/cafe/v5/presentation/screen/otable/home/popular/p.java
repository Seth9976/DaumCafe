package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Tc.n;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class p implements s {
    public static final int $stable = 8;
    public final String a;
    public final n b;
    public final int c;
    public final List d;

    public p() {
        this(null, null, 0, null, 15, null);
    }

    public p(String s, n n0, int v, List list0) {
        A.checkNotNullParameter(s, "lastPostId");
        A.checkNotNullParameter(n0, "popularPosts");
        super();
        this.a = s;
        this.b = n0;
        this.c = v;
        this.d = list0;
    }

    public p(String s, n n0, int v, List list0, int v1, kotlin.jvm.internal.s s1) {
        if((v1 & 1) != 0) {
            s = "9223372036854775807";
        }
        if((v1 & 2) != 0) {
            n0 = new n(null, null, 3, null);
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        if((v1 & 8) != 0) {
            list0 = null;
        }
        this(s, n0, v, list0);
    }

    public final String component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final List component4() {
        return this.d;
    }

    public final p copy(String s, n n0, int v, List list0) {
        A.checkNotNullParameter(s, "lastPostId");
        A.checkNotNullParameter(n0, "popularPosts");
        return new p(s, n0, v, list0);
    }

    public static p copy$default(p p0, String s, n n0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = p0.a;
        }
        if((v1 & 2) != 0) {
            n0 = p0.b;
        }
        if((v1 & 4) != 0) {
            v = p0.c;
        }
        if((v1 & 8) != 0) {
            list0 = p0.d;
        }
        return p0.copy(s, n0, v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        if(!A.areEqual(this.a, ((p)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((p)object0).b)) {
            return false;
        }
        return this.c == ((p)object0).c ? A.areEqual(this.d, ((p)object0).d) : false;
    }

    public final List getBlockedProfileIds() {
        return this.d;
    }

    public final String getLastPostId() {
        return this.a;
    }

    public final boolean getNeedFirstLoad() {
        return this.b.isInitial();
    }

    public final n getPopularPosts() {
        return this.b;
    }

    public final int getPostCount() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.c, (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F);
        return this.d == null ? v : v + this.d.hashCode();
    }

    public final boolean isShowingErrorLayout() {
        return this.b.getLoadStates().hasErrorLayout();
    }

    @Override
    public String toString() {
        return "OtablePopularPostUiState(lastPostId=" + this.a + ", popularPosts=" + this.b + ", postCount=" + this.c + ", blockedProfileIds=" + this.d + ")";
    }
}

