package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.PostStatus;

public final class j0 {
    public static final int $stable = 8;
    public final boolean a;
    public final WriterSuspendStatus b;
    public final boolean c;
    public final CommentInputStatus d;
    public final PostStatus e;
    public final N0 f;

    public j0(boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1, CommentInputStatus commentInputStatus0, PostStatus postStatus0, N0 n00) {
        A.checkNotNullParameter(writerSuspendStatus0, "postWriterSuspended");
        A.checkNotNullParameter(commentInputStatus0, "commentInputStatus");
        A.checkNotNullParameter(postStatus0, "postStatus");
        A.checkNotNullParameter(n00, "postNoticeStatus");
        super();
        this.a = z;
        this.b = writerSuspendStatus0;
        this.c = z1;
        this.d = commentInputStatus0;
        this.e = postStatus0;
        this.f = n00;
    }

    public final boolean component1() {
        return this.a;
    }

    public final WriterSuspendStatus component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final CommentInputStatus component4() {
        return this.d;
    }

    public final PostStatus component5() {
        return this.e;
    }

    public final N0 component6() {
        return this.f;
    }

    public final j0 copy(boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1, CommentInputStatus commentInputStatus0, PostStatus postStatus0, N0 n00) {
        A.checkNotNullParameter(writerSuspendStatus0, "postWriterSuspended");
        A.checkNotNullParameter(commentInputStatus0, "commentInputStatus");
        A.checkNotNullParameter(postStatus0, "postStatus");
        A.checkNotNullParameter(n00, "postNoticeStatus");
        return new j0(z, writerSuspendStatus0, z1, commentInputStatus0, postStatus0, n00);
    }

    public static j0 copy$default(j0 j00, boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1, CommentInputStatus commentInputStatus0, PostStatus postStatus0, N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            z = j00.a;
        }
        if((v & 2) != 0) {
            writerSuspendStatus0 = j00.b;
        }
        if((v & 4) != 0) {
            z1 = j00.c;
        }
        if((v & 8) != 0) {
            commentInputStatus0 = j00.d;
        }
        if((v & 16) != 0) {
            postStatus0 = j00.e;
        }
        if((v & 0x20) != 0) {
            n00 = j00.f;
        }
        return j00.copy(z, writerSuspendStatus0, z1, commentInputStatus0, postStatus0, n00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j0)) {
            return false;
        }
        if(this.a != ((j0)object0).a) {
            return false;
        }
        if(this.b != ((j0)object0).b) {
            return false;
        }
        if(this.c != ((j0)object0).c) {
            return false;
        }
        if(this.d != ((j0)object0).d) {
            return false;
        }
        return this.e == ((j0)object0).e ? A.areEqual(this.f, ((j0)object0).f) : false;
    }

    public final CommentInputStatus getCommentInputStatus() {
        return this.d;
    }

    public final N0 getPostNoticeStatus() {
        return this.f;
    }

    public final PostStatus getPostStatus() {
        return this.e;
    }

    public final WriterSuspendStatus getPostWriterSuspended() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + androidx.compose.animation.j0.f((this.b.hashCode() + Boolean.hashCode(this.a) * 0x1F) * 0x1F, 0x1F, this.c)) * 0x1F) * 0x1F;
    }

    public final boolean isMyPost() {
        return this.c;
    }

    public final boolean isTableCreator() {
        return this.a;
    }

    @Override
    public String toString() {
        return "OtablePostMenuAuthParam(isTableCreator=" + this.a + ", postWriterSuspended=" + this.b + ", isMyPost=" + this.c + ", commentInputStatus=" + this.d + ", postStatus=" + this.e + ", postNoticeStatus=" + this.f + ")";
    }
}

