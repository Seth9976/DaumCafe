package net.daum.android.cafe.v5.domain.usecase;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.domain.model.request.CommentPagingInfoRequestModel;

public final class d extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public d(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(OcafeProfileLookupModel ocafeProfileLookupModel0, CommentPagingInfoRequestModel commentPagingInfoRequestModel0) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "lookupInfo");
        A.checkNotNullParameter(commentPagingInfoRequestModel0, "pagingInfo");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOcafeProfileComments(ocafeProfileLookupModel0.getProfileId(), ocafeProfileLookupModel0.getTableId(), commentPagingInfoRequestModel0), false, 1, null);
    }
}

