package com.google.android.material.bottomappbar;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

class BottomAppBar.SavedState extends AbsSavedState {
    public static final Parcelable.Creator CREATOR;
    public int c;
    public boolean d;

    static {
        BottomAppBar.SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public BottomAppBar.SavedState(Parcel parcel0, ClassLoader classLoader0) {
        super(parcel0, classLoader0);
        this.c = parcel0.readInt();
        this.d = parcel0.readInt() != 0;
    }

    public BottomAppBar.SavedState(Parcelable parcelable0) {
        super(parcelable0);
    }

    @Override  // androidx.customview.view.AbsSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeInt(this.c);
        parcel0.writeInt(((int)this.d));
    }
}

