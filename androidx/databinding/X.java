package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class x implements Parcelable.Creator {
    public ObservableLong createFromParcel(Parcel parcel0) {
        return new ObservableLong(parcel0.readLong());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableLong[] newArray(int v) {
        return new ObservableLong[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

