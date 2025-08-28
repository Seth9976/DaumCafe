package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class l implements Parcelable.Creator {
    public l() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final CreateMail createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return parcel0.readInt() == 0 ? new CreateMail(false) : new CreateMail(true);
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final CreateMail[] newArray(int v) {
        return new CreateMail[v];
    }
}

