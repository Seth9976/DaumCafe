package androidx.customview.view;

import N0.a;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public abstract class AbsSavedState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final AbsSavedState EMPTY_STATE;
    public final Parcelable b;

    static {
        AbsSavedState.EMPTY_STATE = new AbsSavedState() {  // 初始化器: Landroidx/customview/view/AbsSavedState;-><init>()V
        };
        AbsSavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public AbsSavedState() {
        super();
        this.b = null;
    }

    public AbsSavedState(Parcel parcel0, ClassLoader classLoader0) {
        super();
        Parcelable parcelable0 = parcel0.readParcelable(classLoader0);
        if(parcelable0 == null) {
            parcelable0 = AbsSavedState.EMPTY_STATE;
        }
        this.b = parcelable0;
    }

    public AbsSavedState(Parcelable parcelable0) {
        super();
        if(parcelable0 == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        if(parcelable0 == AbsSavedState.EMPTY_STATE) {
            parcelable0 = null;
        }
        this.b = parcelable0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable getSuperState() {
        return this.b;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.b, v);
    }
}

