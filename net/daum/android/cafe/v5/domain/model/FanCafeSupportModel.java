package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\t\u0010\t\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\n\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\u00032\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/FanCafeSupportModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "isStarjoin", "", "isManage", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FanCafeSupportModel implements a {
    public static final int $stable;
    private final boolean isManage;
    private final boolean isStarjoin;

    public FanCafeSupportModel(boolean z, boolean z1) {
        super();
        this.isStarjoin = z;
        this.isManage = z1;
    }

    public final boolean component1() {
        return this.isStarjoin;
    }

    public final boolean component2() {
        return this.isManage;
    }

    public final FanCafeSupportModel copy(boolean z, boolean z1) {
        return new FanCafeSupportModel(z, z1);
    }

    public static FanCafeSupportModel copy$default(FanCafeSupportModel fanCafeSupportModel0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = fanCafeSupportModel0.isStarjoin;
        }
        if((v & 2) != 0) {
            z1 = fanCafeSupportModel0.isManage;
        }
        return fanCafeSupportModel0.copy(z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FanCafeSupportModel)) {
            return false;
        }
        return this.isStarjoin == ((FanCafeSupportModel)object0).isStarjoin ? this.isManage == ((FanCafeSupportModel)object0).isManage : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isManage) + Boolean.hashCode(this.isStarjoin) * 0x1F;
    }

    public final boolean isManage() {
        return this.isManage;
    }

    public final boolean isStarjoin() {
        return this.isStarjoin;
    }

    @Override
    public String toString() {
        return "FanCafeSupportModel(isStarjoin=" + this.isStarjoin + ", isManage=" + this.isManage + ")";
    }
}

