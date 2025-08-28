package i;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.support.v4.os.ResultReceiver;

public final class d implements Parcelable.Creator {
    public ResultReceiver createFromParcel(Parcel parcel0) {
        return new ResultReceiver(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ResultReceiver[] newArray(int v) {
        return new ResultReceiver[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

