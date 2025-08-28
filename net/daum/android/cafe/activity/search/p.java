package net.daum.android.cafe.activity.search;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class p implements Parcelable.Creator {
    public p() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final SearchTarget createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return SearchTarget.valueOf(parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final SearchTarget[] newArray(int v) {
        return new SearchTarget[v];
    }
}

