package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;

public final class f0 extends k0 {
    public static final int $stable = 8;
    public final Comment a;

    public f0(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        super(null);
        this.a = comment0;
    }

    public final Comment component1() {
        return this.a;
    }

    public final f0 copy(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return new f0(comment0);
    }

    public static f0 copy$default(f0 f00, Comment comment0, int v, Object object0) {
        if((v & 1) != 0) {
            comment0 = f00.a;
        }
        return f00.copy(comment0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f0 ? A.areEqual(this.a, ((f0)object0).a) : false;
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
        return "ShowUnblockDialog(comment=" + this.a + ")";
    }
}

