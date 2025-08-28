package net.daum.android.cafe.activity.popular.usecase;

import Ha.b;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.h;

public final class g extends BaseUseCase {
    public static final int $stable = 8;
    public final b a;

    public g(b b0) {
        A.checkNotNullParameter(b0, "stateHolder");
        super();
        this.a = b0;
    }

    public static void a(PopularPage popularPage0, PopularCardType popularCardType0, List list0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: popularPage0.getCards()) {
            if(((PopularCard)object0).getCardType() == popularCardType0) {
                arrayList0.add(object0);
            }
        }
        int v = 0;
        for(Object object1: arrayList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            NativeAdBinder nativeAdBinder0 = (NativeAdBinder)s0.getOrNull(list0, v);
            net.daum.android.cafe.v5.presentation.screen.composable.ad.g g0 = nativeAdBinder0 == null ? new h(true) : new net.daum.android.cafe.v5.presentation.screen.composable.ad.g(nativeAdBinder0);
            ((PopularCard)object1).setCafeAdState(g0);
            ++v;
        }
    }

    public final List invoke(List list0, List list1, List list2, List list3, List list4) {
        List list5;
        A.checkNotNullParameter(list0, "pages");
        A.checkNotNullParameter(list1, "dailyAds");
        A.checkNotNullParameter(list2, "weeklyAds");
        A.checkNotNullParameter(list3, "monthlyAds");
        A.checkNotNullParameter(list4, "dailyBannerAds");
        for(Object object0: list0) {
            PopularCategoryType popularCategoryType0 = ((PopularPage)object0).getCategory().getCategoryType();
            int[] arr_v = f.$EnumSwitchMapping$0;
            switch(arr_v[popularCategoryType0.ordinal()]) {
                case 1: {
                    list5 = list1;
                    break;
                }
                case 2: {
                    list5 = list2;
                    break;
                }
                case 3: {
                    list5 = list3;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            this.invoke(((PopularPage)object0), list5, (arr_v[((PopularPage)object0).getCategory().getCategoryType().ordinal()] == 1 ? list4 : h0.emptyList()));
        }
        return list0;
    }

    public final PopularPage invoke(PopularPage popularPage0, List list0, List list1) {
        A.checkNotNullParameter(popularPage0, "page");
        A.checkNotNullParameter(list0, "ads");
        A.checkNotNullParameter(list1, "bannerAds");
        g.a(popularPage0, PopularCardType.TYPE_NATIVE_AD, list0);
        g.a(popularPage0, PopularCardType.TYPE_BANNER_AD, list1);
        this.a.setCategory(popularPage0.getCategory());
        return popularPage0;
    }
}

