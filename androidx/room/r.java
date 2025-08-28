package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

public final class r implements t {
    public IBinder a;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override  // androidx.room.t
    public void broadcastInvalidation(int v, String[] arr_s) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(t.DESCRIPTOR);
            parcel0.writeInt(v);
            parcel0.writeStringArray(arr_s);
            this.a.transact(3, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }

    public String getInterfaceDescriptor() {
        return t.DESCRIPTOR;
    }

    @Override  // androidx.room.t
    public int registerCallback(q q0, String s) {
        int v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(t.DESCRIPTOR);
            parcel0.writeStrongInterface(q0);
            parcel0.writeString(s);
            this.a.transact(1, parcel0, parcel1, 0);
            parcel1.readException();
            v = parcel1.readInt();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v;
    }

    @Override  // androidx.room.t
    public void unregisterCallback(q q0, int v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken(t.DESCRIPTOR);
            parcel0.writeStrongInterface(q0);
            parcel0.writeInt(v);
            this.a.transact(2, parcel0, parcel1, 0);
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }
}

