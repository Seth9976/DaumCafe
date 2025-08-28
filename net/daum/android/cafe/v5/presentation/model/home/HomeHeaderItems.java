package net.daum.android.cafe.v5.presentation.model.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001A\u00020\nH\u0016J\u000F\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\n2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItems;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "items", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "hasBottomSpace", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeHeaderItems implements HomeItem {
    public static final int $stable = 8;
    private final List items;

    public HomeHeaderItems(List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.items = list0;
    }

    public final List component1() {
        return this.items;
    }

    public final HomeHeaderItems copy(List list0) {
        A.checkNotNullParameter(list0, "items");
        return new HomeHeaderItems(list0);
    }

    public static HomeHeaderItems copy$default(HomeHeaderItems homeHeaderItems0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeHeaderItems0.items;
        }
        return homeHeaderItems0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeHeaderItems ? A.areEqual(this.items, ((HomeHeaderItems)object0).items) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final List getItems() {
        return this.items;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return false;
    }

    @Override
    public int hashCode() {
        return this.items.hashCode();
    }

    @Override
    public String toString() {
        return "HomeHeaderItems(items=" + this.items + ")";
    }
}

