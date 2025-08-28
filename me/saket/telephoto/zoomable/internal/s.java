package me.saket.telephoto.zoomable.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class s implements Parcelable.Creator {
    public s() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final ZoomableSavedState createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        Float float0 = null;
        Float float1 = parcel0.readInt() == 0 ? null : parcel0.readFloat();
        Float float2 = parcel0.readInt() == 0 ? null : parcel0.readFloat();
        if(parcel0.readInt() != 0) {
            float0 = parcel0.readFloat();
        }
        return new ZoomableSavedState(float1, float2, float0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final ZoomableSavedState[] newArray(int v) {
        return new ZoomableSavedState[v];
    }
}

