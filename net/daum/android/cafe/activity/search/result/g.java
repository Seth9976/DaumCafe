package net.daum.android.cafe.activity.search.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class g implements Parcelable.Creator {
    public g() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final SearchTab createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return SearchTab.valueOf(parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final SearchTab[] newArray(int v) {
        return new SearchTab[v];
    }
}

