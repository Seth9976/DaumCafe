package net.daum.android.cafe.v5.domain.model.home;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0005HÆ\u0003J\u001F\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u00052\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeUnknownItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "message", "", "isAppUpdatable", "", "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeUnknownItemModel implements HomeItemModel {
    public static final int $stable;
    private final boolean isAppUpdatable;
    private final String message;

    public HomeUnknownItemModel() {
        this(null, false, 3, null);
    }

    public HomeUnknownItemModel(String s, boolean z) {
        super();
        this.message = s;
        this.isAppUpdatable = z;
    }

    public HomeUnknownItemModel(String s, boolean z, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        this(s, z);
    }

    public final String component1() {
        return this.message;
    }

    public final boolean component2() {
        return this.isAppUpdatable;
    }

    public final HomeUnknownItemModel copy(String s, boolean z) {
        return new HomeUnknownItemModel(s, z);
    }

    public static HomeUnknownItemModel copy$default(HomeUnknownItemModel homeUnknownItemModel0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeUnknownItemModel0.message;
        }
        if((v & 2) != 0) {
            z = homeUnknownItemModel0.isAppUpdatable;
        }
        return homeUnknownItemModel0.copy(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeUnknownItemModel)) {
            return false;
        }
        return A.areEqual(this.message, ((HomeUnknownItemModel)object0).message) ? this.isAppUpdatable == ((HomeUnknownItemModel)object0).isAppUpdatable : false;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override
    public int hashCode() {
        return this.message == null ? Boolean.hashCode(this.isAppUpdatable) : Boolean.hashCode(this.isAppUpdatable) + this.message.hashCode() * 0x1F;
    }

    public final boolean isAppUpdatable() {
        return this.isAppUpdatable;
    }

    @Override
    public String toString() {
        return "HomeUnknownItemModel(message=" + this.message + ", isAppUpdatable=" + this.isAppUpdatable + ")";
    }
}

