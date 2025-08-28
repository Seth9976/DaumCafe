package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class u implements Parcelable.Creator {
    public ObservableInt createFromParcel(Parcel parcel0) {
        return new ObservableInt(parcel0.readInt());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableInt[] newArray(int v) {
        return new ObservableInt[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

