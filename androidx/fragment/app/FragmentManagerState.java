package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public ArrayList b;
    public ArrayList c;
    public BackStackRecordState[] d;
    public int e;
    public String f;
    public final ArrayList g;
    public final ArrayList h;
    public ArrayList i;

    static {
        FragmentManagerState.CREATOR = new D0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public FragmentManagerState() {
        super();
        this.f = null;
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public FragmentManagerState(Parcel parcel0) {
        super();
        this.f = null;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.b = parcel0.createStringArrayList();
        this.c = parcel0.createStringArrayList();
        this.d = (BackStackRecordState[])parcel0.createTypedArray(BackStackRecordState.CREATOR);
        this.e = parcel0.readInt();
        this.f = parcel0.readString();
        this.g = parcel0.createStringArrayList();
        this.h = parcel0.createTypedArrayList(BackStackState.CREATOR);
        this.i = parcel0.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeStringList(this.b);
        parcel0.writeStringList(this.c);
        parcel0.writeTypedArray(this.d, v);
        parcel0.writeInt(this.e);
        parcel0.writeString(this.f);
        parcel0.writeStringList(this.g);
        parcel0.writeTypedList(this.h);
        parcel0.writeTypedList(this.i);
    }
}

