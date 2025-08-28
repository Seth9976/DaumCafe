package u4;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;

public abstract class a extends m {
    public static Account getAccountBinderSafe(n n0) {
        Account account0 = null;
        if(n0 != null) {
            long v = Binder.clearCallingIdentity();
            try {
                try {
                    account0 = ((n0)n0).zzb();
                }
                catch(RemoteException unused_ex) {
                    Log.w("AccountAccessor", "Remote account accessor probably died");
                }
            }
            catch(Throwable throwable0) {
                Binder.restoreCallingIdentity(v);
                throw throwable0;
            }
            Binder.restoreCallingIdentity(v);
            return account0;
        }
        return null;
    }
}

