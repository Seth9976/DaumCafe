package D3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;

public final class q implements Parcelable.Creator {
    public MdtaMetadataEntry createFromParcel(Parcel parcel0) {
        return new MdtaMetadataEntry(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public MdtaMetadataEntry[] newArray(int v) {
        return new MdtaMetadataEntry[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

