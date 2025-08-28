package net.daum.android.cafe.v5.domain.usecase.shot;

import Dc.j;
import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchPostModel;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchResultModel;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;

public final class SearchShotUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final j a;

    public SearchShotUseCase(j j0) {
        A.checkNotNullParameter(j0, "repository");
        super();
        this.a = j0;
    }

    public final h invoke(ShotSearchRequestModel shotSearchRequestModel0) {
        A.checkNotNullParameter(shotSearchRequestModel0, "request");
        return BaseUseCase.toAsyncState$default(this, ((OcafeSearchShotRepositoryImpl)this.a).getShotSearchResult(shotSearchRequestModel0), false, null, null, new p(null) {
            final ShotSearchRequestModel $request;
            Object L$0;
            int label;

            {
                this.$request = shotSearchRequestModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.shot.SearchShotUseCase.invoke.1(this.$request, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeShotSearchResultModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeShotSearchResultModel ocafeShotSearchResultModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.shot.SearchShotUseCase.invoke.1)this.create(ocafeShotSearchResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeShotSearchResultModel ocafeShotSearchResultModel0 = (OcafeShotSearchResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Iterable iterable0 = ocafeShotSearchResultModel0.getList();
                ShotSearchRequestModel shotSearchRequestModel0 = this.$request;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object1: iterable0) {
                    arrayList0.add(OcafeShotSearchPostModel.copy$default(((OcafeShotSearchPostModel)object1), 0L, null, null, null, null, false, null, null, null, null, null, 0, 0, false, null, s0.take(s0.sortedWith(((OcafeShotSearchPostModel)object1).getShots(), new e(shotSearchRequestModel0)), 3), null, null, false, 0x77FFF, null));
                }
                return OcafeShotSearchResultModel.copy$default(ocafeShotSearchResultModel0, arrayList0, null, 0, 0, null, false, 62, null);
            }
        }, 7, null);
    }
}

