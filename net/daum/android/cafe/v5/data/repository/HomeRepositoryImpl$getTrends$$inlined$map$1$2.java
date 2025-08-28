package net.daum.android.cafe.v5.data.repository;

import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordDTO;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordModel;

public final class HomeRepositoryImpl.getTrends..inlined.map.1.2 implements i {
    public final i b;

    public HomeRepositoryImpl.getTrends..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getTrends..inlined.map.1.2.1 homeRepositoryImpl$getTrends$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getTrends..inlined.map.1.2.1) {
            homeRepositoryImpl$getTrends$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getTrends..inlined.map.1.2.1)d0;
            int v = homeRepositoryImpl$getTrends$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        HomeRepositoryImpl.getTrends..inlined.map.1.2.this = homeRepositoryImpl$getTrends$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return HomeRepositoryImpl.getTrends..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            homeRepositoryImpl$getTrends$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    HomeRepositoryImpl.getTrends..inlined.map.1.2.this = homeRepositoryImpl$getTrends$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return HomeRepositoryImpl.getTrends..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = homeRepositoryImpl$getTrends$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(homeRepositoryImpl$getTrends$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Iterable iterable0 = ((HomeTrendKeywordContentDTO)object0).getSearchTerms();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object3: iterable0) {
                    arrayList0.add(new HomeTrendKeywordModel(((HomeTrendKeywordDTO)object3).getTerm(), ((HomeTrendKeywordDTO)object3).isNew(), ((HomeTrendKeywordDTO)object3).getRankChange()));
                }
                HomeTrendKeywordItemModel homeTrendKeywordItemModel0 = new HomeTrendKeywordItemModel(arrayList0, ((HomeTrendKeywordContentDTO)object0).getTime(), ((HomeTrendKeywordContentDTO)object0).getShowBizBoard());
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$0 = null;
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$1 = null;
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$2 = null;
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$3 = null;
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.I$0 = 0;
                homeRepositoryImpl$getTrends$$inlined$map$1$2$10.label = 1;
                return this.b.emit(homeTrendKeywordItemModel0, homeRepositoryImpl$getTrends$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getTrends..inlined.map.1.2.1 homeRepositoryImpl$getTrends$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getTrends..inlined.map.1.2.1)homeRepositoryImpl$getTrends$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

