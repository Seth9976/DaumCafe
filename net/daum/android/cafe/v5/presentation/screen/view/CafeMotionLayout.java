package net.daum.android.cafe.v5.presentation.screen.view;

import G1.p;
import U7.l;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.H;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u0004\u0010\u000BJ0\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\n2\u0006\u0010\u0017\u001A\u00020\n2\u0006\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\nH\u0016J\b\u0010\u001B\u001A\u00020\u001CH\u0014J-\u0010\u001D\u001A\u00020\u00122%\b\u0002\u0010\u001E\u001A\u001F\u0012\u0013\u0012\u00110\u000E¢\u0006\f\b\u000F\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rJ\u0012\u0010\u001F\u001A\u00020\u00122\b\u0010 \u001A\u0004\u0018\u00010\u001CH\u0014R+\u0010\f\u001A\u001F\u0012\u0013\u0012\u00110\u000E¢\u0006\f\b\u000F\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafeMotionLayout;", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mOnRestoreProgress", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "progress", "", "onNestedPreScroll", "target", "Landroid/view/View;", "dx", "dy", "consumed", "", "type", "onSaveInstanceState", "Landroid/os/Parcelable;", "setRestoreProgressListener", "onRestore", "onRestoreInstanceState", "state", "SaveState", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeMotionLayout extends H {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000B\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001A\u00020\u0004J\u0016\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0004R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafeMotionLayout$SaveState;", "Landroid/os/Parcelable;", "superParcel", "startState", "", "endState", "progress", "", "<init>", "(Landroid/os/Parcelable;IIF)V", "getSuperParcel", "()Landroid/os/Parcelable;", "getStartState", "()I", "getEndState", "getProgress", "()F", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SaveState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public final Parcelable b;
        public final int c;
        public final int d;
        public final float e;

        static {
            SaveState.CREATOR = new a();
        }

        public SaveState(Parcelable parcelable0, int v, int v1, float f) {
            super();
            this.b = parcelable0;
            this.c = v;
            this.d = v1;
            this.e = f;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final int getEndState() {
            return this.d;
        }

        public final float getProgress() {
            return this.e;
        }

        public final int getStartState() {
            return this.c;
        }

        public final Parcelable getSuperParcel() {
            return this.b;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeParcelable(this.b, v);
            parcel0.writeInt(this.c);
            parcel0.writeInt(this.d);
            parcel0.writeFloat(this.e);
        }
    }

    public static final int $stable = 8;
    public l y0;

    public CafeMotionLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
    }

    public CafeMotionLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
    }

    public CafeMotionLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    @Override  // androidx.constraintlayout.motion.widget.H
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
        A.checkNotNullParameter(view0, "target");
        A.checkNotNullParameter(arr_v, "consumed");
        if(!(view0 instanceof p)) {
            super.onNestedPreScroll(view0, v, v1, arr_v, v2);
            return;
        }
        if(((p)view0).canChildScrollUp()) {
            return;
        }
        super.onNestedPreScroll(view0, v, v1, arr_v, v2);
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        SaveState cafeMotionLayout$SaveState0 = parcelable0 instanceof SaveState ? ((SaveState)parcelable0) : null;
        if(cafeMotionLayout$SaveState0 != null) {
            super.onRestoreInstanceState(cafeMotionLayout$SaveState0.getSuperParcel());
            this.setTransition(cafeMotionLayout$SaveState0.getStartState(), cafeMotionLayout$SaveState0.getEndState());
            this.setProgress(cafeMotionLayout$SaveState0.getProgress());
            l l0 = this.y0;
            if(l0 != null) {
                l0.invoke(cafeMotionLayout$SaveState0.getProgress());
            }
        }
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SaveState(super.onSaveInstanceState(), this.getStartState(), this.getEndState(), this.getTargetPosition());
    }

    public final void setRestoreProgressListener(l l0) {
        this.y0 = l0;
    }

    public static void setRestoreProgressListener$default(CafeMotionLayout cafeMotionLayout0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        cafeMotionLayout0.setRestoreProgressListener(l0);
    }
}

