package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class c implements Parcelable.Creator {
    public BackStackState createFromParcel(Parcel parcel0) {
        return new BackStackState(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public BackStackState[] newArray(int v) {
        return new BackStackState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

