package Q3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.source.TrackGroup;

public final class n0 implements Parcelable.Creator {
    public TrackGroup createFromParcel(Parcel parcel0) {
        return new TrackGroup(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public TrackGroup[] newArray(int v) {
        return new TrackGroup[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

