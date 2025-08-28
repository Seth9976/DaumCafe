package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class q implements Parcelable.Creator {
    public ObservableByte createFromParcel(Parcel parcel0) {
        return new ObservableByte(parcel0.readByte());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableByte[] newArray(int v) {
        return new ObservableByte[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

