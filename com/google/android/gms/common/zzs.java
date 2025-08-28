package com.google.android.gms.common;

import B4.b;
import B4.c;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s4.q;
import s4.r;
import s4.w;
import u4.p0;

public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String b;
    public final q c;
    public final boolean d;
    public final boolean e;

    static {
        zzs.CREATOR = new w();
    }

    public zzs(String s, IBinder iBinder0, boolean z, boolean z1) {
        super();
        b b0;
        this.b = s;
        q q0 = null;
        if(iBinder0 != null) {
            try {
                b0 = p0.zzg(iBinder0).zzd();
            }
            catch(RemoteException remoteException0) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", remoteException0);
                this.c = q0;
                this.d = z;
                this.e = z1;
                return;
            }
            byte[] arr_b = b0 == null ? null : ((byte[])c.unwrap(b0));
            if(arr_b == null) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            }
            else {
                q0 = new r(arr_b);
            }
        }
        this.c = q0;
        this.d = z;
        this.e = z1;
    }

    public zzs(String s, q q0, boolean z, boolean z1) {
        super();
        this.b = s;
        this.c = q0;
        this.d = z;
        this.e = z1;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = v4.b.beginObjectHeader(parcel0);
        v4.b.writeString(parcel0, 1, this.b, false);
        q q0 = this.c;
        if(q0 == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            q0 = null;
        }
        v4.b.writeIBinder(parcel0, 2, q0, false);
        v4.b.writeBoolean(parcel0, 3, this.d);
        v4.b.writeBoolean(parcel0, 4, this.e);
        v4.b.finishObjectHeader(parcel0, v1);
    }
}

