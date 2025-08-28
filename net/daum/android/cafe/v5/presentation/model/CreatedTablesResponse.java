package net.daum.android.cafe.v5.presentation.model;

import Tc.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CreatedTablesResponseModel;
import net.daum.android.cafe.v5.domain.model.UserCreatedTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001D\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J#\u0010\u0011\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u001A\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\n¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CreatedTablesResponse;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafeItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/UserCreatedTable;", "createdTables", "", "tableCreateMaxCount", "", "<init>", "(Ljava/util/List;I)V", "getCreatedTables", "()Ljava/util/List;", "getTableCreateMaxCount", "()I", "items", "getItems", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreatedTablesResponse implements c {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u0006\u0010\b\u001A\u00020\u0003¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CreatedTablesResponse$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/CreatedTablesResponseModel;", "Lnet/daum/android/cafe/v5/presentation/model/CreatedTablesResponse;", "<init>", "()V", "from", "model", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final CreatedTablesResponse empty() {
            return new CreatedTablesResponse(h0.emptyList(), 0);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((CreatedTablesResponseModel)a0));
        }

        public CreatedTablesResponse from(CreatedTablesResponseModel createdTablesResponseModel0) {
            A.checkNotNullParameter(createdTablesResponseModel0, "model");
            Iterable iterable0 = createdTablesResponseModel0.getCreatedTables();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(UserCreatedTable.Companion.from(((UserCreatedTableModel)object0)));
            }
            return new CreatedTablesResponse(arrayList0, createdTablesResponseModel0.getTableCreateMaxCount());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List createdTables;
    private final int tableCreateMaxCount;

    static {
        CreatedTablesResponse.Companion = new Companion(null);
        CreatedTablesResponse.$stable = 8;
    }

    public CreatedTablesResponse(List list0, int v) {
        A.checkNotNullParameter(list0, "createdTables");
        super();
        this.createdTables = list0;
        this.tableCreateMaxCount = v;
    }

    public final List component1() {
        return this.createdTables;
    }

    public final int component2() {
        return this.tableCreateMaxCount;
    }

    public final CreatedTablesResponse copy(List list0, int v) {
        A.checkNotNullParameter(list0, "createdTables");
        return new CreatedTablesResponse(list0, v);
    }

    public static CreatedTablesResponse copy$default(CreatedTablesResponse createdTablesResponse0, List list0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = createdTablesResponse0.createdTables;
        }
        if((v1 & 2) != 0) {
            v = createdTablesResponse0.tableCreateMaxCount;
        }
        return createdTablesResponse0.copy(list0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CreatedTablesResponse)) {
            return false;
        }
        return A.areEqual(this.createdTables, ((CreatedTablesResponse)object0).createdTables) ? this.tableCreateMaxCount == ((CreatedTablesResponse)object0).tableCreateMaxCount : false;
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    @Override  // Tc.c
    public List getItems() {
        return this.createdTables;
    }

    public final int getTableCreateMaxCount() {
        return this.tableCreateMaxCount;
    }

    @Override
    public int hashCode() {
        return this.tableCreateMaxCount + this.createdTables.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CreatedTablesResponse(createdTables=" + this.createdTables + ", tableCreateMaxCount=" + this.tableCreateMaxCount + ")";
    }
}

