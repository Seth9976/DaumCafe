package u0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.concurrent.futures.n;
import t0.d;
import t0.e;
import t0.f;

public final class u implements ServiceConnection {
    public n b;
    public final Context c;
    public boolean d;

    public u(Context context0) {
        super();
        this.d = false;
        this.c = context0;
    }

    public void connectAndFetchResult(n n0) {
        if(this.d) {
            throw new IllegalStateException("Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.");
        }
        this.d = true;
        this.b = n0;
        Intent intent0 = new Intent("android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService").setPackage(r.getPermissionRevocationVerifierApp(this.c.getPackageManager()));
        this.c.bindService(intent0, this, 1);
    }

    public void disconnectFromService() {
        if(!this.d) {
            throw new IllegalStateException("bindService must be called before unbind");
        }
        this.d = false;
        this.c.unbindService(this);
    }

    @Override  // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        f f0 = e.asInterface(iBinder0);
        try {
            ((d)f0).isPermissionRevocationEnabledForApp(new t(this));
        }
        catch(RemoteException unused_ex) {
            this.b.set(0);
        }
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
    }
}

