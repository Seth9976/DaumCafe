package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class h implements Parcelable.Creator {
    public h() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final Integration createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.readInt();
        return Integration.INSTANCE;
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final Integration[] newArray(int v) {
        return new Integration[v];
    }
}

