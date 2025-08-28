package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class b implements Parcelable.Creator {
    public BackStackRecordState createFromParcel(Parcel parcel0) {
        return new BackStackRecordState(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public BackStackRecordState[] newArray(int v) {
        return new BackStackRecordState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

