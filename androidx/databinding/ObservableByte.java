package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableByte extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private byte mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableByte.CREATOR = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableByte() {
        super();
    }

    public ObservableByte(byte b) {
        super();
        this.mValue = b;
    }

    public ObservableByte(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte get() {
        return this.mValue;
    }

    public void set(byte b) {
        if(b != this.mValue) {
            this.mValue = b;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeByte(this.mValue);
    }
}

