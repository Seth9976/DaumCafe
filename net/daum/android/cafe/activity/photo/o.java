package net.daum.android.cafe.activity.photo;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class o implements Parcelable.Creator {
    public o() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final PickPhotoExtra createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new PickPhotoExtra(parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final PickPhotoExtra[] newArray(int v) {
        return new PickPhotoExtra[v];
    }
}

