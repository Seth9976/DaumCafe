package net.daum.android.cafe.v5.presentation.model.home;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.home.HomeBannersItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHeaderItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHeaderUnknownItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeNoticeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeBannersItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderUnknownItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeNoticeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface HomeHeaderItem extends HomeItem {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHeaderItemModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        static final Companion $$INSTANCE;

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }

        public final HomeHeaderItem from(HomeHeaderItemModel homeHeaderItemModel0) {
            A.checkNotNullParameter(homeHeaderItemModel0, "model");
            if(homeHeaderItemModel0 instanceof HomeNoticeItemModel) {
                return HomeNoticeItem.Companion.from(((HomeNoticeItemModel)homeHeaderItemModel0));
            }
            if(homeHeaderItemModel0 instanceof HomeBannersItemModel) {
                return HomeBannersItem.Companion.from(((HomeBannersItemModel)homeHeaderItemModel0));
            }
            if(homeHeaderItemModel0 instanceof HomeQuickIconsItemModel) {
                return HomeQuickIconsItem.Companion.from(((HomeQuickIconsItemModel)homeHeaderItemModel0));
            }
            if(!(homeHeaderItemModel0 instanceof HomeHeaderUnknownItemModel)) {
                throw new NoWhenBranchMatchedException();
            }
            return HomeHeaderUnknownItem.Companion.from(((HomeHeaderUnknownItemModel)homeHeaderItemModel0));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class DefaultImpls {
        @Deprecated
        public static String getContentType(HomeHeaderItem homeHeaderItem0) {
            return homeHeaderItem0.super.getContentType();
        }

        @Deprecated
        public static boolean hasBottomSpace(HomeHeaderItem homeHeaderItem0) {
            return homeHeaderItem0.super.hasBottomSpace();
        }
    }

    public static final Companion Companion;

    static {
        HomeHeaderItem.Companion = Companion.$$INSTANCE;
    }
}

