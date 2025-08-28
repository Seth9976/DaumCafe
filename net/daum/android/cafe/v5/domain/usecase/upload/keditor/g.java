package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class g implements h {
    public final h b;
    public final GetOtableUploadPostVideoFlowUseCase c;

    public g(h h0, GetOtableUploadPostVideoFlowUseCase getOtableUploadPostVideoFlowUseCase0) {
        this.b = h0;
        this.c = getOtableUploadPostVideoFlowUseCase0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$20 = new GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

