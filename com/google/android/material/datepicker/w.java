package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class w implements Parcelable.Creator {
    public Month createFromParcel(Parcel parcel0) {
        return Month.a(parcel0.readInt(), parcel0.readInt());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public Month[] newArray(int v) {
        return new Month[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

