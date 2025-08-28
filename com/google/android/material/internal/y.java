package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;

public final class y implements Parcelable.ClassLoaderCreator {
    public ParcelableSparseArray createFromParcel(Parcel parcel0) {
        return new ParcelableSparseArray(parcel0, null);
    }

    public ParcelableSparseArray createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return new ParcelableSparseArray(parcel0, classLoader0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public ParcelableSparseArray[] newArray(int v) {
        return new ParcelableSparseArray[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

