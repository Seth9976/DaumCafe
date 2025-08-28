package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.CommentShort;

public final class f implements n {
    public static final int $stable;
    public final CommentShort a;

    public f(CommentShort commentShort0) {
        A.checkNotNullParameter(commentShort0, "comment");
        super();
        this.a = commentShort0;
    }

    public final CommentShort component1() {
        return this.a;
    }

    public final f copy(CommentShort commentShort0) {
        A.checkNotNullParameter(commentShort0, "comment");
        return new f(commentShort0);
    }

    public static f copy$default(f f0, CommentShort commentShort0, int v, Object object0) {
        if((v & 1) != 0) {
            commentShort0 = f0.a;
        }
        return f0.copy(commentShort0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final CommentShort getComment() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Comment(comment=" + this.a + ")";
    }
}

