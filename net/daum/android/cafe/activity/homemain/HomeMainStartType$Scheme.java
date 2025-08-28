package net.daum.android.cafe.activity.homemain;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000B\u0010\t\u001A\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u000B\u001A\u00020\fJ\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\fHÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\fR\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/HomeMainStartType$Scheme;", "Lnet/daum/android/cafe/activity/homemain/HomeMainStartType;", "Landroid/os/Parcelable;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMainStartType.Scheme extends B implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final Uri b;

    static {
        HomeMainStartType.Scheme.CREATOR = new y();
        HomeMainStartType.Scheme.$stable = 8;
    }

    public HomeMainStartType.Scheme(Uri uri0) {
        super(null);
        this.b = uri0;
    }

    public final Uri component1() {
        return this.b;
    }

    public final HomeMainStartType.Scheme copy(Uri uri0) {
        return new HomeMainStartType.Scheme(uri0);
    }

    public static HomeMainStartType.Scheme copy$default(HomeMainStartType.Scheme homeMainStartType$Scheme0, Uri uri0, int v, Object object0) {
        if((v & 1) != 0) {
            uri0 = homeMainStartType$Scheme0.b;
        }
        return homeMainStartType$Scheme0.copy(uri0);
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
        return object0 instanceof HomeMainStartType.Scheme ? A.areEqual(this.b, ((HomeMainStartType.Scheme)object0).b) : false;
    }

    public final Uri getUri() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b == null ? 0 : this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Scheme(uri=" + this.b + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeParcelable(this.b, v);
    }
}

