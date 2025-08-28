package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

public final class z implements Parcelable.Creator {
    public z() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final WriteWithTable createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new WriteWithTable(((WriteTargetTable)WriteTargetTable.CREATOR.createFromParcel(parcel0)));
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final WriteWithTable[] newArray(int v) {
        return new WriteWithTable[v];
    }
}

