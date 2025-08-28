package Q3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.source.TrackGroupArray;

public final class o0 implements Parcelable.Creator {
    public TrackGroupArray createFromParcel(Parcel parcel0) {
        return new TrackGroupArray(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public TrackGroupArray[] newArray(int v) {
        return new TrackGroupArray[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

