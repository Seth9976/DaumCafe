package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

public final class o implements q {
    public IBinder a;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    public String getInterfaceDescriptor() {
        return q.DESCRIPTOR;
    }

    @Override  // androidx.room.q
    public void onInvalidation(String[] arr_s) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(q.DESCRIPTOR);
            parcel0.writeStringArray(arr_s);
            this.a.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

