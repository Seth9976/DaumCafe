package x;

import android.content.ComponentName;
import android.content.Context;

public final class d extends o {
    public final Context b;

    public d(Context context0) {
        this.b = context0;
        super();
    }

    @Override  // x.o
    public final void onCustomTabsServiceConnected(ComponentName componentName0, k k0) {
        k0.warmup(0L);
        this.b.unbindService(this);
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
    }
}

