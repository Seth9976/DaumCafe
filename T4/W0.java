package t4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class w0 extends BroadcastReceiver {
    public Context a;
    public final v0 b;

    public w0(v0 v00) {
        super();
        this.b = v00;
    }

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        Uri uri0 = intent0.getData();
        if("com.google.android.gms".equals((uri0 == null ? null : uri0.getSchemeSpecificPart()))) {
            this.b.zaa();
            this.zab();
        }
    }

    public final void zaa(Context context0) {
        this.a = context0;
    }

    public final void zab() {
        __monitor_enter(this);
        try {
            Context context0 = this.a;
            if(context0 != null) {
                context0.unregisterReceiver(this);
            }
            this.a = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

