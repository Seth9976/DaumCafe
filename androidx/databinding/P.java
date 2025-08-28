package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class p implements Parcelable.Creator {
    public ObservableBoolean createFromParcel(Parcel parcel0) {
        return new ObservableBoolean(parcel0.readInt() == 1);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableBoolean[] newArray(int v) {
        return new ObservableBoolean[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

