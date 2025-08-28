package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class L0 implements Parcelable.Creator {
    public ParcelableSnapshotMutableIntState createFromParcel(Parcel parcel0) {
        return new ParcelableSnapshotMutableIntState(parcel0.readInt());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ParcelableSnapshotMutableIntState[] newArray(int v) {
        return new ParcelableSnapshotMutableIntState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

