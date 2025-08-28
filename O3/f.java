package O3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;

public final class f implements Parcelable.Creator {
    public SpliceScheduleCommand createFromParcel(Parcel parcel0) {
        return new SpliceScheduleCommand(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public SpliceScheduleCommand[] newArray(int v) {
        return new SpliceScheduleCommand[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

