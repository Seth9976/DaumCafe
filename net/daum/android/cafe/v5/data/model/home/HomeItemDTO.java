package net.daum.android.cafe.v5.data.model.home;

import Tb.h;
import kotlin.Metadata;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u0082\u0001\u000F\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u000F\u0010\u0011\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "Companion", "Lnet/daum/android/cafe/v5/data/model/home/HomeAdItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeBannersItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHeaderUnknownItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTableItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopUnknownItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeUnknownItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = h.class)
public interface HomeItemDTO extends a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        static final Companion $$INSTANCE;

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }

        public final b serializer() {
            return new h();
        }
    }

    public static final Companion Companion;

    static {
        HomeItemDTO.Companion = Companion.$$INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    net.daum.android.cafe.v5.domain.base.a toModel();
}

