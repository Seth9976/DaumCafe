package D4;

import android.os.Parcel;

public final class c extends a implements e {
    @Override  // D4.e
    public final String zzc() {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        Parcel parcel1 = this.a(parcel0, 1);
        String s = parcel1.readString();
        parcel1.recycle();
        return s;
    }

    @Override  // D4.e
    public final boolean zzd() {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        Parcel parcel1 = this.a(parcel0, 6);
        boolean z = b.zzb(parcel1);
        parcel1.recycle();
        return z;
    }

    @Override  // D4.e
    public final boolean zze(boolean z) {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        b.zza(parcel0, true);
        Parcel parcel1 = this.a(parcel0, 2);
        boolean z1 = b.zzb(parcel1);
        parcel1.recycle();
        return z1;
    }
}

