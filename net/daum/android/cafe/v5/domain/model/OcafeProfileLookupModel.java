package net.daum.android.cafe.v5.domain.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000BJ$\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001A\u00020\u0012J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u0012R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000B¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "Landroid/os/Parcelable;", "profileId", "", "tableId", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getProfileId", "()Ljava/lang/String;", "getTableId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileLookupModel implements Parcelable {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OcafeProfileLookupModel createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            return parcel0.readInt() == 0 ? new OcafeProfileLookupModel(s, null) : new OcafeProfileLookupModel(s, parcel0.readLong());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OcafeProfileLookupModel[] newArray(int v) {
            return new OcafeProfileLookupModel[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String profileId;
    private final Long tableId;

    static {
        OcafeProfileLookupModel.CREATOR = new Creator();
        OcafeProfileLookupModel.$stable = 8;
    }

    public OcafeProfileLookupModel(String s, Long long0) {
        A.checkNotNullParameter(s, "profileId");
        super();
        this.profileId = s;
        this.tableId = long0;
    }

    public OcafeProfileLookupModel(String s, Long long0, int v, s s1) {
        if((v & 2) != 0) {
            long0 = null;
        }
        this(s, long0);
    }

    public final String component1() {
        return this.profileId;
    }

    public final Long component2() {
        return this.tableId;
    }

    public final OcafeProfileLookupModel copy(String s, Long long0) {
        A.checkNotNullParameter(s, "profileId");
        return new OcafeProfileLookupModel(s, long0);
    }

    public static OcafeProfileLookupModel copy$default(OcafeProfileLookupModel ocafeProfileLookupModel0, String s, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeProfileLookupModel0.profileId;
        }
        if((v & 2) != 0) {
            long0 = ocafeProfileLookupModel0.tableId;
        }
        return ocafeProfileLookupModel0.copy(s, long0);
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
        if(!(object0 instanceof OcafeProfileLookupModel)) {
            return false;
        }
        return A.areEqual(this.profileId, ((OcafeProfileLookupModel)object0).profileId) ? A.areEqual(this.tableId, ((OcafeProfileLookupModel)object0).tableId) : false;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final Long getTableId() {
        return this.tableId;
    }

    @Override
    public int hashCode() {
        int v = this.profileId.hashCode();
        return this.tableId == null ? v * 0x1F : v * 0x1F + this.tableId.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeProfileLookupModel(profileId=" + this.profileId + ", tableId=" + this.tableId + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.profileId);
        Long long0 = this.tableId;
        if(long0 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeLong(((long)long0));
    }
}

