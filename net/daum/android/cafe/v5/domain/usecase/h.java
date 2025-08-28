package net.daum.android.cafe.v5.domain.usecase;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.request.OtableGrammarCheckRequestModel;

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

    public final kotlinx.coroutines.flow.h invoke(OtableGrammarCheckRequestModel otableGrammarCheckRequestModel0) {
        A.checkNotNullParameter(otableGrammarCheckRequestModel0, "requestModel");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getGrammarErrors(otableGrammarCheckRequestModel0), false, 1, null);
    }
}

