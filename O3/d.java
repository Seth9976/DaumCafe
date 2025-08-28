package O3;

import android.os.Parcel;

public final class d {
    public final long componentSplicePlaybackPositionUs;
    public final long componentSplicePts;
    public final int componentTag;

    public d(int v, long v1, long v2) {
        super();
        this.componentTag = v;
        this.componentSplicePts = v1;
        this.componentSplicePlaybackPositionUs = v2;
    }

    public static d createFromParcel(Parcel parcel0) {
        return new d(parcel0.readInt(), parcel0.readLong(), parcel0.readLong());
    }

    public void writeToParcel(Parcel parcel0) {
        parcel0.writeInt(this.componentTag);
        parcel0.writeLong(this.componentSplicePts);
        parcel0.writeLong(this.componentSplicePlaybackPositionUs);
    }
}

