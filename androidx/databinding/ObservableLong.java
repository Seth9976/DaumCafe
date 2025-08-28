package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableLong extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private long mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableLong.CREATOR = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableLong() {
        super();
    }

    public ObservableLong(long v) {
        super();
        this.mValue = v;
    }

    public ObservableLong(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long get() {
        return this.mValue;
    }

    public void set(long v) {
        if(v != this.mValue) {
            this.mValue = v;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeLong(this.mValue);
    }
}

