package i;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class a implements c {
    public IBinder a;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    public String getInterfaceDescriptor() {
        return c.DESCRIPTOR;
    }

    @Override  // i.c
    public void send(int v, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(c.DESCRIPTOR);
            parcel0.writeInt(v);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            this.a.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

