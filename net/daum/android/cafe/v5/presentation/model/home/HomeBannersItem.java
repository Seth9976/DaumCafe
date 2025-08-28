package net.daum.android.cafe.v5.presentation.model.home;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeBannerModel;
import net.daum.android.cafe.v5.domain.model.home.HomeBannersItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeBannersItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "banners", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeBanner;", "<init>", "(Ljava/util/List;)V", "getBanners", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeBannersItem implements HomeHeaderItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeBannersItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeBannersItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeBannersItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeBannersItemModel)a0));
        }

        public HomeBannersItem from(HomeBannersItemModel homeBannersItemModel0) {
            A.checkNotNullParameter(homeBannersItemModel0, "model");
            Iterable iterable0 = homeBannersItemModel0.getBanners();
            net.daum.android.cafe.v5.presentation.model.home.HomeBanner.Companion homeBanner$Companion0 = HomeBanner.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeBanner$Companion0.from(((HomeBannerModel)object0)));
            }
            return new HomeBannersItem(arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List banners;

    static {
        HomeBannersItem.Companion = new Companion(null);
        HomeBannersItem.$stable = 8;
    }

    public HomeBannersItem(List list0) {
        A.checkNotNullParameter(list0, "banners");
        super();
        this.banners = list0;
    }

    public final List component1() {
        return this.banners;
    }

    public final HomeBannersItem copy(List list0) {
        A.checkNotNullParameter(list0, "banners");
        return new HomeBannersItem(list0);
    }

    public static HomeBannersItem copy$default(HomeBannersItem homeBannersItem0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeBannersItem0.banners;
        }
        return homeBannersItem0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeBannersItem ? A.areEqual(this.banners, ((HomeBannersItem)object0).banners) : false;
    }

    public final List getBanners() {
        return this.banners;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return super.getContentType();
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.banners.hashCode();
    }

    @Override
    public String toString() {
        return "HomeBannersItem(banners=" + this.banners + ")";
    }
}

