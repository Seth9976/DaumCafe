package net.daum.android.cafe.activity.search.result.post;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class d implements Parcelable.Creator {
    public d() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final IntegratedPostSearchFilter.SortOrder createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return IntegratedPostSearchFilter.SortOrder.valueOf(parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final IntegratedPostSearchFilter.SortOrder[] newArray(int v) {
        return new IntegratedPostSearchFilter.SortOrder[v];
    }
}

