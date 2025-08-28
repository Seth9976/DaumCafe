package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.view.View.BaseSavedState;

class LottieAnimationView.SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR;
    public String b;
    public int c;
    public float d;
    public boolean e;
    public String f;
    public int g;
    public int h;

    static {
        LottieAnimationView.SavedState.CREATOR = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.view.View$BaseSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeString(this.b);
        parcel0.writeFloat(this.d);
        parcel0.writeInt(((int)this.e));
        parcel0.writeString(this.f);
        parcel0.writeInt(this.g);
        parcel0.writeInt(this.h);
    }
}

