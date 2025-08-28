package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0007HÆ\u0003J3\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ShotsResponseModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "shots", "", "", "userShots", "shotMaxCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getShots", "()Ljava/util/List;", "getUserShots", "getShotMaxCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShotsResponseModel implements a {
    public static final int $stable = 8;
    private final int shotMaxCount;
    private final List shots;
    private final List userShots;

    public ShotsResponseModel(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        super();
        this.shots = list0;
        this.userShots = list1;
        this.shotMaxCount = v;
    }

    public final List component1() {
        return this.shots;
    }

    public final List component2() {
        return this.userShots;
    }

    public final int component3() {
        return this.shotMaxCount;
    }

    public final ShotsResponseModel copy(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        return new ShotsResponseModel(list0, list1, v);
    }

    public static ShotsResponseModel copy$default(ShotsResponseModel shotsResponseModel0, List list0, List list1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = shotsResponseModel0.shots;
        }
        if((v1 & 2) != 0) {
            list1 = shotsResponseModel0.userShots;
        }
        if((v1 & 4) != 0) {
            v = shotsResponseModel0.shotMaxCount;
        }
        return shotsResponseModel0.copy(list0, list1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ShotsResponseModel)) {
            return false;
        }
        if(!A.areEqual(this.shots, ((ShotsResponseModel)object0).shots)) {
            return false;
        }
        return A.areEqual(this.userShots, ((ShotsResponseModel)object0).userShots) ? this.shotMaxCount == ((ShotsResponseModel)object0).shotMaxCount : false;
    }

    public final int getShotMaxCount() {
        return this.shotMaxCount;
    }

    public final List getShots() {
        return this.shots;
    }

    public final List getUserShots() {
        return this.userShots;
    }

    @Override
    public int hashCode() {
        return this.shotMaxCount + j0.i(this.userShots, this.shots.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShotsResponseModel(shots=");
        stringBuilder0.append(this.shots);
        stringBuilder0.append(", userShots=");
        stringBuilder0.append(this.userShots);
        stringBuilder0.append(", shotMaxCount=");
        return e.l(this.shotMaxCount, ")", stringBuilder0);
    }
}

