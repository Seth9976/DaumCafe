package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class a implements IInterface {
    public final IBinder a;
    public final String b;

    public a(IBinder iBinder0, String s) {
        super();
        this.a = iBinder0;
        this.b = s;
    }

    public final Parcel a(Parcel parcel0, int v) {
        Parcel parcel1 = Parcel.obtain();
        try {
            try {
                this.a.transact(v, parcel0, parcel1, 0);
                parcel1.readException();
            }
            catch(RuntimeException runtimeException0) {
                parcel1.recycle();
                throw runtimeException0;
            }
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
        return parcel1;
    }

    @Override  // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public final Parcel b() {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken(this.b);
        return parcel0;
    }
}

