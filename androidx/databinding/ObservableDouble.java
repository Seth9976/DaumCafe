package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableDouble extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private double mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableDouble.CREATOR = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableDouble() {
        super();
    }

    public ObservableDouble(double f) {
        super();
        this.mValue = f;
    }

    public ObservableDouble(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double get() {
        return this.mValue;
    }

    public void set(double f) {
        if(f != this.mValue) {
            this.mValue = f;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeDouble(this.mValue);
    }
}

