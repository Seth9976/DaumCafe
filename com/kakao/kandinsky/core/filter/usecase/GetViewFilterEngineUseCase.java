package com.kakao.kandinsky.core.filter.usecase;

import com.kakao.kandinsky.core.filter.ViewFilterEngine;
import com.kakao.kandinsky.core.filter.repository.FilterRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000F\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001A\u00020\u0006H\u0086\u0002R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/core/filter/usecase/GetViewFilterEngineUseCase;", "", "filterRepository", "Lcom/kakao/kandinsky/core/filter/repository/FilterRepository;", "(Lcom/kakao/kandinsky/core/filter/repository/FilterRepository;)V", "invoke", "Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GetViewFilterEngineUseCase {
    private final FilterRepository filterRepository;

    public GetViewFilterEngineUseCase(FilterRepository filterRepository0) {
        A.checkNotNullParameter(filterRepository0, "filterRepository");
        super();
        this.filterRepository = filterRepository0;
    }

    public final ViewFilterEngine invoke() {
        return this.filterRepository.getFilterEngine();
    }
}

