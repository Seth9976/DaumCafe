package net.daum.android.cafe.v5.presentation.screen.view;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;

public final class a implements Parcelable.Creator {
    public a() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final SaveState createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new SaveState(parcel0.readParcelable(SaveState.class.getClassLoader()), parcel0.readInt(), parcel0.readInt(), parcel0.readFloat());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final SaveState[] newArray(int v) {
        return new SaveState[v];
    }
}

