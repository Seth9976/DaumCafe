package u4;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.g;
import com.google.android.gms.internal.common.h;

public abstract class m extends g implements n {
    public m() {
        super("com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override  // com.google.android.gms.internal.common.g
    public final boolean a(int v, Parcel parcel0, Parcel parcel1) {
        if(v == 2) {
            Account account0 = this.zzb();
            parcel1.writeNoException();
            h.zze(parcel1, account0);
            return true;
        }
        return false;
    }

    public static n asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        return iInterface0 instanceof n ? ((n)iInterface0) : new n0(iBinder0, "com.google.android.gms.common.internal.IAccountAccessor");  // 初始化器: Lcom/google/android/gms/internal/common/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }

    @Override  // u4.n
    public abstract Account zzb();
}

