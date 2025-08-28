package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import r4.i;

public final class zze implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Messenger b;

    static {
        zze.CREATOR = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public zze(IBinder iBinder0) {
        super();
        this.b = new Messenger(iBinder0);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        try {
            return this.zza().equals(((zze)object0).zza());
        }
        catch(ClassCastException unused_ex) {
            return false;
        }
    }

    @Override
    public final int hashCode() {
        return this.zza().hashCode();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        this.b.getClass();
        parcel0.writeStrongBinder(this.b.getBinder());
    }

    public final IBinder zza() {
        this.b.getClass();
        return this.b.getBinder();
    }

    public final void zzb(Message message0) {
        this.b.getClass();
        this.b.send(message0);
    }
}

