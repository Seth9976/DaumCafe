package net.daum.android.cafe.activity.homemain;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.setting.MyCafeTab;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0004HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0006HÆ\u0003J\u000B\u0010\u0013\u001A\u0004\u0018\u00010\bHÆ\u0003J+\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0015\u001A\u00020\u0016J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0016HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\u0016\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u0016R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/HomeMainStartType$UserSelectedTab;", "Lnet/daum/android/cafe/activity/homemain/HomeMainStartType;", "Landroid/os/Parcelable;", "mainTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "myCafeTab", "Lnet/daum/android/cafe/util/setting/MyCafeTab;", "uri", "Landroid/net/Uri;", "<init>", "(Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;Lnet/daum/android/cafe/util/setting/MyCafeTab;Landroid/net/Uri;)V", "getMainTab", "()Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "getMyCafeTab", "()Lnet/daum/android/cafe/util/setting/MyCafeTab;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMainStartType.UserSelectedTab extends B implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final MainTab b;
    public final MyCafeTab c;
    public final Uri d;

    static {
        HomeMainStartType.UserSelectedTab.CREATOR = new A();
        HomeMainStartType.UserSelectedTab.$stable = 8;
    }

    public HomeMainStartType.UserSelectedTab(MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0) {
        kotlin.jvm.internal.A.checkNotNullParameter(mainTab0, "mainTab");
        super(null);
        this.b = mainTab0;
        this.c = myCafeTab0;
        this.d = uri0;
    }

    public HomeMainStartType.UserSelectedTab(MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0, int v, s s0) {
        if((v & 2) != 0) {
            myCafeTab0 = null;
        }
        if((v & 4) != 0) {
            uri0 = null;
        }
        this(mainTab0, myCafeTab0, uri0);
    }

    public final MainTab component1() {
        return this.b;
    }

    public final MyCafeTab component2() {
        return this.c;
    }

    public final Uri component3() {
        return this.d;
    }

    public final HomeMainStartType.UserSelectedTab copy(MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0) {
        kotlin.jvm.internal.A.checkNotNullParameter(mainTab0, "mainTab");
        return new HomeMainStartType.UserSelectedTab(mainTab0, myCafeTab0, uri0);
    }

    public static HomeMainStartType.UserSelectedTab copy$default(HomeMainStartType.UserSelectedTab homeMainStartType$UserSelectedTab0, MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0, int v, Object object0) {
        if((v & 1) != 0) {
            mainTab0 = homeMainStartType$UserSelectedTab0.b;
        }
        if((v & 2) != 0) {
            myCafeTab0 = homeMainStartType$UserSelectedTab0.c;
        }
        if((v & 4) != 0) {
            uri0 = homeMainStartType$UserSelectedTab0.d;
        }
        return homeMainStartType$UserSelectedTab0.copy(mainTab0, myCafeTab0, uri0);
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
        if(!(object0 instanceof HomeMainStartType.UserSelectedTab)) {
            return false;
        }
        if(this.b != ((HomeMainStartType.UserSelectedTab)object0).b) {
            return false;
        }
        return this.c == ((HomeMainStartType.UserSelectedTab)object0).c ? kotlin.jvm.internal.A.areEqual(this.d, ((HomeMainStartType.UserSelectedTab)object0).d) : false;
    }

    public final MainTab getMainTab() {
        return this.b;
    }

    public final MyCafeTab getMyCafeTab() {
        return this.c;
    }

    public final Uri getUri() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        int v1 = 0;
        int v2 = this.c == null ? 0 : this.c.hashCode();
        Uri uri0 = this.d;
        if(uri0 != null) {
            v1 = uri0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "UserSelectedTab(mainTab=" + this.b + ", myCafeTab=" + this.c + ", uri=" + this.d + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        kotlin.jvm.internal.A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.b.name());
        MyCafeTab myCafeTab0 = this.c;
        if(myCafeTab0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(myCafeTab0.name());
        }
        parcel0.writeParcelable(this.d, v);
    }
}

