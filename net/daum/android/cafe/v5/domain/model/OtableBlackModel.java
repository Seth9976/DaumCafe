package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableBlackModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "type", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "<init>", "(JLnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;)V", "getTableId", "()J", "getType", "()Lnet/daum/android/cafe/v5/domain/model/OtableBlackTypeModel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableBlackModel implements a {
    public static final int $stable;
    private final long tableId;
    private final OtableBlackTypeModel type;

    public OtableBlackModel(long v, OtableBlackTypeModel otableBlackTypeModel0) {
        A.checkNotNullParameter(otableBlackTypeModel0, "type");
        super();
        this.tableId = v;
        this.type = otableBlackTypeModel0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final OtableBlackTypeModel component2() {
        return this.type;
    }

    public final OtableBlackModel copy(long v, OtableBlackTypeModel otableBlackTypeModel0) {
        A.checkNotNullParameter(otableBlackTypeModel0, "type");
        return new OtableBlackModel(v, otableBlackTypeModel0);
    }

    public static OtableBlackModel copy$default(OtableBlackModel otableBlackModel0, long v, OtableBlackTypeModel otableBlackTypeModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableBlackModel0.tableId;
        }
        if((v1 & 2) != 0) {
            otableBlackTypeModel0 = otableBlackModel0.type;
        }
        return otableBlackModel0.copy(v, otableBlackTypeModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableBlackModel)) {
            return false;
        }
        return this.tableId == ((OtableBlackModel)object0).tableId ? this.type == ((OtableBlackModel)object0).type : false;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final OtableBlackTypeModel getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() + Long.hashCode(this.tableId) * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableBlackModel(tableId=" + this.tableId + ", type=" + this.type + ")";
    }
}

