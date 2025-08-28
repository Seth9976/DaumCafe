package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class k implements Parcelable.Creator {
    public TimeModel createFromParcel(Parcel parcel0) {
        return new TimeModel(parcel0.readInt(), parcel0.readInt(), parcel0.readInt(), parcel0.readInt());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public TimeModel[] newArray(int v) {
        return new TimeModel[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

