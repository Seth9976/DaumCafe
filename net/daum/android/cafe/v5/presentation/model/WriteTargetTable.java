package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001A\u00020\u0015J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u0015HÖ\u0001J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\u0016\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u0015R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "Landroid/os/Parcelable;", "tableId", "", "tableName", "", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/TableType;)V", "getTableId", "()J", "getTableName", "()Ljava/lang/String;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteTargetTable implements Parcelable {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final WriteTargetTable createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new WriteTargetTable(parcel0.readLong(), parcel0.readString(), TableType.valueOf(parcel0.readString()));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final WriteTargetTable[] newArray(int v) {
            return new WriteTargetTable[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final long tableId;
    private final String tableName;
    private final TableType tableType;

    static {
        WriteTargetTable.CREATOR = new Creator();
        WriteTargetTable.$stable = 8;
    }

    public WriteTargetTable(long v, String s, TableType tableType0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        super();
        this.tableId = v;
        this.tableName = s;
        this.tableType = tableType0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.tableName;
    }

    public final TableType component3() {
        return this.tableType;
    }

    public final WriteTargetTable copy(long v, String s, TableType tableType0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        return new WriteTargetTable(v, s, tableType0);
    }

    public static WriteTargetTable copy$default(WriteTargetTable writeTargetTable0, long v, String s, TableType tableType0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = writeTargetTable0.tableId;
        }
        if((v1 & 2) != 0) {
            s = writeTargetTable0.tableName;
        }
        if((v1 & 4) != 0) {
            tableType0 = writeTargetTable0.tableType;
        }
        return writeTargetTable0.copy(v, s, tableType0);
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
        if(!(object0 instanceof WriteTargetTable)) {
            return false;
        }
        if(this.tableId != ((WriteTargetTable)object0).tableId) {
            return false;
        }
        return A.areEqual(this.tableName, ((WriteTargetTable)object0).tableName) ? this.tableType == ((WriteTargetTable)object0).tableType : false;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.tableType.hashCode() + j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.tableName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("WriteTargetTable(tableId=", this.tableId, ", tableName=", this.tableName);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.tableId);
        parcel0.writeString(this.tableName);
        parcel0.writeString(this.tableType.name());
    }
}

