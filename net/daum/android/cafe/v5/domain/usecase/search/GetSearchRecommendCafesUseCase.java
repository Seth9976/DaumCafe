package net.daum.android.cafe.v5.domain.usecase.search;

import Cc.a;
import U7.q;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordContentDTO;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class GetSearchRecommendCafesUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final a a;

    public GetSearchRecommendCafesUseCase(a a0) {
        A.checkNotNullParameter(a0, "homeApi");
        super();
        this.a = a0;
    }

    public final h invoke() {
        return BaseUseCase.toAsyncState$default(this, new net.daum.android.cafe.v5.domain.usecase.search.a(j.catch(this.a.getTrends(), new q() {
            private Object L$0;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.v5.domain.usecase.search.GetSearchRecommendCafesUseCase.invoke.1 getSearchRecommendCafesUseCase$invoke$10 = new net.daum.android.cafe.v5.domain.usecase.search.GetSearchRecommendCafesUseCase.invoke.1(d0);
                getSearchRecommendCafesUseCase$invoke$10.L$0 = i0;
                return getSearchRecommendCafesUseCase$invoke$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        HomeTrendKeywordContentDTO homeTrendKeywordContentDTO0 = new HomeTrendKeywordContentDTO(h0.emptyList(), "", false);
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(homeTrendKeywordContentDTO0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        })), false, 1, null);
    }
}

