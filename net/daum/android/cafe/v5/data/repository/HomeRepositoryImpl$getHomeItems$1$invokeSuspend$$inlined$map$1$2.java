package net.daum.android.cafe.v5.data.repository;

import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.v5.domain.model.home.HomeItemsModel;
import net.daum.android.cafe.v5.domain.model.home.HomeNoticeItemModel;

public final class HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2 implements i {
    public final i b;
    public final int c;
    public final HomeRepositoryImpl d;
    public final InitInfo e;

    public HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2(i i0, int v, HomeRepositoryImpl homeRepositoryImpl0, InitInfo initInfo0) {
        this.b = i0;
        this.c = v;
        this.d = homeRepositoryImpl0;
        this.e = initInfo0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.1 homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.1) {
            homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.1)d0;
            int v = homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.this = homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.this = homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                HomeNoticeItemModel homeNoticeItemModel0 = this.c == 1 ? HomeRepositoryImpl.access$toNoticeItem(this.d, this.e) : null;
                HomeItemsModel homeItemsModel0 = new HomeItemsModel(this.c == 1, s0.plus(h0.listOfNotNull(homeNoticeItemModel0), ((List)object0)));
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$0 = null;
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$1 = null;
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$2 = null;
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$3 = null;
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.I$0 = 0;
                homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.label = 1;
                return this.b.emit(homeItemsModel0, homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.1 homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1.invokeSuspend..inlined.map.1.2.1)homeRepositoryImpl$getHomeItems$1$invokeSuspend$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

