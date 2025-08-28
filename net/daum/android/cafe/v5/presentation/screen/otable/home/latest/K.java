package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class k implements n {
    public static final int $stable = 8;
    public final LatestPost a;

    public k(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        super();
        this.a = latestPost0;
    }

    public final LatestPost component1() {
        return this.a;
    }

    public final k copy(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        return new k(latestPost0);
    }

    public static k copy$default(k k0, LatestPost latestPost0, int v, Object object0) {
        if((v & 1) != 0) {
            latestPost0 = k0.a;
        }
        return k0.copy(latestPost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k ? A.areEqual(this.a, ((k)object0).a) : false;
    }

    public final LatestPost getPost() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "RecommendPost(post=" + this.a + ")";
    }
}

