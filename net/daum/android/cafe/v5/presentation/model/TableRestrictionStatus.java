package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001E2\u00020\u0001:\u0001\u001EB\u001B\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001A\u00020\u000BJ\u0006\u0010\f\u001A\u00020\u000BJ\u0006\u0010\r\u001A\u00020\u000BJ\u000B\u0010\u000E\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0010\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0011\u001A\u00020\u0012J\u0013\u0010\u0013\u001A\u00020\u000B2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u0012R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "Landroid/os/Parcelable;", "table", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "tableInfo", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;)V", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "getTableInfo", "isRestricted", "", "isTableRestricted", "isTableInfoRestricted", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableRestrictionStatus implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableRestrictionStatusModel)a0));
        }

        public TableRestrictionStatus from(TableRestrictionStatusModel tableRestrictionStatusModel0) {
            A.checkNotNullParameter(tableRestrictionStatusModel0, "model");
            return new TableRestrictionStatus(TableRestrictedType.Companion.from(tableRestrictionStatusModel0.getTable()), TableRestrictedType.Companion.from(tableRestrictionStatusModel0.getTableItems()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final TableRestrictionStatus createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Object object0 = null;
            Object object1 = parcel0.readInt() == 0 ? null : TableRestrictedType.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() != 0) {
                object0 = TableRestrictedType.CREATOR.createFromParcel(parcel0);
            }
            return new TableRestrictionStatus(((TableRestrictedType)object1), ((TableRestrictedType)object0));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableRestrictionStatus[] newArray(int v) {
            return new TableRestrictionStatus[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final TableRestrictedType table;
    private final TableRestrictedType tableInfo;

    static {
        TableRestrictionStatus.Companion = new Companion(null);
        TableRestrictionStatus.CREATOR = new Creator();
        TableRestrictionStatus.$stable = 8;
    }

    public TableRestrictionStatus(TableRestrictedType tableRestrictedType0, TableRestrictedType tableRestrictedType1) {
        super();
        this.table = tableRestrictedType0;
        this.tableInfo = tableRestrictedType1;
    }

    public final TableRestrictedType component1() {
        return this.table;
    }

    public final TableRestrictedType component2() {
        return this.tableInfo;
    }

    public final TableRestrictionStatus copy(TableRestrictedType tableRestrictedType0, TableRestrictedType tableRestrictedType1) {
        return new TableRestrictionStatus(tableRestrictedType0, tableRestrictedType1);
    }

    public static TableRestrictionStatus copy$default(TableRestrictionStatus tableRestrictionStatus0, TableRestrictedType tableRestrictedType0, TableRestrictedType tableRestrictedType1, int v, Object object0) {
        if((v & 1) != 0) {
            tableRestrictedType0 = tableRestrictionStatus0.table;
        }
        if((v & 2) != 0) {
            tableRestrictedType1 = tableRestrictionStatus0.tableInfo;
        }
        return tableRestrictionStatus0.copy(tableRestrictedType0, tableRestrictedType1);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableRestrictionStatus)) {
            return false;
        }
        return this.table == ((TableRestrictionStatus)object0).table ? this.tableInfo == ((TableRestrictionStatus)object0).tableInfo : false;
    }

    public final TableRestrictedType getTable() {
        return this.table;
    }

    public final TableRestrictedType getTableInfo() {
        return this.tableInfo;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.table == null ? 0 : this.table.hashCode();
        TableRestrictedType tableRestrictedType0 = this.tableInfo;
        if(tableRestrictedType0 != null) {
            v = tableRestrictedType0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    // 去混淆评级： 低(20)
    public final boolean isRestricted() {
        return this.isTableRestricted() || this.isTableInfoRestricted();
    }

    public final boolean isTableInfoRestricted() {
        return this.tableInfo != null;
    }

    public final boolean isTableRestricted() {
        return this.table != null;
    }

    @Override
    public String toString() {
        return "TableRestrictionStatus(table=" + this.table + ", tableInfo=" + this.tableInfo + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        TableRestrictedType tableRestrictedType0 = this.table;
        if(tableRestrictedType0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            tableRestrictedType0.writeToParcel(parcel0, v);
        }
        TableRestrictedType tableRestrictedType1 = this.tableInfo;
        if(tableRestrictedType1 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        tableRestrictedType1.writeToParcel(parcel0, v);
    }
}

