package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class c implements h {
    public final h b;
    public final GetCafeUploadArticleVideoUploadFlowUseCase c;

    public c(h h0, GetCafeUploadArticleVideoUploadFlowUseCase getCafeUploadArticleVideoUploadFlowUseCase0) {
        this.b = h0;
        this.c = getCafeUploadArticleVideoUploadFlowUseCase0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$20 = new GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

