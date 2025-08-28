package com.google.android.material.checkbox;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.view.View.BaseSavedState;
import androidx.compose.animation.j0;

class MaterialCheckBox.SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR;
    public int b;

    static {
        MaterialCheckBox.SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MaterialCheckBox.SavedState{");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append(" CheckedState=");
        switch(this.b) {
            case 1: {
                return j0.r(stringBuilder0, "checked", "}");
            }
            case 2: {
                return j0.r(stringBuilder0, "indeterminate", "}");
            }
            default: {
                return j0.r(stringBuilder0, "unchecked", "}");
            }
        }
    }

    @Override  // android.view.View$BaseSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeValue(this.b);
    }
}

