package r4;

import D0.c;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zze;
import java.util.concurrent.TimeUnit;

public final class m implements Runnable {
    public final r zza;

    public m(r r0) {
        super();
        this.zza = r0;
    }

    @Override
    public final void run() {
        u u0;
        r r0;
        while(true) {
            r0 = this.zza;
            __monitor_enter(r0);
            try {
                if(r0.b != 2) {
                    break;
                }
                if(r0.e.isEmpty()) {
                    r0.c();
                    goto label_5;
                }
                goto label_7;
            }
            catch(Throwable throwable0) {
                __monitor_exit(r0);
                throw throwable0;
            }
        label_5:
            __monitor_exit(r0);
            return;
            try {
            label_7:
                u0 = (u)r0.e.poll();
                r0.f.put(u0.a, u0);
                q q0 = new q(r0, u0);
                r0.g.b.schedule(q0, 30L, TimeUnit.SECONDS);
            }
            catch(Throwable throwable0) {
                __monitor_exit(r0);
                throw throwable0;
            }
            __monitor_exit(r0);
            if(Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Sending " + u0);
            }
            Message message0 = Message.obtain();
            message0.what = u0.c;
            message0.arg1 = u0.a;
            message0.replyTo = r0.c;
            Bundle bundle0 = new Bundle();
            bundle0.putBoolean("oneWay", u0.b());
            bundle0.putString("pkg", r0.g.a.getPackageName());
            bundle0.putBundle("data", u0.d);
            message0.setData(bundle0);
            try {
                c c0 = r0.d;
                Messenger messenger0 = (Messenger)c0.a;
                if(messenger0 == null) {
                    zze zze0 = (zze)c0.b;
                    if(zze0 == null) {
                        throw new IllegalStateException("Both messengers are null");
                    }
                    zze0.zzb(message0);
                    continue;
                }
                messenger0.send(message0);
            }
            catch(RemoteException remoteException0) {
                r0.a(2, remoteException0.getMessage());
            }
        }
        __monitor_exit(r0);
    }
}

