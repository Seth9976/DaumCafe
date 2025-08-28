package com.google.android.exoplayer2.trackselection;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class k implements Parcelable.Creator {
    public DefaultTrackSelector.SelectionOverride createFromParcel(Parcel parcel0) {
        return new DefaultTrackSelector.SelectionOverride(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public DefaultTrackSelector.SelectionOverride[] newArray(int v) {
        return new DefaultTrackSelector.SelectionOverride[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

