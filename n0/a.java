package N0;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import androidx.customview.view.AbsSavedState;

public final class a implements Parcelable.ClassLoaderCreator {
    public AbsSavedState createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0, null);
    }

    public AbsSavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        if(parcel0.readParcelable(classLoader0) != null) {
            throw new IllegalStateException("superState must be null");
        }
        return AbsSavedState.EMPTY_STATE;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public AbsSavedState[] newArray(int v) {
        return new AbsSavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

