package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
class ActionMenuPresenter.SavedState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public int openSubMenuId;

    static {
        ActionMenuPresenter.SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.openSubMenuId);
    }
}

