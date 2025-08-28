package D4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public abstract class d extends Binder implements e, IInterface {
    public static e zza(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterface0 instanceof e ? ((e)iInterface0) : new c(iBinder0);  // 初始化器: LD4/a;-><init>(Landroid/os/IBinder;)V
    }
}

