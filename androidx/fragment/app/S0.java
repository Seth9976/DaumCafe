package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class s0 implements Parcelable.Creator {
    public FragmentManager.LaunchedFragmentInfo createFromParcel(Parcel parcel0) {
        FragmentManager.LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo0 = new FragmentManager.LaunchedFragmentInfo();  // 初始化器: Ljava/lang/Object;-><init>()V
        fragmentManager$LaunchedFragmentInfo0.b = parcel0.readString();
        fragmentManager$LaunchedFragmentInfo0.c = parcel0.readInt();
        return fragmentManager$LaunchedFragmentInfo0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public FragmentManager.LaunchedFragmentInfo[] newArray(int v) {
        return new FragmentManager.LaunchedFragmentInfo[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

