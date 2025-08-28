package androidx.versionedparcelable;

import J1.a;
import J1.e;
import J1.h;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final h b;

    static {
        ParcelImpl.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ParcelImpl(h h0) {
        super();
        this.b = h0;
    }

    public ParcelImpl(Parcel parcel0) {
        super();
        this.b = new e(parcel0).j();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public h getVersionedParcel() {
        return this.b;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        new e(parcel0).o(this.b);
    }
}

