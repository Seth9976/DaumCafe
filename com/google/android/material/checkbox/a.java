package com.google.android.material.checkbox;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class a implements Parcelable.Creator {
    public MaterialCheckBox.SavedState createFromParcel(Parcel parcel0) {
        MaterialCheckBox.SavedState materialCheckBox$SavedState0 = new MaterialCheckBox.SavedState(parcel0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V
        materialCheckBox$SavedState0.b = (int)(((Integer)parcel0.readValue(MaterialCheckBox.SavedState.class.getClassLoader())));
        return materialCheckBox$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public MaterialCheckBox.SavedState[] newArray(int v) {
        return new MaterialCheckBox.SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

