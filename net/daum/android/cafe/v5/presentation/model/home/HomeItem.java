package net.daum.android.cafe.v5.presentation.model.home;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.home.HomeAdItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHeaderItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeMyCafePopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTableItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeUnknownItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\b\u0010\u0006\u001A\u00020\u0007H\u0016R\u0014\u0010\u0002\u001A\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0004\u0010\u0005\u0082\u0001\u000E\t\n\u000B\f\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "", "contentType", "", "getContentType", "()Ljava/lang/String;", "hasBottomSpace", "", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAdItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItems;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTableItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeUnknownItem;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface HomeItem {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        static final Companion $$INSTANCE;

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }

        public final HomeItem from(HomeItemModel homeItemModel0) {
            A.checkNotNullParameter(homeItemModel0, "model");
            if(homeItemModel0 instanceof HomeTopItemModel) {
                return HomeTopItem.Companion.from(((HomeTopItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeHeaderItemModel) {
                return HomeHeaderItem.Companion.from(((HomeHeaderItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeAdItemModel) {
                return new HomeAdItem(((HomeAdItemModel)homeItemModel0).getId());
            }
            if(homeItemModel0 instanceof HomeHotPlaceItemModel) {
                return HomeHotPlaceItem.Companion.from(((HomeHotPlaceItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeTrendKeywordItemModel) {
                return HomeTrendKeywordItem.Companion.from(((HomeTrendKeywordItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeRecommendTableItemModel) {
                return HomeRecommendTableItem.Companion.from(((HomeRecommendTableItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeCategoryPopularArticleItemModel) {
                return HomeCategoryPopularArticleItem.Companion.from(((HomeCategoryPopularArticleItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeRecommendCafeItemModel) {
                return HomeRecommendCafeItem.Companion.from(((HomeRecommendCafeItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeAllCafePopularArticleItemModel) {
                return HomeAllCafePopularArticleItem.Companion.from(((HomeAllCafePopularArticleItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeMyCafePopularArticleItemModel) {
                return HomeMyCafePopularArticleItem.Companion.from(((HomeMyCafePopularArticleItemModel)homeItemModel0));
            }
            if(homeItemModel0 instanceof HomeRecommendFanCafeItemModel) {
                return HomeRecommendFanCafeItem.Companion.from(((HomeRecommendFanCafeItemModel)homeItemModel0));
            }
            if(!(homeItemModel0 instanceof HomeUnknownItemModel)) {
                throw new NoWhenBranchMatchedException();
            }
            return HomeUnknownItem.Companion.from(((HomeUnknownItemModel)homeItemModel0));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class DefaultImpls {
        @Deprecated
        public static String getContentType(HomeItem homeItem0) {
            return homeItem0.super.getContentType();
        }

        @Deprecated
        public static boolean hasBottomSpace(HomeItem homeItem0) {
            return homeItem0.super.hasBottomSpace();
        }
    }

    public static final Companion Companion;

    static {
        HomeItem.Companion = Companion.$$INSTANCE;
    }

    default String getContentType() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        return s;
    }

    default boolean hasBottomSpace() {
        return true;
    }
}

