package y2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import m4.b;
import z2.a;

public final class c implements ServiceConnection {
    public final e b;
    public final d c;

    public c(d d0, e e0) {
        super();
        this.c = d0;
        if(e0 == null) {
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }
        this.b = e0;
    }

    @Override  // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        a.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        this.c.c = b.a(iBinder0);
        this.c.a = 2;
        this.b.onInstallReferrerSetupFinished(0);
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
        a.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        this.c.c = null;
        this.c.a = 0;
        this.b.onInstallReferrerServiceDisconnected();
    }
}

