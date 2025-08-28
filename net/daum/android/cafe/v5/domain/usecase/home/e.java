package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.f;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class e extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public e(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final h invoke(List list0) {
        A.checkNotNullParameter(list0, "grpCodeList");
        return BaseUseCase.toAsyncState$default(this, ((HomeRepositoryImpl)this.a).getHotPlaces(list0), false, 1, null);
    }
}

