package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableBoolean extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private boolean mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableBoolean.CREATOR = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableBoolean() {
        super();
    }

    public ObservableBoolean(boolean z) {
        super();
        this.mValue = z;
    }

    public ObservableBoolean(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean get() {
        return this.mValue;
    }

    public void set(boolean z) {
        if(z != this.mValue) {
            this.mValue = z;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(((int)this.mValue));
    }
}

