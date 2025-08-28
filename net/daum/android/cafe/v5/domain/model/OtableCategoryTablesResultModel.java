package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000E\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCategoryTablesResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableIdOrders", "", "", "tables", "Lnet/daum/android/cafe/v5/domain/model/ExploreOtableModel;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTableIdOrders", "()Ljava/util/List;", "getTables", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCategoryTablesResultModel implements a {
    public static final int $stable = 8;
    private final List tableIdOrders;
    private final List tables;

    public OtableCategoryTablesResultModel(List list0, List list1) {
        A.checkNotNullParameter(list0, "tableIdOrders");
        A.checkNotNullParameter(list1, "tables");
        super();
        this.tableIdOrders = list0;
        this.tables = list1;
    }

    public final List component1() {
        return this.tableIdOrders;
    }

    public final List component2() {
        return this.tables;
    }

    public final OtableCategoryTablesResultModel copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "tableIdOrders");
        A.checkNotNullParameter(list1, "tables");
        return new OtableCategoryTablesResultModel(list0, list1);
    }

    public static OtableCategoryTablesResultModel copy$default(OtableCategoryTablesResultModel otableCategoryTablesResultModel0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = otableCategoryTablesResultModel0.tableIdOrders;
        }
        if((v & 2) != 0) {
            list1 = otableCategoryTablesResultModel0.tables;
        }
        return otableCategoryTablesResultModel0.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCategoryTablesResultModel)) {
            return false;
        }
        return A.areEqual(this.tableIdOrders, ((OtableCategoryTablesResultModel)object0).tableIdOrders) ? A.areEqual(this.tables, ((OtableCategoryTablesResultModel)object0).tables) : false;
    }

    public final List getTableIdOrders() {
        return this.tableIdOrders;
    }

    public final List getTables() {
        return this.tables;
    }

    @Override
    public int hashCode() {
        return this.tables.hashCode() + this.tableIdOrders.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableCategoryTablesResultModel(tableIdOrders=" + this.tableIdOrders + ", tables=" + this.tables + ")";
    }
}

