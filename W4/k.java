package w4;

import E4.b;
import android.os.Parcel;

public abstract class k extends b implements l {
    public k() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override  // E4.b
    public final boolean a(int v, Parcel parcel0, Parcel parcel1) {
        if(v == 1) {
            this.zab(parcel0.readInt());
            return true;
        }
        return false;
    }

    @Override  // w4.l
    public abstract void zab(int arg1);
}

