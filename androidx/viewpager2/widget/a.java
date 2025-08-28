package androidx.viewpager2.widget;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;

public final class a implements Parcelable.ClassLoaderCreator {
    public SavedState createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0, null);
    }

    public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        SavedState viewPager2$SavedState0 = new SavedState(parcel0, classLoader0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V
        viewPager2$SavedState0.b = parcel0.readInt();
        viewPager2$SavedState0.c = parcel0.readInt();
        viewPager2$SavedState0.d = parcel0.readParcelable(classLoader0);
        return viewPager2$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        return this.createFromParcel(parcel0, classLoader0);
    }

    public SavedState[] newArray(int v) {
        return new SavedState[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

