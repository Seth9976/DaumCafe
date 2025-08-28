package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000BJ\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000BJ\t\u0010\u0011\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J:\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0015\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000BR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\r\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u000E¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "from", "", "to", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "getFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTo", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinBirthConditionOfUserModel implements a {
    public static final int $stable;
    private final Integer from;
    private final boolean isCertified;
    private final boolean isMatched;
    private final Integer to;

    public TableJoinBirthConditionOfUserModel(Integer integer0, Integer integer1, boolean z, boolean z1) {
        super();
        this.from = integer0;
        this.to = integer1;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final Integer component1() {
        return this.from;
    }

    public final Integer component2() {
        return this.to;
    }

    public final boolean component3() {
        return this.isMatched;
    }

    public final boolean component4() {
        return this.isCertified;
    }

    public final TableJoinBirthConditionOfUserModel copy(Integer integer0, Integer integer1, boolean z, boolean z1) {
        return new TableJoinBirthConditionOfUserModel(integer0, integer1, z, z1);
    }

    public static TableJoinBirthConditionOfUserModel copy$default(TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0, Integer integer0, Integer integer1, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = tableJoinBirthConditionOfUserModel0.from;
        }
        if((v & 2) != 0) {
            integer1 = tableJoinBirthConditionOfUserModel0.to;
        }
        if((v & 4) != 0) {
            z = tableJoinBirthConditionOfUserModel0.isMatched;
        }
        if((v & 8) != 0) {
            z1 = tableJoinBirthConditionOfUserModel0.isCertified;
        }
        return tableJoinBirthConditionOfUserModel0.copy(integer0, integer1, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinBirthConditionOfUserModel)) {
            return false;
        }
        if(!A.areEqual(this.from, ((TableJoinBirthConditionOfUserModel)object0).from)) {
            return false;
        }
        if(!A.areEqual(this.to, ((TableJoinBirthConditionOfUserModel)object0).to)) {
            return false;
        }
        return this.isMatched == ((TableJoinBirthConditionOfUserModel)object0).isMatched ? this.isCertified == ((TableJoinBirthConditionOfUserModel)object0).isCertified : false;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getTo() {
        return this.to;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.from == null ? 0 : this.from.hashCode();
        Integer integer0 = this.to;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return Boolean.hashCode(this.isCertified) + j0.f((v1 * 0x1F + v) * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        return "TableJoinBirthConditionOfUserModel(from=" + this.from + ", to=" + this.to + ", isMatched=" + this.isMatched + ", isCertified=" + this.isCertified + ")";
    }
}

