package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class t implements Parcelable.Creator {
    public MediaBrowserCompat.MediaItem createFromParcel(Parcel parcel0) {
        return new MediaBrowserCompat.MediaItem(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public MediaBrowserCompat.MediaItem[] newArray(int v) {
        return new MediaBrowserCompat.MediaItem[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

