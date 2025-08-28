package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.v5.presentation.model.CommentType;

public final class g {
    public static final int $stable;
    public static final f Companion;
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final int e;
    public final OffsetDateTime f;
    public final OffsetDateTime g;
    public final boolean h;
    public final CommentType i;
    public final String j;
    public final String k;
    public final CommentStatus l;
    public final i m;

    static {
        g.Companion = new f(null);
        g.$stable = 8;
    }

    public g(String s, long v, String s1, String s2, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, CommentType commentType0, String s3, String s4, CommentStatus commentStatus0, i i0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentType0, "commentType");
        A.checkNotNullParameter(s4, "rootCommentId");
        A.checkNotNullParameter(commentStatus0, "status");
        super();
        this.a = s;
        this.b = v;
        this.c = s1;
        this.d = s2;
        this.e = v1;
        this.f = offsetDateTime0;
        this.g = offsetDateTime1;
        this.h = z;
        this.i = commentType0;
        this.j = s3;
        this.k = s4;
        this.l = commentStatus0;
        this.m = i0;
    }

    public final String component1() {
        return this.a;
    }

    public final String component10() {
        return this.j;
    }

    public final String component11() {
        return this.k;
    }

    public final CommentStatus component12() {
        return this.l;
    }

    public final i component13() {
        return this.m;
    }

    public final long component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final OffsetDateTime component6() {
        return this.f;
    }

    public final OffsetDateTime component7() {
        return this.g;
    }

    public final boolean component8() {
        return this.h;
    }

    public final CommentType component9() {
        return this.i;
    }

    public final g copy(String s, long v, String s1, String s2, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, CommentType commentType0, String s3, String s4, CommentStatus commentStatus0, i i0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentType0, "commentType");
        A.checkNotNullParameter(s4, "rootCommentId");
        A.checkNotNullParameter(commentStatus0, "status");
        return new g(s, v, s1, s2, v1, offsetDateTime0, offsetDateTime1, z, commentType0, s3, s4, commentStatus0, i0);
    }

    public static g copy$default(g g0, String s, long v, String s1, String s2, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, CommentType commentType0, String s3, String s4, CommentStatus commentStatus0, i i0, int v2, Object object0) {
        String s5 = (v2 & 1) == 0 ? s : g0.a;
        long v3 = (v2 & 2) == 0 ? v : g0.b;
        String s6 = (v2 & 4) == 0 ? s1 : g0.c;
        String s7 = (v2 & 8) == 0 ? s2 : g0.d;
        int v4 = (v2 & 16) == 0 ? v1 : g0.e;
        OffsetDateTime offsetDateTime2 = (v2 & 0x20) == 0 ? offsetDateTime0 : g0.f;
        OffsetDateTime offsetDateTime3 = (v2 & 0x40) == 0 ? offsetDateTime1 : g0.g;
        boolean z1 = (v2 & 0x80) == 0 ? z : g0.h;
        CommentType commentType1 = (v2 & 0x100) == 0 ? commentType0 : g0.i;
        String s8 = (v2 & 0x200) == 0 ? s3 : g0.j;
        String s9 = (v2 & 0x400) == 0 ? s4 : g0.k;
        CommentStatus commentStatus1 = (v2 & 0x800) == 0 ? commentStatus0 : g0.l;
        return (v2 & 0x1000) == 0 ? g0.copy(s5, v3, s6, s7, v4, offsetDateTime2, offsetDateTime3, z1, commentType1, s8, s9, commentStatus1, i0) : g0.copy(s5, v3, s6, s7, v4, offsetDateTime2, offsetDateTime3, z1, commentType1, s8, s9, commentStatus1, g0.m);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g)object0).a)) {
            return false;
        }
        if(this.b != ((g)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((g)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((g)object0).d)) {
            return false;
        }
        if(this.e != ((g)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((g)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((g)object0).g)) {
            return false;
        }
        if(this.h != ((g)object0).h) {
            return false;
        }
        if(this.i != ((g)object0).i) {
            return false;
        }
        if(!A.areEqual(this.j, ((g)object0).j)) {
            return false;
        }
        if(!A.areEqual(this.k, ((g)object0).k)) {
            return false;
        }
        return this.l == ((g)object0).l ? A.areEqual(this.m, ((g)object0).m) : false;
    }

    public final String getCommentId() {
        return this.a;
    }

    public final CommentType getCommentType() {
        return this.i;
    }

    public final String getContent() {
        return this.d;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.f;
    }

    public final boolean getHasTextContent() {
        return !T.isBlank(this.d);
    }

    public final int getLikeCount() {
        return this.e;
    }

    public final String getPostId() {
        return this.c;
    }

    public final String getReplyTo() {
        return this.j;
    }

    public final String getRootCommentId() {
        return this.k;
    }

    public final CommentStatus getStatus() {
        return this.l;
    }

    public final long getTableId() {
        return this.b;
    }

    public final i getThumbnail() {
        return this.m;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.g;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e(((this.i.hashCode() + j0.f(z.c(this.g, z.c(this.f, j0.c(this.e, j0.e(j0.e(a.c(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F), 0x1F), 0x1F), 0x1F, this.h)) * 0x1F + (this.j == null ? 0 : this.j.hashCode())) * 0x1F, 0x1F, this.k);
        int v2 = this.l.hashCode();
        i i0 = this.m;
        if(i0 != null) {
            v = i0.hashCode();
        }
        return (v2 + v1) * 0x1F + v;
    }

    public final boolean isNew() {
        return this.h;
    }

    public final boolean isRestricted() {
        return this.l == CommentStatus.TEMPORARY_RESTRICTED || this.l == CommentStatus.ADMIN_DELETED;
    }

    @Override
    public String toString() {
        return "OcafeProfileCommentInfo(commentId=" + this.a + ", tableId=" + this.b + ", postId=" + this.c + ", content=" + this.d + ", likeCount=" + this.e + ", createdAt=" + this.f + ", updatedAt=" + this.g + ", isNew=" + this.h + ", commentType=" + this.i + ", replyTo=" + this.j + ", rootCommentId=" + this.k + ", status=" + this.l + ", thumbnail=" + this.m + ")";
    }
}

