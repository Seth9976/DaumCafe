package w4;

import E4.a;
import E4.c;
import android.os.Parcel;

public final class m extends a {
    public final void zae(l l0) {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken(this.b);
        c.zad(parcel0, l0);
        try {
            this.a.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

