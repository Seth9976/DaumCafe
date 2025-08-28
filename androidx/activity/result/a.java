package androidx.activity.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class a implements Parcelable.Creator {
    public ActivityResult createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new ActivityResult(parcel0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ActivityResult[] newArray(int v) {
        return new ActivityResult[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

