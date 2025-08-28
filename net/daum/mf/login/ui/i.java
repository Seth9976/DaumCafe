package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class i implements Parcelable.Creator {
    public i() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final Login createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.readInt();
        return Login.INSTANCE;
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final Login[] newArray(int v) {
        return new Login[v];
    }
}

