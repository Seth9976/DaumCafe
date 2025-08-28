package net.daum.android.cafe.activity.homemain;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class z implements Parcelable.Creator {
    public z() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final HomeMainStartType.Shortcut createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new HomeMainStartType.Shortcut(parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final HomeMainStartType.Shortcut[] newArray(int v) {
        return new HomeMainStartType.Shortcut[v];
    }
}

