package Ic;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.presentation.model.request.CommentMoreDirection;
import net.daum.android.cafe.v5.presentation.model.request.CommentSortType;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;

public final class f extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public f(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, CommentSortType commentSortType0, OtableRequestCommentId otableRequestCommentId0, CommentMoreDirection commentMoreDirection0, int v1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(commentSortType0, "sort");
        A.checkNotNullParameter(otableRequestCommentId0, "targetComment");
        A.checkNotNullParameter(commentMoreDirection0, "direction");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOtablePostMoreComments(v, s, commentSortType0.getString(), otableRequestCommentId0.getId(), commentMoreDirection0.getString(), v1, otableRequestCommentId0.getRootCommentId()), false, 1, null);
    }
}

