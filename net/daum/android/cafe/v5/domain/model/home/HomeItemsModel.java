package net.daum.android.cafe.v5.domain.model.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00032\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeItemsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "canPaginate", "", "items", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "<init>", "(ZLjava/util/List;)V", "getCanPaginate", "()Z", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeItemsModel implements a {
    public static final int $stable = 8;
    private final boolean canPaginate;
    private final List items;

    public HomeItemsModel(boolean z, List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.canPaginate = z;
        this.items = list0;
    }

    public final boolean component1() {
        return this.canPaginate;
    }

    public final List component2() {
        return this.items;
    }

    public final HomeItemsModel copy(boolean z, List list0) {
        A.checkNotNullParameter(list0, "items");
        return new HomeItemsModel(z, list0);
    }

    public static HomeItemsModel copy$default(HomeItemsModel homeItemsModel0, boolean z, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            z = homeItemsModel0.canPaginate;
        }
        if((v & 2) != 0) {
            list0 = homeItemsModel0.items;
        }
        return homeItemsModel0.copy(z, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeItemsModel)) {
            return false;
        }
        return this.canPaginate == ((HomeItemsModel)object0).canPaginate ? A.areEqual(this.items, ((HomeItemsModel)object0).items) : false;
    }

    public final boolean getCanPaginate() {
        return this.canPaginate;
    }

    public final List getItems() {
        return this.items;
    }

    @Override
    public int hashCode() {
        return this.items.hashCode() + Boolean.hashCode(this.canPaginate) * 0x1F;
    }

    @Override
    public String toString() {
        return "HomeItemsModel(canPaginate=" + this.canPaginate + ", items=" + this.items + ")";
    }
}

