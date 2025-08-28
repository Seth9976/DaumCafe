package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableShort extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private short mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableShort.CREATOR = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableShort() {
        super();
    }

    public ObservableShort(short v) {
        super();
        this.mValue = v;
    }

    public ObservableShort(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short get() {
        return this.mValue;
    }

    public void set(short v) {
        if(v != this.mValue) {
            this.mValue = v;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(((int)this.mValue));
    }
}

