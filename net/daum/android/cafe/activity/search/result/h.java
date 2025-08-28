package net.daum.android.cafe.activity.search.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.SearchTarget;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SortOrder;

public final class h implements Parcelable.Creator {
    public h() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final Post createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new Post(((SearchTarget)SearchTarget.CREATOR.createFromParcel(parcel0)), ((IntegratedPostSearchFilter.SortOrder)IntegratedPostSearchFilter.SortOrder.CREATOR.createFromParcel(parcel0)));
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final Post[] newArray(int v) {
        return new Post[v];
    }
}

