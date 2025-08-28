package O3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;

public final class c implements Parcelable.Creator {
    public SpliceInsertCommand createFromParcel(Parcel parcel0) {
        return new SpliceInsertCommand(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public SpliceInsertCommand[] newArray(int v) {
        return new SpliceInsertCommand[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

