package com.google.android.material.search;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;

public final class c implements Parcelable.ClassLoaderCreator {
    public SearchView.SavedState createFromParcel(Parcel parcel0) {
        return new SearchView.SavedState(parcel0);
    }

    public SearchView.SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return new SearchView.SavedState(parcel0, classLoader0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public SearchView.SavedState[] newArray(int v) {
        return new SearchView.SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

