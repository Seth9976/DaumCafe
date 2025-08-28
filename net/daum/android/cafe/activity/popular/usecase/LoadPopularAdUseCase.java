package net.daum.android.cafe.activity.popular.usecase;

import U7.s;
import androidx.compose.animation.j0;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderCompat;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.h;

public final class LoadPopularAdUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeAdLoaderCompat a;
    public final g b;

    public LoadPopularAdUseCase(CafeAdLoaderCompat cafeAdLoaderCompat0, g g0) {
        A.checkNotNullParameter(cafeAdLoaderCompat0, "adLoader");
        A.checkNotNullParameter(g0, "setPopularStateUseCase");
        super();
        this.a = cafeAdLoaderCompat0;
        this.b = g0;
    }

    public static LinkedHashMap a(List list0, PopularCardType popularCardType0) {
        int v;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(list0, 10, 16));
        for(Object object0: list0) {
            PopularCategoryType popularCategoryType0 = ((PopularPage)object0).getCategory().getCategoryType();
            ArrayList arrayList0 = ((PopularPage)object0).getCards();
            Iterator iterator1 = arrayList0.iterator();
            while(true) {
                v = 0;
                if(!iterator1.hasNext()) {
                    break;
                }
                Object object1 = iterator1.next();
                PopularCard popularCard0 = (PopularCard)object1;
                if(popularCard0.getCardType() == popularCardType0) {
                    popularCard0.setCafeAdState(new h(false));
                }
            }
            if(!arrayList0.isEmpty()) {
                for(Object object2: arrayList0) {
                    if(((PopularCard)object2).getCardType() == popularCardType0) {
                        ++v;
                        if(v < 0) {
                            h0.throwCountOverflow();
                        }
                    }
                }
            }
            Pair pair0 = t.to(popularCategoryType0, v);
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        return linkedHashMap0;
    }

    public final kotlinx.coroutines.flow.h invoke(e e0, List list0) {
        A.checkNotNullParameter(e0, "adLoader");
        A.checkNotNullParameter(list0, "popularPages");
        LinkedHashMap linkedHashMap0 = LoadPopularAdUseCase.a(list0, PopularCardType.TYPE_NATIVE_AD);
        LinkedHashMap linkedHashMap1 = LoadPopularAdUseCase.a(list0, PopularCardType.TYPE_BANNER_AD);
        NativeAdLoader nativeAdLoader0 = (NativeAdLoader)e0.getNativeAds().get(0);
        Integer integer0 = (Integer)linkedHashMap0.get(PopularCategoryType.CATEGORY_DAILY);
        kotlinx.coroutines.flow.h h0 = this.a.invoke(nativeAdLoader0, integer0);
        NativeAdLoader nativeAdLoader1 = (NativeAdLoader)e0.getNativeAds().get(1);
        Integer integer1 = (Integer)linkedHashMap0.get(PopularCategoryType.CATEGORY_WEEKLY);
        kotlinx.coroutines.flow.h h1 = this.a.invoke(nativeAdLoader1, integer1);
        NativeAdLoader nativeAdLoader2 = (NativeAdLoader)e0.getNativeAds().get(2);
        Integer integer2 = (Integer)linkedHashMap0.get(PopularCategoryType.CATEGORY_MONTHLY);
        kotlinx.coroutines.flow.h h2 = this.a.invoke(nativeAdLoader2, integer2);
        Integer integer3 = (Integer)linkedHashMap1.get(PopularCategoryType.CATEGORY_DAILY);
        return BaseUseCase.toAsyncState$default(this, j.combine(h0, h1, h2, this.a.invoke(e0.getBannerAd(), integer3), new s(list0, null) {
            final List $popularPages;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                LoadPopularAdUseCase.this = loadPopularAdUseCase0;
                this.$popularPages = list0;
                super(5, d0);
            }

            @Override  // U7.s
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                return this.invoke(((List)object0), ((List)object1), ((List)object2), ((List)object3), ((d)object4));
            }

            public final Object invoke(List list0, List list1, List list2, List list3, d d0) {
                net.daum.android.cafe.activity.popular.usecase.LoadPopularAdUseCase.invoke.1 loadPopularAdUseCase$invoke$10 = new net.daum.android.cafe.activity.popular.usecase.LoadPopularAdUseCase.invoke.1(LoadPopularAdUseCase.this, this.$popularPages, d0);
                loadPopularAdUseCase$invoke$10.L$0 = list0;
                loadPopularAdUseCase$invoke$10.L$1 = list1;
                loadPopularAdUseCase$invoke$10.L$2 = list2;
                loadPopularAdUseCase$invoke$10.L$3 = list3;
                return loadPopularAdUseCase$invoke$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                List list1 = (List)this.L$1;
                List list2 = (List)this.L$2;
                List list3 = (List)this.L$3;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return LoadPopularAdUseCase.this.b.invoke(this.$popularPages, list0, list1, list2, list3);
            }
        }), false, 1, null);
    }
}

