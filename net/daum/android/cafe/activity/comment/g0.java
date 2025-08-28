package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;

public final class g0 extends k0 {
    public static final int $stable = 8;
    public final Comment a;

    public g0(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        super(null);
        this.a = comment0;
    }

    public final Comment component1() {
        return this.a;
    }

    public final g0 copy(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return new g0(comment0);
    }

    public static g0 copy$default(g0 g00, Comment comment0, int v, Object object0) {
        if((v & 1) != 0) {
            comment0 = g00.a;
        }
        return g00.copy(comment0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g0 ? A.areEqual(this.a, ((g0)object0).a) : false;
    }

    public final Comment getComment() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "ShowVideo(comment=" + this.a + ")";
    }
}

