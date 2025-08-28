package k4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.video.ColorInfo;

public final class b implements Parcelable.Creator {
    public ColorInfo createFromParcel(Parcel parcel0) {
        return new ColorInfo(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ColorInfo[] newArray(int v) {
        return new ColorInfo[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

