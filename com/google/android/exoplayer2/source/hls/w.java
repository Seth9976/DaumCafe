package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class w implements Parcelable.Creator {
    public VariantInfo createFromParcel(Parcel parcel0) {
        return new VariantInfo(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public VariantInfo[] newArray(int v) {
        return new VariantInfo[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

