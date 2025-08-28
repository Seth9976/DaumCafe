package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000EB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001A\u00020\tJ\u0006\u0010\n\u001A\u00020\tJ\u0006\u0010\u000B\u001A\u00020\tR\u0014\u0010\u0004\u001A\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000F\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "Landroid/os/Parcelable;", "<init>", "()V", "writeTargetTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "getWriteTargetTable", "()Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "isWrite", "", "isWriteWithTable", "isModify", "Write", "WriteWithTable", "Modify", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Modify;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Write;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$WriteWithTable;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OtableWriteMode implements Parcelable {
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u000F\u001A\u00020\u0010J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u0010R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Modify;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "writeTargetTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "postId", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;Ljava/lang/String;)V", "getWriteTargetTable", "()Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "getPostId", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Modify extends OtableWriteMode {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public final WriteTargetTable b;
        public final String c;

        static {
            Modify.CREATOR = new x();
        }

        public Modify(WriteTargetTable writeTargetTable0, String s) {
            A.checkNotNullParameter(writeTargetTable0, "writeTargetTable");
            A.checkNotNullParameter(s, "postId");
            super(null);
            this.b = writeTargetTable0;
            this.c = s;
        }

        public final WriteTargetTable component1() {
            return this.b;
        }

        public final String component2() {
            return this.c;
        }

        public final Modify copy(WriteTargetTable writeTargetTable0, String s) {
            A.checkNotNullParameter(writeTargetTable0, "writeTargetTable");
            A.checkNotNullParameter(s, "postId");
            return new Modify(writeTargetTable0, s);
        }

        public static Modify copy$default(Modify otableWriteMode$Modify0, WriteTargetTable writeTargetTable0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                writeTargetTable0 = otableWriteMode$Modify0.b;
            }
            if((v & 2) != 0) {
                s = otableWriteMode$Modify0.c;
            }
            return otableWriteMode$Modify0.copy(writeTargetTable0, s);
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
            if(!(object0 instanceof Modify)) {
                return false;
            }
            return A.areEqual(this.b, ((Modify)object0).b) ? A.areEqual(this.c, ((Modify)object0).c) : false;
        }

        public final String getPostId() {
            return this.c;
        }

        @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteMode
        public WriteTargetTable getWriteTargetTable() {
            return this.b;
        }

        @Override
        public int hashCode() {
            return this.c.hashCode() + this.b.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Modify(writeTargetTable=" + this.b + ", postId=" + this.c + ")";
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            this.b.writeToParcel(parcel0, v);
            parcel0.writeString(this.c);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000B\u0010\t\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u000B\u001A\u00020\fJ\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\fHÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\fR\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Write;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "writeTargetTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;)V", "getWriteTargetTable", "()Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "setWriteTargetTable", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Write extends OtableWriteMode {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public WriteTargetTable b;

        static {
            Write.CREATOR = new y();
            Write.$stable = 8;
        }

        public Write() {
            this(null, 1, null);
        }

        public Write(WriteTargetTable writeTargetTable0) {
            super(null);
            this.b = writeTargetTable0;
        }

        public Write(WriteTargetTable writeTargetTable0, int v, s s0) {
            if((v & 1) != 0) {
                writeTargetTable0 = null;
            }
            this(writeTargetTable0);
        }

        public final WriteTargetTable component1() {
            return this.b;
        }

        public final Write copy(WriteTargetTable writeTargetTable0) {
            return new Write(writeTargetTable0);
        }

        public static Write copy$default(Write otableWriteMode$Write0, WriteTargetTable writeTargetTable0, int v, Object object0) {
            if((v & 1) != 0) {
                writeTargetTable0 = otableWriteMode$Write0.b;
            }
            return otableWriteMode$Write0.copy(writeTargetTable0);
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
            return object0 instanceof Write ? A.areEqual(this.b, ((Write)object0).b) : false;
        }

        @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteMode
        public WriteTargetTable getWriteTargetTable() {
            return this.b;
        }

        @Override
        public int hashCode() {
            return this.b == null ? 0 : this.b.hashCode();
        }

        public void setWriteTargetTable(WriteTargetTable writeTargetTable0) {
            this.b = writeTargetTable0;
        }

        @Override
        public String toString() {
            return "Write(writeTargetTable=" + this.b + ")";
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            WriteTargetTable writeTargetTable0 = this.b;
            if(writeTargetTable0 == null) {
                parcel0.writeInt(0);
                return;
            }
            parcel0.writeInt(1);
            writeTargetTable0.writeToParcel(parcel0, v);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001A\u00020\u000BJ\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u000BHÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u000BR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$WriteWithTable;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "writeTargetTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;)V", "getWriteTargetTable", "()Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class WriteWithTable extends OtableWriteMode {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public final WriteTargetTable b;

        static {
            WriteWithTable.CREATOR = new z();
        }

        public WriteWithTable(WriteTargetTable writeTargetTable0) {
            A.checkNotNullParameter(writeTargetTable0, "writeTargetTable");
            super(null);
            this.b = writeTargetTable0;
        }

        public final WriteTargetTable component1() {
            return this.b;
        }

        public final WriteWithTable copy(WriteTargetTable writeTargetTable0) {
            A.checkNotNullParameter(writeTargetTable0, "writeTargetTable");
            return new WriteWithTable(writeTargetTable0);
        }

        public static WriteWithTable copy$default(WriteWithTable otableWriteMode$WriteWithTable0, WriteTargetTable writeTargetTable0, int v, Object object0) {
            if((v & 1) != 0) {
                writeTargetTable0 = otableWriteMode$WriteWithTable0.b;
            }
            return otableWriteMode$WriteWithTable0.copy(writeTargetTable0);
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
            return object0 instanceof WriteWithTable ? A.areEqual(this.b, ((WriteWithTable)object0).b) : false;
        }

        @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteMode
        public WriteTargetTable getWriteTargetTable() {
            return this.b;
        }

        @Override
        public int hashCode() {
            return this.b.hashCode();
        }

        @Override
        public String toString() {
            return "WriteWithTable(writeTargetTable=" + this.b + ")";
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            this.b.writeToParcel(parcel0, v);
        }
    }

    public static final int $stable;

    public OtableWriteMode(s s0) {
        super();
    }

    public abstract WriteTargetTable getWriteTargetTable();

    public final boolean isModify() {
        return this instanceof Modify;
    }

    public final boolean isWrite() {
        return this instanceof Write;
    }

    public final boolean isWriteWithTable() {
        return this instanceof WriteWithTable;
    }
}

