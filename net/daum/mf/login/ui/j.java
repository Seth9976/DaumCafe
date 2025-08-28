package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class j implements Parcelable.Creator {
    public j() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final MailCreation createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.readInt();
        return MailCreation.INSTANCE;
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final MailCreation[] newArray(int v) {
        return new MailCreation[v];
    }
}

