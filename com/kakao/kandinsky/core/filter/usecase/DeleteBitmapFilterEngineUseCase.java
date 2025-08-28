package com.kakao.kandinsky.core.filter.usecase;

import com.kakao.kandinsky.core.filter.repository.FilterRepository;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001A\u00020\u0006H\u0086B¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/kandinsky/core/filter/usecase/DeleteBitmapFilterEngineUseCase;", "", "Lcom/kakao/kandinsky/core/filter/repository/FilterRepository;", "filterRepository", "<init>", "(Lcom/kakao/kandinsky/core/filter/repository/FilterRepository;)V", "Lkotlin/L;", "invoke", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/core/filter/repository/FilterRepository;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DeleteBitmapFilterEngineUseCase {
    private final FilterRepository filterRepository;

    public DeleteBitmapFilterEngineUseCase(FilterRepository filterRepository0) {
        A.checkNotNullParameter(filterRepository0, "filterRepository");
        super();
        this.filterRepository = filterRepository0;
    }

    public final Object invoke(d d0) {
        Object object0 = this.filterRepository.deleteBitmapFilterEngine(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

