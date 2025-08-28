package net.daum.android.cafe.favorite;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class c implements Parcelable.Creator {
    public c() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final FavoriteActionInfo.Cafe createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        FavoriteState favoriteState0 = (FavoriteState)parcel0.readParcelable(FavoriteActionInfo.Cafe.class.getClassLoader());
        return parcel0.readInt() == 0 ? new FavoriteActionInfo.Cafe(favoriteState0, false, parcel0.readString(), parcel0.readString()) : new FavoriteActionInfo.Cafe(favoriteState0, true, parcel0.readString(), parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final FavoriteActionInfo.Cafe[] newArray(int v) {
        return new FavoriteActionInfo.Cafe[v];
    }
}

