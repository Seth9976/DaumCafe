package Ic;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public g(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, OtableRequestCommentId otableRequestCommentId0, int v1, boolean z) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(otableRequestCommentId0, "targetComment");
        return z ? BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOtablePostTargetClosestComments(v, s, otableRequestCommentId0.getId(), v1, otableRequestCommentId0.getRootCommentId()), false, 1, null) : BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOtablePostTargetComments(v, s, otableRequestCommentId0.getId(), v1, otableRequestCommentId0.getRootCommentId()), false, 1, null);
    }
}

