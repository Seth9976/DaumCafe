package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class t implements Parcelable.Creator {
    public ObservableFloat createFromParcel(Parcel parcel0) {
        return new ObservableFloat(parcel0.readFloat());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableFloat[] newArray(int v) {
        return new ObservableFloat[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

