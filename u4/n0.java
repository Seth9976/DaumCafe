package u4;

import android.accounts.Account;
import android.os.Parcel;
import com.google.android.gms.internal.common.a;
import com.google.android.gms.internal.common.h;

public final class n0 extends a implements n {
    @Override  // u4.n
    public final Account zzb() {
        Parcel parcel0 = this.a(this.b(), 2);
        Account account0 = (Account)h.zza(parcel0, Account.CREATOR);
        parcel0.recycle();
        return account0;
    }
}

