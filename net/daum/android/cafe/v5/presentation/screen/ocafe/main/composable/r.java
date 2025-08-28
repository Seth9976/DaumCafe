package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class r implements x {
    public static final int $stable = 8;
    public final LatestPost a;

    public r(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        super();
        this.a = latestPost0;
    }

    public final LatestPost component1() {
        return this.a;
    }

    public final r copy(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        return new r(latestPost0);
    }

    public static r copy$default(r r0, LatestPost latestPost0, int v, Object object0) {
        if((v & 1) != 0) {
            latestPost0 = r0.a;
        }
        return r0.copy(latestPost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof r ? A.areEqual(this.a, ((r)object0).a) : false;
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
        return "Post(latestPost=" + this.a + ")";
    }
}

