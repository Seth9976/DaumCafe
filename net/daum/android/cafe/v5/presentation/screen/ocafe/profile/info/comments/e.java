package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.post.H0;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final g a;
    public final net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e b;
    public final H0 c;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(g g0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e e0, H0 h00) {
        A.checkNotNullParameter(g0, "comment");
        A.checkNotNullParameter(e0, "post");
        A.checkNotNullParameter(h00, "table");
        super();
        this.a = g0;
        this.b = e0;
        this.c = h00;
    }

    public final g component1() {
        return this.a;
    }

    public final net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e component2() {
        return this.b;
    }

    public final H0 component3() {
        return this.c;
    }

    public final e copy(g g0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e e0, H0 h00) {
        A.checkNotNullParameter(g0, "comment");
        A.checkNotNullParameter(e0, "post");
        A.checkNotNullParameter(h00, "table");
        return new e(g0, e0, h00);
    }

    public static e copy$default(e e0, g g0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e e1, H0 h00, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = e0.a;
        }
        if((v & 2) != 0) {
            e1 = e0.b;
        }
        if((v & 4) != 0) {
            h00 = e0.c;
        }
        return e0.copy(g0, e1, h00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((e)object0).b) ? A.areEqual(this.c, ((e)object0).c) : false;
    }

    public final g getComment() {
        return this.a;
    }

    public final net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e getPost() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    public final boolean getShouldShowTextContent() {
        return this.a.getHasTextContent() || this.a.isRestricted();
    }

    public final H0 getTable() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeProfileComment(comment=" + this.a + ", post=" + this.b + ", table=" + this.c + ")";
    }
}

