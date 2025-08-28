package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class a implements Parcelable.Creator {
    public ActionMenuPresenter.SavedState createFromParcel(Parcel parcel0) {
        ActionMenuPresenter.SavedState actionMenuPresenter$SavedState0 = new ActionMenuPresenter.SavedState();  // 初始化器: Ljava/lang/Object;-><init>()V
        actionMenuPresenter$SavedState0.openSubMenuId = parcel0.readInt();
        return actionMenuPresenter$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public ActionMenuPresenter.SavedState[] newArray(int v) {
        return new ActionMenuPresenter.SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

