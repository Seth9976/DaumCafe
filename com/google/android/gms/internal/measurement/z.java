package com.google.android.gms.internal.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class Z extends Binder implements IInterface {
    public Z(String s) {
        super();
        this.attachInterface(this, s);
    }

    public abstract boolean a(int arg1, Parcel arg2, Parcel arg3);

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        if(v > 0xFFFFFF) {
            return super.onTransact(v, parcel0, parcel1, v1) ? true : this.a(v, parcel0, parcel1);
        }
        parcel0.enforceInterface(this.getInterfaceDescriptor());
        return this.a(v, parcel0, parcel1);
    }
}

