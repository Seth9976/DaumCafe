package androidx.core.widget;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class u implements Parcelable.Creator {
    public SavedState createFromParcel(Parcel parcel0) {
        SavedState nestedScrollView$SavedState0 = new SavedState(parcel0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V
        nestedScrollView$SavedState0.scrollPosition = parcel0.readInt();
        return nestedScrollView$SavedState0;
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

