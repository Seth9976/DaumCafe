package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableFloat extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private float mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableFloat.CREATOR = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableFloat() {
        super();
    }

    public ObservableFloat(float f) {
        super();
        this.mValue = f;
    }

    public ObservableFloat(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.mValue;
    }

    public void set(float f) {
        if(f != this.mValue) {
            this.mValue = f;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeFloat(this.mValue);
    }
}

