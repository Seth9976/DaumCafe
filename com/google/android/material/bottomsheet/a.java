package com.google.android.material.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;

public final class a implements Parcelable.ClassLoaderCreator {
    public SavedState createFromParcel(Parcel parcel0) {
        return new SavedState(parcel0, null);
    }

    public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return new SavedState(parcel0, classLoader0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public SavedState[] newArray(int v) {
        return new SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

