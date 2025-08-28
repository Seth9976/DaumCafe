package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class v implements Parcelable.Creator {
    public HlsTrackMetadataEntry createFromParcel(Parcel parcel0) {
        return new HlsTrackMetadataEntry(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public HlsTrackMetadataEntry[] newArray(int v) {
        return new HlsTrackMetadataEntry[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

