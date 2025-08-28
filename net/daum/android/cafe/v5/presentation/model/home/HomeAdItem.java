package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001A\u00020\tH\u0016J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\t2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAdItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "id", "", "<init>", "(J)V", "getId", "()J", "hasBottomSpace", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeAdItem implements HomeItem {
    public static final int $stable;
    private final long id;

    public HomeAdItem(long v) {
        super();
        this.id = v;
    }

    public final long component1() {
        return this.id;
    }

    public final HomeAdItem copy(long v) {
        return new HomeAdItem(v);
    }

    public static HomeAdItem copy$default(HomeAdItem homeAdItem0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeAdItem0.id;
        }
        return homeAdItem0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeAdItem ? this.id == ((HomeAdItem)object0).id : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final long getId() {
        return this.id;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return false;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.id);
    }

    @Override
    public String toString() {
        return a.j(this.id, "HomeAdItem(id=", ")");
    }
}

