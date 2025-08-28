package Ic;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final Dc.h a;

    public h(Dc.h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final Dc.h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, String s1, CommentCreateRequestModel commentCreateRequestModel0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(commentCreateRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).modifyComment(v, s, s1, commentCreateRequestModel0), false, 1, null);
    }
}

