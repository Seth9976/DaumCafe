package r4;

import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzs;

public final class p implements Handler.Callback {
    public final r zza;

    public p(r r0) {
        super();
        this.zza = r0;
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        u u0;
        int v = message0.arg1;
        if(Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Received response to request: " + v);
        }
        r r0 = this.zza;
        __monitor_enter(r0);
        try {
            u0 = (u)r0.f.get(v);
            if(u0 == null) {
                Log.w("MessengerIpcClient", "Received response for unknown request: " + v);
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
    label_8:
        __monitor_exit(r0);
        return true;
        try {
        label_10:
            r0.f.remove(v);
            r0.c();
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
        __monitor_exit(r0);
        Bundle bundle0 = message0.getData();
        if(bundle0.getBoolean("unsupported", false)) {
            u0.c(new zzs(4, "Not supported by GmsCore", null));
            return true;
        }
        u0.a(bundle0);
        return true;
    }
}

