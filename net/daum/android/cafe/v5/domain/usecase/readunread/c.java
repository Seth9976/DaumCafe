package net.daum.android.cafe.v5.domain.usecase.readunread;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class c implements h {
    public final h b;

    public c(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        GetReadPostLatestCommentIdUseCase.asFlow..inlined.map.1.2 getReadPostLatestCommentIdUseCase$asFlow$$inlined$map$1$20 = new GetReadPostLatestCommentIdUseCase.asFlow..inlined.map.1.2(i0);
        Object object0 = this.b.collect(getReadPostLatestCommentIdUseCase$asFlow$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

