package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001A\u00020\u000EJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u000E2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableListResult;", "", "favoriteTables", "", "Lnet/daum/android/cafe/v5/presentation/model/SideMenuTableInfo;", "latestVisitedTables", "createdTables", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFavoriteTables", "()Ljava/util/List;", "getLatestVisitedTables", "getCreatedTables", "isEmpty", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableListResult {
    public static final int $stable = 8;
    private final List createdTables;
    private final List favoriteTables;
    private final List latestVisitedTables;

    public TableListResult(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "favoriteTables");
        A.checkNotNullParameter(list1, "latestVisitedTables");
        A.checkNotNullParameter(list2, "createdTables");
        super();
        this.favoriteTables = list0;
        this.latestVisitedTables = list1;
        this.createdTables = list2;
    }

    public final List component1() {
        return this.favoriteTables;
    }

    public final List component2() {
        return this.latestVisitedTables;
    }

    public final List component3() {
        return this.createdTables;
    }

    public final TableListResult copy(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "favoriteTables");
        A.checkNotNullParameter(list1, "latestVisitedTables");
        A.checkNotNullParameter(list2, "createdTables");
        return new TableListResult(list0, list1, list2);
    }

    public static TableListResult copy$default(TableListResult tableListResult0, List list0, List list1, List list2, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = tableListResult0.favoriteTables;
        }
        if((v & 2) != 0) {
            list1 = tableListResult0.latestVisitedTables;
        }
        if((v & 4) != 0) {
            list2 = tableListResult0.createdTables;
        }
        return tableListResult0.copy(list0, list1, list2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableListResult)) {
            return false;
        }
        if(!A.areEqual(this.favoriteTables, ((TableListResult)object0).favoriteTables)) {
            return false;
        }
        return A.areEqual(this.latestVisitedTables, ((TableListResult)object0).latestVisitedTables) ? A.areEqual(this.createdTables, ((TableListResult)object0).createdTables) : false;
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    public final List getFavoriteTables() {
        return this.favoriteTables;
    }

    public final List getLatestVisitedTables() {
        return this.latestVisitedTables;
    }

    @Override
    public int hashCode() {
        return this.createdTables.hashCode() + j0.i(this.latestVisitedTables, this.favoriteTables.hashCode() * 0x1F, 0x1F);
    }

    // 去混淆评级： 低(30)
    public final boolean isEmpty() {
        return this.favoriteTables.isEmpty() && this.latestVisitedTables.isEmpty() && this.createdTables.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TableListResult(favoriteTables=");
        stringBuilder0.append(this.favoriteTables);
        stringBuilder0.append(", latestVisitedTables=");
        stringBuilder0.append(this.latestVisitedTables);
        stringBuilder0.append(", createdTables=");
        return d.d(stringBuilder0, this.createdTables, ")");
    }
}

