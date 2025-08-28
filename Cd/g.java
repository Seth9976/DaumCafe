package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class g implements l {
    public static final int $stable = 8;
    public final LatestPost a;

    public g(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        super();
        this.a = latestPost0;
    }

    public final LatestPost component1() {
        return this.a;
    }

    public final g copy(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        return new g(latestPost0);
    }

    public static g copy$default(g g0, LatestPost latestPost0, int v, Object object0) {
        if((v & 1) != 0) {
            latestPost0 = g0.a;
        }
        return g0.copy(latestPost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? A.areEqual(this.a, ((g)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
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

