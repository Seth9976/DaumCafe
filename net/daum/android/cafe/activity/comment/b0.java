package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;

public final class b0 extends k0 {
    public static final int $stable = 8;
    public final Comments a;
    public final Comment b;

    public b0(Comments comments0, Comment comment0) {
        A.checkNotNullParameter(comments0, "comments");
        A.checkNotNullParameter(comment0, "comment");
        super(null);
        this.a = comments0;
        this.b = comment0;
    }

    public final Comments component1() {
        return this.a;
    }

    public final Comment component2() {
        return this.b;
    }

    public final b0 copy(Comments comments0, Comment comment0) {
        A.checkNotNullParameter(comments0, "comments");
        A.checkNotNullParameter(comment0, "comment");
        return new b0(comments0, comment0);
    }

    public static b0 copy$default(b0 b00, Comments comments0, Comment comment0, int v, Object object0) {
        if((v & 1) != 0) {
            comments0 = b00.a;
        }
        if((v & 2) != 0) {
            comment0 = b00.b;
        }
        return b00.copy(comments0, comment0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b0)) {
            return false;
        }
        return A.areEqual(this.a, ((b0)object0).a) ? A.areEqual(this.b, ((b0)object0).b) : false;
    }

    public final Comment getComment() {
        return this.b;
    }

    public final Comments getComments() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ShowReplyForm(comments=" + this.a + ", comment=" + this.b + ")";
    }
}

