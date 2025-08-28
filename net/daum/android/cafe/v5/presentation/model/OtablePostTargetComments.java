package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostTargetCommentsModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000F\b\u0007\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000ER\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostTargetComments;", "", "postOptions", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;", "targetComment", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "comments", "", "hasPrev", "", "hasNext", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;Ljava/util/List;ZZI)V", "getPostOptions", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;", "getTargetComment", "()Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "getComments", "()Ljava/util/List;", "getHasPrev", "()Z", "getHasNext", "getCommentsTotalCount", "()I", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostTargetComments {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostTargetComments$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostTargetCommentsModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostTargetComments;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((OtablePostTargetCommentsModel)a0), b0);
        }

        public OtablePostTargetComments from(OtablePostTargetCommentsModel otablePostTargetCommentsModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(otablePostTargetCommentsModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            OtablePostMoreComments otablePostMoreComments0 = OtablePostMoreComments.Companion.from(otablePostTargetCommentsModel0.getPrevComments(), b0);
            OtablePostMoreComments otablePostMoreComments1 = OtablePostMoreComments.Companion.from(otablePostTargetCommentsModel0.getNextComments(), b0);
            OtablePostComment otablePostComment0 = OtablePostComment.Companion.from(otablePostTargetCommentsModel0.getTargetComment(), b0);
            ArrayList arrayList0 = new ArrayList();
            arrayList0.addAll(otablePostMoreComments0.getComments());
            arrayList0.add(otablePostComment0);
            arrayList0.addAll(otablePostMoreComments1.getComments());
            P0 p00 = P0.Companion.from(otablePostTargetCommentsModel0.getPostOptions());
            boolean z = otablePostMoreComments0.getHasMore() && !otablePostMoreComments0.getComments().isEmpty();
            return !otablePostMoreComments1.getHasMore() || otablePostMoreComments1.getComments().isEmpty() ? new OtablePostTargetComments(p00, otablePostComment0, arrayList0, z, false, otablePostTargetCommentsModel0.getCommentsTotalCount()) : new OtablePostTargetComments(p00, otablePostComment0, arrayList0, z, true, otablePostTargetCommentsModel0.getCommentsTotalCount());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List comments;
    private final int commentsTotalCount;
    private final boolean hasNext;
    private final boolean hasPrev;
    private final P0 postOptions;
    private final OtablePostComment targetComment;

    static {
        OtablePostTargetComments.Companion = new Companion(null);
        OtablePostTargetComments.$stable = 8;
    }

    public OtablePostTargetComments(P0 p00, OtablePostComment otablePostComment0, List list0, boolean z, boolean z1, int v) {
        A.checkNotNullParameter(p00, "postOptions");
        A.checkNotNullParameter(otablePostComment0, "targetComment");
        A.checkNotNullParameter(list0, "comments");
        super();
        this.postOptions = p00;
        this.targetComment = otablePostComment0;
        this.comments = list0;
        this.hasPrev = z;
        this.hasNext = z1;
        this.commentsTotalCount = v;
    }

    public final List getComments() {
        return this.comments;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final boolean getHasPrev() {
        return this.hasPrev;
    }

    public final P0 getPostOptions() {
        return this.postOptions;
    }

    public final OtablePostComment getTargetComment() {
        return this.targetComment;
    }
}

