package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class s implements Parcelable.Creator {
    public ObservableDouble createFromParcel(Parcel parcel0) {
        return new ObservableDouble(parcel0.readDouble());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableDouble[] newArray(int v) {
        return new ObservableDouble[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

