package u4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

public final class b0 extends O {
    public final h e;
    public final IBinder zze;

    public b0(h h0, int v, IBinder iBinder0, Bundle bundle0) {
        this.e = h0;
        super(h0, v, bundle0);
        this.zze = iBinder0;
    }

    @Override  // u4.O
    public final void b(ConnectionResult connectionResult0) {
        h h0 = this.e;
        d d0 = h0.w;
        if(d0 != null) {
            d0.onConnectionFailed(connectionResult0);
        }
        h0.e(connectionResult0);
    }

    @Override  // u4.O
    public final boolean c() {
        String s;
        try {
            s.checkNotNull(this.zze);
            s = this.zze.getInterfaceDescriptor();
        }
        catch(RemoteException unused_ex) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
        h h0 = this.e;
        if(!h0.c().equals(s)) {
            Log.w("GmsClient", "service descriptor mismatch: " + h0.c() + " vs. " + s);
            return false;
        }
        IInterface iInterface0 = h0.createServiceInterface(this.zze);
        if(iInterface0 != null && (h.f(h0, 2, 4, iInterface0) || h.f(h0, 3, 4, iInterface0))) {
            h0.A = null;
            c c0 = h0.v;
            if(c0 != null) {
                c0.onConnected(null);
            }
            return true;
        }
        return false;
    }
}

