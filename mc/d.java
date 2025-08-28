package Mc;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.post.CommentInputStatus;

public final class d extends g {
    public static final int $stable;
    public final long c;
    public final String d;
    public final CommentInputStatus e;

    public d(long v, String s, CommentInputStatus commentInputStatus0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(commentInputStatus0, "commentInputStatus");
        super(v, s, null);
        this.c = v;
        this.d = s;
        this.e = commentInputStatus0;
    }

    public final long component1() {
        return this.c;
    }

    public final String component2() {
        return this.d;
    }

    public final CommentInputStatus component3() {
        return this.e;
    }

    public final d copy(long v, String s, CommentInputStatus commentInputStatus0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(commentInputStatus0, "commentInputStatus");
        return new d(v, s, commentInputStatus0);
    }

    public static d copy$default(d d0, long v, String s, CommentInputStatus commentInputStatus0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.c;
        }
        if((v1 & 2) != 0) {
            s = d0.d;
        }
        if((v1 & 4) != 0) {
            commentInputStatus0 = d0.e;
        }
        return d0.copy(v, s, commentInputStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(this.c != ((d)object0).c) {
            return false;
        }
        return A.areEqual(this.d, ((d)object0).d) ? this.e == ((d)object0).e : false;
    }

    public final CommentInputStatus getCommentInputStatus() {
        return this.e;
    }

    @Override  // Mc.g
    public String getPostId() {
        return this.d;
    }

    @Override  // Mc.g
    public long getTableId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + j0.e(Long.hashCode(this.c) * 0x1F, 0x1F, this.d);
    }

    @Override
    public String toString() {
        return "CommentInputUpdate(tableId=" + this.c + ", postId=" + this.d + ", commentInputStatus=" + this.e + ")";
    }
}

