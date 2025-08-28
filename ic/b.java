package Ic;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;

public final class b extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public b(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s, CommentCreateRequestModel commentCreateRequestModel0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(commentCreateRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).createComment(v, s, commentCreateRequestModel0), false, 1, null);
    }
}

