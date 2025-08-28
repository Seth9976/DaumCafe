package com.google.android.exoplayer2.trackselection;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class i implements Parcelable.Creator {
    public DefaultTrackSelector.Parameters createFromParcel(Parcel parcel0) {
        return new DefaultTrackSelector.Parameters(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public DefaultTrackSelector.Parameters[] newArray(int v) {
        return new DefaultTrackSelector.Parameters[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

