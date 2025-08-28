package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class m implements x {
    public static final int $stable = 8;
    public final LatestPost a;

    public m(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        super();
        this.a = latestPost0;
    }

    public final LatestPost component1() {
        return this.a;
    }

    public final m copy(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        return new m(latestPost0);
    }

    public static m copy$default(m m0, LatestPost latestPost0, int v, Object object0) {
        if((v & 1) != 0) {
            latestPost0 = m0.a;
        }
        return m0.copy(latestPost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof m ? A.areEqual(this.a, ((m)object0).a) : false;
    }

    public final LatestPost getLatestPost() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "CommentList(latestPost=" + this.a + ")";
    }
}

