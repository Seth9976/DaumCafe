package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
class FragmentManager.LaunchedFragmentInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public String b;
    public int c;

    static {
        FragmentManager.LaunchedFragmentInfo.CREATOR = new s0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public FragmentManager.LaunchedFragmentInfo(String s, int v) {
        super();
        this.b = s;
        this.c = v;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.b);
        parcel0.writeInt(this.c);
    }
}

