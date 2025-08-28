package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class n implements Parcelable.Creator {
    public n() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final IntegrateAccount createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return parcel0.readInt() == 0 ? new IntegrateAccount(false) : new IntegrateAccount(true);
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final IntegrateAccount[] newArray(int v) {
        return new IntegrateAccount[v];
    }
}

