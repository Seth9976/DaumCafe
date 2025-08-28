package Gc;

import Dc.f;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class a extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public a(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final h invoke(String s) {
        A.checkNotNullParameter(s, "grpId");
        return BaseUseCase.toAsyncState$default(this, ((HomeRepositoryImpl)this.a).checkCafeMemberExist(s), false, 1, null);
    }
}

