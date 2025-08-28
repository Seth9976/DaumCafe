package net.daum.android.cafe.activity.notice.chat.usecase;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.repository.f;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class c extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public c(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final h invoke() {
        return BaseUseCase.toAsyncState$default(this, this.a.getNoticeChatCount(), false, 1, null);
    }
}

