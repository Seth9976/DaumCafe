package com.google.android.material.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.G0;
import androidx.customview.view.AbsSavedState;
import k.a;

public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public boolean c;

        static {
            SavedState.CREATOR = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = parcel0.readInt() == 1;
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(((int)this.c));
        }
    }

    public boolean e;
    public boolean f;
    public boolean g;
    public static final int[] h;

    static {
        CheckableImageButton.h = new int[]{0x10100A0};
    }

    public CheckableImageButton(Context context0) {
        this(context0, null);
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.imageButtonStyle);
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.f = true;
        this.g = true;
        G0.setAccessibilityDelegate(this, new d(this));
    }

    public boolean isCheckable() {
        return this.f;
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
        return this.e;
    }

    public boolean isPressable() {
        return this.g;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.ImageView
    public int[] onCreateDrawableState(int v) {
        return this.e ? View.mergeDrawableStates(super.onCreateDrawableState(v + 1), CheckableImageButton.h) : super.onCreateDrawableState(v);
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.setChecked(((SavedState)parcelable0).c);
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        parcelable0.c = this.e;
        return parcelable0;
    }

    public void setCheckable(boolean z) {
        if(this.f != z) {
            this.f = z;
            this.sendAccessibilityEvent(0);
        }
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        if(this.f && this.e != z) {
            this.e = z;
            this.refreshDrawableState();
            this.sendAccessibilityEvent(0x800);
        }
    }

    public void setPressable(boolean z) {
        this.g = z;
    }

    @Override  // android.view.View
    public void setPressed(boolean z) {
        if(this.g) {
            super.setPressed(z);
        }
    }

    @Override  // android.widget.Checkable
    public void toggle() {
        this.setChecked(!this.e);
    }
}

