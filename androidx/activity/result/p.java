package androidx.activity.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class p implements Parcelable.Creator {
    public IntentSenderRequest createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "inParcel");
        return new IntentSenderRequest(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public IntentSenderRequest[] newArray(int v) {
        return new IntentSenderRequest[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

