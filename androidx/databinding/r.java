package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class r implements Parcelable.Creator {
    public ObservableChar createFromParcel(Parcel parcel0) {
        return new ObservableChar(((char)parcel0.readInt()));
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ObservableChar[] newArray(int v) {
        return new ObservableChar[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

