package androidx.navigation;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class t implements Parcelable.Creator {
    public NavBackStackEntryState createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "inParcel");
        return new NavBackStackEntryState(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public NavBackStackEntryState[] newArray(int v) {
        return new NavBackStackEntryState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

