package r4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.cloudmessaging.zze;

public final class i implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        return new zze(parcel0.readStrongBinder());
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zze[v];
    }
}

