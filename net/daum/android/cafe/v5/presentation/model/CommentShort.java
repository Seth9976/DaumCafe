package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.BestCommentSummaryModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001E2\u00020\u0001:\u0001\u001EB/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J;\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CommentShort;", "", "tableId", "", "postId", "", "commentId", "author", "comment", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getCommentId", "getAuthor", "getComment", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentShort {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CommentShort$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/BestCommentSummaryModel;", "Lnet/daum/android/cafe/v5/presentation/model/CommentShort;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((BestCommentSummaryModel)a0));
        }

        public CommentShort from(BestCommentSummaryModel bestCommentSummaryModel0) {
            A.checkNotNullParameter(bestCommentSummaryModel0, "model");
            return new CommentShort(bestCommentSummaryModel0.getTableId(), bestCommentSummaryModel0.getPostId(), bestCommentSummaryModel0.getCommentId(), bestCommentSummaryModel0.getWriterNickname(), bestCommentSummaryModel0.getContentSummary());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String author;
    private final String comment;
    private final String commentId;
    private final String postId;
    private final long tableId;

    static {
        CommentShort.Companion = new Companion(null);
    }

    public CommentShort(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "author");
        A.checkNotNullParameter(s3, "comment");
        super();
        this.tableId = v;
        this.postId = s;
        this.commentId = s1;
        this.author = s2;
        this.comment = s3;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.commentId;
    }

    public final String component4() {
        return this.author;
    }

    public final String component5() {
        return this.comment;
    }

    public final CommentShort copy(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "author");
        A.checkNotNullParameter(s3, "comment");
        return new CommentShort(v, s, s1, s2, s3);
    }

    public static CommentShort copy$default(CommentShort commentShort0, long v, String s, String s1, String s2, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = commentShort0.tableId;
        }
        if((v1 & 2) != 0) {
            s = commentShort0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = commentShort0.commentId;
        }
        if((v1 & 8) != 0) {
            s2 = commentShort0.author;
        }
        if((v1 & 16) != 0) {
            s3 = commentShort0.comment;
        }
        return commentShort0.copy(v, s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CommentShort)) {
            return false;
        }
        if(this.tableId != ((CommentShort)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((CommentShort)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((CommentShort)object0).commentId)) {
            return false;
        }
        return A.areEqual(this.author, ((CommentShort)object0).author) ? A.areEqual(this.comment, ((CommentShort)object0).comment) : false;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    @Override
    public int hashCode() {
        return this.comment.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.commentId), 0x1F, this.author);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("CommentShort(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", commentId=", this.commentId, ", author=", this.author);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", comment=", this.comment, ")");
    }
}

