package net.daum.android.cafe.v5.presentation.screen.otable;

import B.e;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0006\u0010\u000B\u001A\u00020\fJ\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\fHÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\fR\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType$Home;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType;", "Landroid/os/Parcelable;", "tableId", "", "<init>", "(J)V", "getTableId", "()J", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableFragmentType.Home extends F implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final long b;

    static {
        OtableFragmentType.Home.CREATOR = new D();
        OtableFragmentType.Home.$stable = 8;
    }

    public OtableFragmentType.Home(long v) {
        super(null);
        this.b = v;
    }

    public final long component1() {
        return this.b;
    }

    public final OtableFragmentType.Home copy(long v) {
        return new OtableFragmentType.Home(v);
    }

    public static OtableFragmentType.Home copy$default(OtableFragmentType.Home otableFragmentType$Home0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableFragmentType$Home0.b;
        }
        return otableFragmentType$Home0.copy(v);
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
        return object0 instanceof OtableFragmentType.Home ? this.b == ((OtableFragmentType.Home)object0).b : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.F
    public long getTableId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Home(tableId=");
        return e.n(this.b, ")", stringBuilder0);
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.b);
    }
}

