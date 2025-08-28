package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class j implements n {
    public static final int $stable = 8;
    public final LatestPost a;

    public j(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        super();
        this.a = latestPost0;
    }

    public final LatestPost component1() {
        return this.a;
    }

    public final j copy(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        return new j(latestPost0);
    }

    public static j copy$default(j j0, LatestPost latestPost0, int v, Object object0) {
        if((v & 1) != 0) {
            latestPost0 = j0.a;
        }
        return j0.copy(latestPost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? A.areEqual(this.a, ((j)object0).a) : false;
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
        return "Post(post=" + this.a + ")";
    }
}

