package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class f implements Parcelable.Creator {
    public LottieAnimationView.SavedState createFromParcel(Parcel parcel0) {
        LottieAnimationView.SavedState lottieAnimationView$SavedState0 = new LottieAnimationView.SavedState(parcel0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V
        lottieAnimationView$SavedState0.b = parcel0.readString();
        lottieAnimationView$SavedState0.d = parcel0.readFloat();
        lottieAnimationView$SavedState0.e = parcel0.readInt() == 1;
        lottieAnimationView$SavedState0.f = parcel0.readString();
        lottieAnimationView$SavedState0.g = parcel0.readInt();
        lottieAnimationView$SavedState0.h = parcel0.readInt();
        return lottieAnimationView$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public LottieAnimationView.SavedState[] newArray(int v) {
        return new LottieAnimationView.SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

