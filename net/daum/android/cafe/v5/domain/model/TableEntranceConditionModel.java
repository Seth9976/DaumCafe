package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0007HÆ\u0003J1\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00072\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0010¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "tableJoinConditionOfUser", "Lnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;", "canEnter", "", "isJoinedTable", "<init>", "(JLnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;ZZ)V", "getTableId", "()J", "getTableJoinConditionOfUser", "()Lnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;", "getCanEnter", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableEntranceConditionModel implements a {
    public static final int $stable;
    private final boolean canEnter;
    private final boolean isJoinedTable;
    private final long tableId;
    private final TableJoinConditionOfUserModel tableJoinConditionOfUser;

    public TableEntranceConditionModel(long v, TableJoinConditionOfUserModel tableJoinConditionOfUserModel0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUserModel0, "tableJoinConditionOfUser");
        super();
        this.tableId = v;
        this.tableJoinConditionOfUser = tableJoinConditionOfUserModel0;
        this.canEnter = z;
        this.isJoinedTable = z1;
    }

    public final long component1() {
        return this.tableId;
    }

    public final TableJoinConditionOfUserModel component2() {
        return this.tableJoinConditionOfUser;
    }

    public final boolean component3() {
        return this.canEnter;
    }

    public final boolean component4() {
        return this.isJoinedTable;
    }

    public final TableEntranceConditionModel copy(long v, TableJoinConditionOfUserModel tableJoinConditionOfUserModel0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUserModel0, "tableJoinConditionOfUser");
        return new TableEntranceConditionModel(v, tableJoinConditionOfUserModel0, z, z1);
    }

    public static TableEntranceConditionModel copy$default(TableEntranceConditionModel tableEntranceConditionModel0, long v, TableJoinConditionOfUserModel tableJoinConditionOfUserModel0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableEntranceConditionModel0.tableId;
        }
        if((v1 & 2) != 0) {
            tableJoinConditionOfUserModel0 = tableEntranceConditionModel0.tableJoinConditionOfUser;
        }
        if((v1 & 4) != 0) {
            z = tableEntranceConditionModel0.canEnter;
        }
        if((v1 & 8) != 0) {
            z1 = tableEntranceConditionModel0.isJoinedTable;
        }
        return tableEntranceConditionModel0.copy(v, tableJoinConditionOfUserModel0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableEntranceConditionModel)) {
            return false;
        }
        if(this.tableId != ((TableEntranceConditionModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableJoinConditionOfUser, ((TableEntranceConditionModel)object0).tableJoinConditionOfUser)) {
            return false;
        }
        return this.canEnter == ((TableEntranceConditionModel)object0).canEnter ? this.isJoinedTable == ((TableEntranceConditionModel)object0).isJoinedTable : false;
    }

    public final boolean getCanEnter() {
        return this.canEnter;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableJoinConditionOfUserModel getTableJoinConditionOfUser() {
        return this.tableJoinConditionOfUser;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isJoinedTable) + j0.f((this.tableJoinConditionOfUser.hashCode() + Long.hashCode(this.tableId) * 0x1F) * 0x1F, 0x1F, this.canEnter);
    }

    public final boolean isJoinedTable() {
        return this.isJoinedTable;
    }

    @Override
    public String toString() {
        return "TableEntranceConditionModel(tableId=" + this.tableId + ", tableJoinConditionOfUser=" + this.tableJoinConditionOfUser + ", canEnter=" + this.canEnter + ", isJoinedTable=" + this.isJoinedTable + ")";
    }
}

