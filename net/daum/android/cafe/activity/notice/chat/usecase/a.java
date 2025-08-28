package net.daum.android.cafe.activity.notice.chat.usecase;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.repository.f;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class a extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public a(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final h invoke(Long long0) {
        return BaseUseCase.toAsyncState$default(this, this.a.getCafeChatInfoList(long0), false, 1, null);
    }

    public static h invoke$default(a a0, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = null;
        }
        return a0.invoke(long0);
    }
}

