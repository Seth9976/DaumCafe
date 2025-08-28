package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableEntranceConditionModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001CB\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0007HÆ\u0003J1\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00072\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0010¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition;", "", "tableId", "", "tableJoinConditionOfUser", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "canEnter", "", "isJoinedTable", "<init>", "(JLnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;ZZ)V", "getTableId", "()J", "getTableJoinConditionOfUser", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "getCanEnter", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableEntranceCondition {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableEntranceConditionModel)a0));
        }

        public TableEntranceCondition from(TableEntranceConditionModel tableEntranceConditionModel0) {
            A.checkNotNullParameter(tableEntranceConditionModel0, "model");
            return new TableEntranceCondition(tableEntranceConditionModel0.getTableId(), TableJoinConditionOfUser.Companion.from(tableEntranceConditionModel0.getTableJoinConditionOfUser()), tableEntranceConditionModel0.getCanEnter(), tableEntranceConditionModel0.isJoinedTable());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean canEnter;
    private final boolean isJoinedTable;
    private final long tableId;
    private final TableJoinConditionOfUser tableJoinConditionOfUser;

    static {
        TableEntranceCondition.Companion = new Companion(null);
    }

    public TableEntranceCondition(long v, TableJoinConditionOfUser tableJoinConditionOfUser0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        super();
        this.tableId = v;
        this.tableJoinConditionOfUser = tableJoinConditionOfUser0;
        this.canEnter = z;
        this.isJoinedTable = z1;
    }

    public final long component1() {
        return this.tableId;
    }

    public final TableJoinConditionOfUser component2() {
        return this.tableJoinConditionOfUser;
    }

    public final boolean component3() {
        return this.canEnter;
    }

    public final boolean component4() {
        return this.isJoinedTable;
    }

    public final TableEntranceCondition copy(long v, TableJoinConditionOfUser tableJoinConditionOfUser0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        return new TableEntranceCondition(v, tableJoinConditionOfUser0, z, z1);
    }

    public static TableEntranceCondition copy$default(TableEntranceCondition tableEntranceCondition0, long v, TableJoinConditionOfUser tableJoinConditionOfUser0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableEntranceCondition0.tableId;
        }
        if((v1 & 2) != 0) {
            tableJoinConditionOfUser0 = tableEntranceCondition0.tableJoinConditionOfUser;
        }
        if((v1 & 4) != 0) {
            z = tableEntranceCondition0.canEnter;
        }
        if((v1 & 8) != 0) {
            z1 = tableEntranceCondition0.isJoinedTable;
        }
        return tableEntranceCondition0.copy(v, tableJoinConditionOfUser0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableEntranceCondition)) {
            return false;
        }
        if(this.tableId != ((TableEntranceCondition)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableJoinConditionOfUser, ((TableEntranceCondition)object0).tableJoinConditionOfUser)) {
            return false;
        }
        return this.canEnter == ((TableEntranceCondition)object0).canEnter ? this.isJoinedTable == ((TableEntranceCondition)object0).isJoinedTable : false;
    }

    public final boolean getCanEnter() {
        return this.canEnter;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableJoinConditionOfUser getTableJoinConditionOfUser() {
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
        return "TableEntranceCondition(tableId=" + this.tableId + ", tableJoinConditionOfUser=" + this.tableJoinConditionOfUser + ", canEnter=" + this.canEnter + ", isJoinedTable=" + this.isJoinedTable + ")";
    }
}

