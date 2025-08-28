package net.daum.android.cafe.favorite;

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

    public final Subscribed createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.readInt();
        return Subscribed.INSTANCE;
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final Subscribed[] newArray(int v) {
        return new Subscribed[v];
    }
}

