package C4;

import B4.b;
import android.os.Parcel;
import com.google.android.gms.internal.common.a;
import com.google.android.gms.internal.common.h;

public final class u extends a {
    public final b zze(b b0, String s, int v, b b1) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeInt(v);
        h.zzf(parcel0, b1);
        Parcel parcel1 = this.a(parcel0, 2);
        b b2 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b2;
    }

    public final b zzf(b b0, String s, int v, b b1) {
        Parcel parcel0 = this.b();
        h.zzf(parcel0, b0);
        parcel0.writeString(s);
        parcel0.writeInt(v);
        h.zzf(parcel0, b1);
        Parcel parcel1 = this.a(parcel0, 3);
        b b2 = B4.a.asInterface(parcel1.readStrongBinder());
        parcel1.recycle();
        return b2;
    }
}

