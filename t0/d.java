package t0;

import android.os.IBinder;
import android.os.Parcel;

public final class d implements f {
    public IBinder a;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    public String getInterfaceDescriptor() {
        return f.DESCRIPTOR;
    }

    @Override  // t0.f
    public void isPermissionRevocationEnabledForApp(c c0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(f.DESCRIPTOR);
            parcel0.writeStrongInterface(c0);
            this.a.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

