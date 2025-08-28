package i;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable.Creator;

public abstract class b extends Binder implements c {
    public b() {
        super();
        this.attachInterface(this, c.DESCRIPTOR);
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static c asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface(c.DESCRIPTOR);
        if(iInterface0 != null && iInterface0 instanceof c) {
            return (c)iInterface0;
        }
        c c0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = iBinder0;
        return c0;
    }

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        String s = c.DESCRIPTOR;
        if(v >= 1 && v <= 0xFFFFFF) {
            parcel0.enforceInterface(s);
        }
        switch(v) {
            case 1: {
                int v2 = parcel0.readInt();
                Parcelable.Creator parcelable$Creator0 = Bundle.CREATOR;
                this.send(v2, ((Bundle)(parcel0.readInt() == 0 ? null : parcelable$Creator0.createFromParcel(parcel0))));
                return true;
            }
            case 0x5F4E5446: {
                parcel1.writeString(s);
                return true;
            }
            default: {
                return super.onTransact(v, parcel0, parcel1, v1);
            }
        }
    }

    @Override  // i.c
    public abstract void send(int arg1, Bundle arg2);
}

