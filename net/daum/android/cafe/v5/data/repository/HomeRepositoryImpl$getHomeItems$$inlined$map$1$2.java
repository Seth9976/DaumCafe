package net.daum.android.cafe.v5.data.repository;

import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.data.model.home.HomeHeaderUnknownItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeUnknownItemDTO;
import net.daum.android.cafe.v5.domain.model.home.HomeHeaderUnknownItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeUnknownItemModel;

public final class HomeRepositoryImpl.getHomeItems..inlined.map.1.2 implements i {
    public final i b;
    public final boolean c;
    public final String d;

    public HomeRepositoryImpl.getHomeItems..inlined.map.1.2(i i0, boolean z, String s) {
        this.b = i0;
        this.c = z;
        this.d = s;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        HomeItemModel homeItemModel0;
        net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems..inlined.map.1.2.1 homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems..inlined.map.1.2.1) {
            homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems..inlined.map.1.2.1)d0;
            int v = homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        HomeRepositoryImpl.getHomeItems..inlined.map.1.2.this = homeRepositoryImpl$getHomeItems$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return HomeRepositoryImpl.getHomeItems..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    HomeRepositoryImpl.getHomeItems..inlined.map.1.2.this = homeRepositoryImpl$getHomeItems$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return HomeRepositoryImpl.getHomeItems..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                for(Object object3: ((List)object0)) {
                    HomeItemDTO homeItemDTO0 = (HomeItemDTO)object3;
                    boolean z = this.c;
                    if(homeItemDTO0 instanceof HomeUnknownItemDTO) {
                        homeItemModel0 = new HomeUnknownItemModel(((HomeUnknownItemDTO)homeItemDTO0).getMessage(), z);
                    }
                    else if(homeItemDTO0 instanceof HomeHeaderUnknownItemDTO) {
                        homeItemModel0 = new HomeHeaderUnknownItemModel(((HomeHeaderUnknownItemDTO)homeItemDTO0).getMessage(), z);
                    }
                    else if(homeItemDTO0 instanceof HomeQuickIconsItemDTO) {
                        homeItemModel0 = ((HomeQuickIconsItemDTO)homeItemDTO0).toModel(this.d);
                    }
                    else {
                        homeItemModel0 = (HomeItemModel)homeItemDTO0.toModel();
                    }
                    arrayList0.add(homeItemModel0);
                }
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$0 = null;
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$1 = null;
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$2 = null;
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$3 = null;
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.I$0 = 0;
                homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.label = 1;
                return this.b.emit(arrayList0, homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems..inlined.map.1.2.1 homeRepositoryImpl$getHomeItems$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems..inlined.map.1.2.1)homeRepositoryImpl$getHomeItems$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

