package net.daum.android.cafe.v5.presentation.model.request;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u001F\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001A\u00020\u000EJ\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u000EHÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u000ER\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "Landroid/os/Parcelable;", "id", "", "rootCommentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRootCommentId", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRequestCommentId implements Parcelable {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OtableRequestCommentId createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new OtableRequestCommentId(parcel0.readString(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OtableRequestCommentId[] newArray(int v) {
            return new OtableRequestCommentId[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String id;
    private final String rootCommentId;

    static {
        OtableRequestCommentId.CREATOR = new Creator();
        OtableRequestCommentId.$stable = 8;
    }

    public OtableRequestCommentId(String s, String s1) {
        A.checkNotNullParameter(s, "id");
        super();
        this.id = s;
        this.rootCommentId = s1;
    }

    public OtableRequestCommentId(String s, String s1, int v, s s2) {
        if((v & 2) != 0) {
            s1 = null;
        }
        this(s, s1);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.rootCommentId;
    }

    public final OtableRequestCommentId copy(String s, String s1) {
        A.checkNotNullParameter(s, "id");
        return new OtableRequestCommentId(s, s1);
    }

    public static OtableRequestCommentId copy$default(OtableRequestCommentId otableRequestCommentId0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableRequestCommentId0.id;
        }
        if((v & 2) != 0) {
            s1 = otableRequestCommentId0.rootCommentId;
        }
        return otableRequestCommentId0.copy(s, s1);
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
        if(!(object0 instanceof OtableRequestCommentId)) {
            return false;
        }
        return A.areEqual(this.id, ((OtableRequestCommentId)object0).id) ? A.areEqual(this.rootCommentId, ((OtableRequestCommentId)object0).rootCommentId) : false;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    @Override
    public int hashCode() {
        int v = this.id.hashCode();
        return this.rootCommentId == null ? v * 0x1F : v * 0x1F + this.rootCommentId.hashCode();
    }

    @Override
    public String toString() {
        return "OtableRequestCommentId(id=" + this.id + ", rootCommentId=" + this.rootCommentId + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.id);
        parcel0.writeString(this.rootCommentId);
    }
}

