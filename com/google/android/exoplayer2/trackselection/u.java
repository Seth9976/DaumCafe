package com.google.android.exoplayer2.trackselection;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class u implements Parcelable.Creator {
    public TrackSelectionParameters createFromParcel(Parcel parcel0) {
        return new TrackSelectionParameters(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public TrackSelectionParameters[] newArray(int v) {
        return new TrackSelectionParameters[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

