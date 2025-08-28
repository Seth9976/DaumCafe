package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

public final class y implements Parcelable.Creator {
    public y() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final Write createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return parcel0.readInt() == 0 ? new Write(null) : new Write(((WriteTargetTable)WriteTargetTable.CREATOR.createFromParcel(parcel0)));
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final Write[] newArray(int v) {
        return new Write[v];
    }
}

