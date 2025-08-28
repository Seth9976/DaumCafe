package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostTargetCommentsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "postOptions", "Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "targetComment", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "prevComments", "Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;", "nextComments", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;I)V", "getPostOptions", "()Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "getTargetComment", "()Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "getPrevComments", "()Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;", "getNextComments", "getCommentsTotalCount", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostTargetCommentsModel implements a {
    public static final int $stable = 8;
    private final int commentsTotalCount;
    private final OtablePostMoreCommentsModel nextComments;
    private final PostOptionsModel postOptions;
    private final OtablePostMoreCommentsModel prevComments;
    private final OtablePostCommentModel targetComment;

    public OtablePostTargetCommentsModel(PostOptionsModel postOptionsModel0, OtablePostCommentModel otablePostCommentModel0, OtablePostMoreCommentsModel otablePostMoreCommentsModel0, OtablePostMoreCommentsModel otablePostMoreCommentsModel1, int v) {
        A.checkNotNullParameter(postOptionsModel0, "postOptions");
        A.checkNotNullParameter(otablePostCommentModel0, "targetComment");
        A.checkNotNullParameter(otablePostMoreCommentsModel0, "prevComments");
        A.checkNotNullParameter(otablePostMoreCommentsModel1, "nextComments");
        super();
        this.postOptions = postOptionsModel0;
        this.targetComment = otablePostCommentModel0;
        this.prevComments = otablePostMoreCommentsModel0;
        this.nextComments = otablePostMoreCommentsModel1;
        this.commentsTotalCount = v;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final OtablePostMoreCommentsModel getNextComments() {
        return this.nextComments;
    }

    public final PostOptionsModel getPostOptions() {
        return this.postOptions;
    }

    public final OtablePostMoreCommentsModel getPrevComments() {
        return this.prevComments;
    }

    public final OtablePostCommentModel getTargetComment() {
        return this.targetComment;
    }
}

