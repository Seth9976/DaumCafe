package t0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class e extends Binder implements f {
    public e() {
        super();
        this.attachInterface(this, f.DESCRIPTOR);
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static f asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface(f.DESCRIPTOR);
        if(iInterface0 != null && iInterface0 instanceof f) {
            return (f)iInterface0;
        }
        f f0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        f0.a = iBinder0;
        return f0;
    }

    @Override  // t0.f
    public abstract void isPermissionRevocationEnabledForApp(c arg1);

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        String s = f.DESCRIPTOR;
        if(v >= 1 && v <= 0xFFFFFF) {
            parcel0.enforceInterface(s);
        }
        switch(v) {
            case 1: {
                this.isPermissionRevocationEnabledForApp(b.asInterface(parcel0.readStrongBinder()));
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
}

