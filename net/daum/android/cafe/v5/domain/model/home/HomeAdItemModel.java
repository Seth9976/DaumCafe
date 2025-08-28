package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeAdItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "id", "", "<init>", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeAdItemModel implements HomeItemModel {
    public static final int $stable;
    private final long id;

    public HomeAdItemModel() {
        this(0L, 1, null);
    }

    public HomeAdItemModel(long v) {
        super();
        this.id = v;
    }

    public HomeAdItemModel(long v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = System.nanoTime();
        }
        this(v);
    }

    public final long component1() {
        return this.id;
    }

    public final HomeAdItemModel copy(long v) {
        return new HomeAdItemModel(v);
    }

    public static HomeAdItemModel copy$default(HomeAdItemModel homeAdItemModel0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeAdItemModel0.id;
        }
        return homeAdItemModel0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeAdItemModel ? this.id == ((HomeAdItemModel)object0).id : false;
    }

    public final long getId() {
        return this.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.id);
    }

    @Override
    public String toString() {
        return a.j(this.id, "HomeAdItemModel(id=", ")");
    }
}

