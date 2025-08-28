package u4;

import B4.b;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.g;
import com.google.android.gms.internal.common.h;

public abstract class p0 extends g implements q0 {
    public p0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override  // com.google.android.gms.internal.common.g
    public final boolean a(int v, Parcel parcel0, Parcel parcel1) {
        switch(v) {
            case 1: {
                b b0 = this.zzd();
                parcel1.writeNoException();
                h.zzf(parcel1, b0);
                return true;
            }
            case 2: {
                int v1 = this.zzc();
                parcel1.writeNoException();
                parcel1.writeInt(v1);
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // u4.q0
    public abstract int zzc();

    @Override  // u4.q0
    public abstract b zzd();

    public static q0 zzg(IBinder iBinder0) {
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterface0 instanceof q0 ? ((q0)iInterface0) : new o0(iBinder0, "com.google.android.gms.common.internal.ICertData");  // 初始化器: Lcom/google/android/gms/internal/common/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }
}

