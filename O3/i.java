package O3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;

public final class i implements Parcelable.Creator {
    public TimeSignalCommand createFromParcel(Parcel parcel0) {
        return new TimeSignalCommand(parcel0.readLong(), parcel0.readLong());
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public TimeSignalCommand[] newArray(int v) {
        return new TimeSignalCommand[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

