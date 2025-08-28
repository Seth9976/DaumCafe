package net.daum.android.cafe.v5.presentation.model.home;

import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.random.g;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001A\u00020\tH\u0016J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\t2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "type", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterType;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterType;)V", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterType;", "hasBottomSpace", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeFooterItem implements HomeItem {
    public static final int $stable;
    private final HomeFooterType type;

    public HomeFooterItem() {
        this(null, 1, null);
    }

    public HomeFooterItem(HomeFooterType homeFooterType0) {
        A.checkNotNullParameter(homeFooterType0, "type");
        super();
        this.type = homeFooterType0;
    }

    public HomeFooterItem(HomeFooterType homeFooterType0, int v, s s0) {
        if((v & 1) != 0) {
            homeFooterType0 = (HomeFooterType)s0.random(HomeFooterType.getEntries(), g.Default);
        }
        this(homeFooterType0);
    }

    public final HomeFooterType component1() {
        return this.type;
    }

    public final HomeFooterItem copy(HomeFooterType homeFooterType0) {
        A.checkNotNullParameter(homeFooterType0, "type");
        return new HomeFooterItem(homeFooterType0);
    }

    public static HomeFooterItem copy$default(HomeFooterItem homeFooterItem0, HomeFooterType homeFooterType0, int v, Object object0) {
        if((v & 1) != 0) {
            homeFooterType0 = homeFooterItem0.type;
        }
        return homeFooterItem0.copy(homeFooterType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeFooterItem ? this.type == ((HomeFooterItem)object0).type : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final HomeFooterType getType() {
        return this.type;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return false;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode();
    }

    @Override
    public String toString() {
        return "HomeFooterItem(type=" + this.type + ")";
    }
}

