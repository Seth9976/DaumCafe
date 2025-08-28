package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class v0 implements Parcelable.Creator {
    public SavedState createFromParcel(Parcel parcel0) {
        SavedState linearLayoutManager$SavedState0 = new SavedState();  // 初始化器: Ljava/lang/Object;-><init>()V
        linearLayoutManager$SavedState0.b = parcel0.readInt();
        linearLayoutManager$SavedState0.c = parcel0.readInt();
        linearLayoutManager$SavedState0.d = parcel0.readInt() == 1;
        return linearLayoutManager$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public SavedState[] newArray(int v) {
        return new SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

