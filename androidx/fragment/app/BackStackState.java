package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final ArrayList b;
    public final ArrayList c;

    static {
        BackStackState.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public BackStackState(Parcel parcel0) {
        super();
        this.b = parcel0.createStringArrayList();
        this.c = parcel0.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    public BackStackState(ArrayList arrayList0, ArrayList arrayList1) {
        super();
        this.b = arrayList0;
        this.c = arrayList1;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeStringList(this.b);
        parcel0.writeTypedList(this.c);
    }
}

