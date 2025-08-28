package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableInt extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private int mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableInt.CREATOR = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableInt() {
        super();
    }

    public ObservableInt(int v) {
        super();
        this.mValue = v;
    }

    public ObservableInt(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int get() {
        return this.mValue;
    }

    public void set(int v) {
        if(v != this.mValue) {
            this.mValue = v;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.mValue);
    }
}

