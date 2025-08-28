package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ShotIdModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "shotId", "", "<init>", "(J)V", "getShotId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShotIdModel implements a {
    public static final int $stable;
    private final long shotId;

    public ShotIdModel(long v) {
        super();
        this.shotId = v;
    }

    public final long component1() {
        return this.shotId;
    }

    public final ShotIdModel copy(long v) {
        return new ShotIdModel(v);
    }

    public static ShotIdModel copy$default(ShotIdModel shotIdModel0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = shotIdModel0.shotId;
        }
        return shotIdModel0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof ShotIdModel ? this.shotId == ((ShotIdModel)object0).shotId : false;
    }

    public final long getShotId() {
        return this.shotId;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.shotId);
    }

    @Override
    public String toString() {
        return androidx.compose.ui.contentcapture.a.j(this.shotId, "ShotIdModel(shotId=", ")");
    }
}

