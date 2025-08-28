package O3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;

public final class e implements Parcelable.Creator {
    public SpliceNullCommand createFromParcel(Parcel parcel0) {
        return new SpliceNullCommand();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public SpliceNullCommand[] newArray(int v) {
        return new SpliceNullCommand[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

