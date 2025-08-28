package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "tableItems", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;)V", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "getTableItems", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableRestrictionStatusModel implements a {
    public static final int $stable;
    private final TableRestrictedTypeModel table;
    private final TableRestrictedTypeModel tableItems;

    public TableRestrictionStatusModel(TableRestrictedTypeModel tableRestrictedTypeModel0, TableRestrictedTypeModel tableRestrictedTypeModel1) {
        A.checkNotNullParameter(tableRestrictedTypeModel0, "table");
        A.checkNotNullParameter(tableRestrictedTypeModel1, "tableItems");
        super();
        this.table = tableRestrictedTypeModel0;
        this.tableItems = tableRestrictedTypeModel1;
    }

    public final TableRestrictedTypeModel component1() {
        return this.table;
    }

    public final TableRestrictedTypeModel component2() {
        return this.tableItems;
    }

    public final TableRestrictionStatusModel copy(TableRestrictedTypeModel tableRestrictedTypeModel0, TableRestrictedTypeModel tableRestrictedTypeModel1) {
        A.checkNotNullParameter(tableRestrictedTypeModel0, "table");
        A.checkNotNullParameter(tableRestrictedTypeModel1, "tableItems");
        return new TableRestrictionStatusModel(tableRestrictedTypeModel0, tableRestrictedTypeModel1);
    }

    public static TableRestrictionStatusModel copy$default(TableRestrictionStatusModel tableRestrictionStatusModel0, TableRestrictedTypeModel tableRestrictedTypeModel0, TableRestrictedTypeModel tableRestrictedTypeModel1, int v, Object object0) {
        if((v & 1) != 0) {
            tableRestrictedTypeModel0 = tableRestrictionStatusModel0.table;
        }
        if((v & 2) != 0) {
            tableRestrictedTypeModel1 = tableRestrictionStatusModel0.tableItems;
        }
        return tableRestrictionStatusModel0.copy(tableRestrictedTypeModel0, tableRestrictedTypeModel1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableRestrictionStatusModel)) {
            return false;
        }
        return this.table == ((TableRestrictionStatusModel)object0).table ? this.tableItems == ((TableRestrictionStatusModel)object0).tableItems : false;
    }

    public final TableRestrictedTypeModel getTable() {
        return this.table;
    }

    public final TableRestrictedTypeModel getTableItems() {
        return this.tableItems;
    }

    @Override
    public int hashCode() {
        return this.tableItems.hashCode() + this.table.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "TableRestrictionStatusModel(table=" + this.table + ", tableItems=" + this.tableItems + ")";
    }
}

