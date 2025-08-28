package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.D;

public final class o implements v {
    public static final int $stable = 8;
    public final D a;

    public o(D d0) {
        A.checkNotNullParameter(d0, "post");
        super();
        this.a = d0;
    }

    public final D component1() {
        return this.a;
    }

    public final o copy(D d0) {
        A.checkNotNullParameter(d0, "post");
        return new o(d0);
    }

    public static o copy$default(o o0, D d0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = o0.a;
        }
        return o0.copy(d0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? A.areEqual(this.a, ((o)object0).a) : false;
    }

    public final D getPost() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Comment(post=" + this.a + ")";
    }
}

