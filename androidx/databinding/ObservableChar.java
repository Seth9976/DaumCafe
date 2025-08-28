package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableChar extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = null;
    private char mValue;
    static final long serialVersionUID = 1L;

    static {
        ObservableChar.CREATOR = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ObservableChar() {
        super();
    }

    public ObservableChar(char c) {
        super();
        this.mValue = c;
    }

    public ObservableChar(o[] arr_o) {
        super(arr_o);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char get() {
        return this.mValue;
    }

    public void set(char c) {
        if(c != this.mValue) {
            this.mValue = c;
            this.notifyChange();
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(((int)this.mValue));
    }
}

