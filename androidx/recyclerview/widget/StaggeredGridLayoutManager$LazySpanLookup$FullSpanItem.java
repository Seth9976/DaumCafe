package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Arrays;

@SuppressLint({"BanParcelableUsage"})
class StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public int b;
    public int c;
    public int[] d;
    public boolean e;

    static {
        StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.CREATOR = new Q1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public String toString() {
        return "FullSpanItem{mPosition=" + this.b + ", mGapDir=" + this.c + ", mHasUnwantedGapAfter=" + this.e + ", mGapPerSpan=" + Arrays.toString(this.d) + '}';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
        parcel0.writeInt(this.c);
        parcel0.writeInt(((int)this.e));
        int[] arr_v = this.d;
        if(arr_v != null && arr_v.length > 0) {
            parcel0.writeInt(arr_v.length);
            parcel0.writeIntArray(this.d);
            return;
        }
        parcel0.writeInt(0);
    }
}

