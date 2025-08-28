package com.google.android.material.search;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;

public final class a implements Parcelable.ClassLoaderCreator {
    public SearchBar.SavedState createFromParcel(Parcel parcel0) {
        return new SearchBar.SavedState(parcel0);
    }

    public SearchBar.SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return new SearchBar.SavedState(parcel0, classLoader0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public SearchBar.SavedState[] newArray(int v) {
        return new SearchBar.SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

