package net.daum.android.cafe.v5.domain.usecase;

import Dc.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;

public final class c extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public c(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(OcafeProfileLookupModel ocafeProfileLookupModel0) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "lookupInfo");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getOcafeProfileCommentCount(ocafeProfileLookupModel0.getProfileId(), ocafeProfileLookupModel0.getTableId()), false, 1, null);
    }
}

