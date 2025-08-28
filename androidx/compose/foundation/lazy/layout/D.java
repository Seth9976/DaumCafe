package androidx.compose.foundation.lazy.layout;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class d implements Parcelable.Creator {
    public DefaultLazyKey createFromParcel(Parcel parcel0) {
        return new DefaultLazyKey(parcel0.readInt());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public DefaultLazyKey[] newArray(int v) {
        return new DefaultLazyKey[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

