package net.daum.android.cafe.activity.homemain;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0006\u0010\u000B\u001A\u00020\fJ\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\fHÖ\u0001J\t\u0010\u0012\u001A\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\fR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/HomeMainStartType$Shortcut;", "Lnet/daum/android/cafe/activity/homemain/HomeMainStartType;", "Landroid/os/Parcelable;", "grpCode", "", "<init>", "(Ljava/lang/String;)V", "getGrpCode", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMainStartType.Shortcut extends B implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final String b;

    static {
        HomeMainStartType.Shortcut.CREATOR = new z();
        HomeMainStartType.Shortcut.$stable = 8;
    }

    public HomeMainStartType.Shortcut(String s) {
        A.checkNotNullParameter(s, "grpCode");
        super(null);
        this.b = s;
    }

    public final String component1() {
        return this.b;
    }

    public final HomeMainStartType.Shortcut copy(String s) {
        A.checkNotNullParameter(s, "grpCode");
        return new HomeMainStartType.Shortcut(s);
    }

    public static HomeMainStartType.Shortcut copy$default(HomeMainStartType.Shortcut homeMainStartType$Shortcut0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeMainStartType$Shortcut0.b;
        }
        return homeMainStartType$Shortcut0.copy(s);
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
        return object0 instanceof HomeMainStartType.Shortcut ? A.areEqual(this.b, ((HomeMainStartType.Shortcut)object0).b) : false;
    }

    public final String getGrpCode() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Shortcut(grpCode="), this.b, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.b);
    }
}

