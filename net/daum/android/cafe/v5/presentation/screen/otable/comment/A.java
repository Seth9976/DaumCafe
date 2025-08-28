package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;

public final class a {
    public static final int $stable = 8;
    public final OtablePostComment a;
    public final CommentRequest b;

    public a(OtablePostComment otablePostComment0, CommentRequest commentRequest0) {
        A.checkNotNullParameter(otablePostComment0, "otableComment");
        A.checkNotNullParameter(commentRequest0, "request");
        super();
        this.a = otablePostComment0;
        this.b = commentRequest0;
    }

    public final OtablePostComment component1() {
        return this.a;
    }

    public final CommentRequest component2() {
        return this.b;
    }

    public final a copy(OtablePostComment otablePostComment0, CommentRequest commentRequest0) {
        A.checkNotNullParameter(otablePostComment0, "otableComment");
        A.checkNotNullParameter(commentRequest0, "request");
        return new a(otablePostComment0, commentRequest0);
    }

    public static a copy$default(a a0, OtablePostComment otablePostComment0, CommentRequest commentRequest0, int v, Object object0) {
        if((v & 1) != 0) {
            otablePostComment0 = a0.a;
        }
        if((v & 2) != 0) {
            commentRequest0 = a0.b;
        }
        return a0.copy(otablePostComment0, commentRequest0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final OtablePostComment getOtableComment() {
        return this.a;
    }

    public final CommentRequest getRequest() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CreatedCommentData(otableComment=" + this.a + ", request=" + this.b + ")";
    }
}

