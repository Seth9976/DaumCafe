package w3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.drm.DrmInitData;

public final class m implements Parcelable.Creator {
    public DrmInitData createFromParcel(Parcel parcel0) {
        return new DrmInitData(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public DrmInitData[] newArray(int v) {
        return new DrmInitData[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

