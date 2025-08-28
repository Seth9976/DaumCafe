package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class c implements Parcelable.Creator {
    public DateValidatorPointForward createFromParcel(Parcel parcel0) {
        return new DateValidatorPointForward(parcel0.readLong());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public DateValidatorPointForward[] newArray(int v) {
        return new DateValidatorPointForward[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

