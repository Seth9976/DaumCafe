package com.google.android.material.search;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

class SearchBar.SavedState extends AbsSavedState {
    public static final Parcelable.Creator CREATOR;
    public String c;

    static {
        SearchBar.SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public SearchBar.SavedState(Parcel parcel0) {
        this(parcel0, null);
    }

    public SearchBar.SavedState(Parcel parcel0, ClassLoader classLoader0) {
        super(parcel0, classLoader0);
        this.c = parcel0.readString();
    }

    public SearchBar.SavedState(Parcelable parcelable0) {
        super(parcelable0);
    }

    @Override  // androidx.customview.view.AbsSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeString(this.c);
    }
}

