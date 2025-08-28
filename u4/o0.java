package u4;

import B4.b;
import android.os.Parcel;
import com.google.android.gms.internal.common.a;

public final class o0 extends a implements q0 {
    @Override  // u4.q0
    public final int zzc() {
        Parcel parcel0 = this.a(this.b(), 2);
        int v = parcel0.readInt();
        parcel0.recycle();
        return v;
    }

    @Override  // u4.q0
    public final b zzd() {
        Parcel parcel0 = this.a(this.b(), 1);
        b b0 = B4.a.asInterface(parcel0.readStrongBinder());
        parcel0.recycle();
        return b0;
    }
}

