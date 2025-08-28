package net.daum.android.cafe.activity.homemain;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class y implements Parcelable.Creator {
    public y() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final HomeMainStartType.Scheme createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new HomeMainStartType.Scheme(((Uri)parcel0.readParcelable(HomeMainStartType.Scheme.class.getClassLoader())));
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final HomeMainStartType.Scheme[] newArray(int v) {
        return new HomeMainStartType.Scheme[v];
    }
}

