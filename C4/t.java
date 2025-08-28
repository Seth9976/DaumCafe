package C4;

import B4.b;
import android.os.Parcel;
import com.google.android.gms.internal.common.a;
import com.google.android.gms.internal.common.h;

public final class t extends a {
    public final int zze() {
        Parcel parcel0 = this.a(this.b(), 6);
        int v = parcel0.readInt();
        parcel0.recycle();
        return v;
    }

    public final int zzf(b b0, String s, boolean z) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        h.zzc(parcel0, z);
        Parcel parcel1 = this.a(parcel0, 3);
        int v = parcel1.readInt();
        parcel1.recycle();
        return v;
    }

    public final int zzg(b b0, String s, boolean z) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        h.zzc(parcel0, z);
        Parcel parcel1 = this.a(parcel0, 5);
        int v = parcel1.readInt();
        parcel1.recycle();
        return v;
    }

    public final b zzh(b b0, String s, int v) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeInt(v);
        Parcel parcel1 = this.a(parcel0, 2);
        b b1 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b1;
    }

    public final b zzi(b b0, String s, int v, b b1) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeInt(v);
        h.zzf(parcel0, b1);
        Parcel parcel1 = this.a(parcel0, 8);
        b b2 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b2;
    }

    public final b zzj(b b0, String s, int v) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeInt(v);
        Parcel parcel1 = this.a(parcel0, 4);
        b b1 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b1;
    }

    public final b zzk(b b0, String s, boolean z, long v) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        h.zzc(parcel0, z);
        parcel0.writeLong(v);
        Parcel parcel1 = this.a(parcel0, 7);
        b b1 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b1;
    }
}

