package u4;

import android.content.ComponentName;
import android.os.Handler.Callback;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;

public final class j0 implements Handler.Callback {
    public final k0 b;

    public j0(k0 k00) {
        super();
        this.b = k00;
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        switch(message0.what) {
            case 0: {
                HashMap hashMap0 = this.b.e;
                __monitor_enter(hashMap0);
                try {
                    g0 g00 = (g0)message0.obj;
                    i0 i00 = (i0)this.b.e.get(g00);
                    if(i00 != null && i00.zzi()) {
                        if(i00.zzj()) {
                            i00.zzg("GmsClientSupervisor");
                        }
                        this.b.e.remove(g00);
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(hashMap0);
                    throw throwable0;
                }
                __monitor_exit(hashMap0);
                return true;
            }
            case 1: {
                HashMap hashMap1 = this.b.e;
                __monitor_enter(hashMap1);
                try {
                    g0 g01 = (g0)message0.obj;
                    i0 i01 = (i0)this.b.e.get(g01);
                    if(i01 != null && i01.zza() == 3) {
                        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + g01, new Exception());
                        ComponentName componentName0 = i01.zzb() == null ? g01.zzb() : i01.zzb();
                        if(componentName0 == null) {
                            String s = g01.zzd();
                            s.checkNotNull(s);
                            componentName0 = new ComponentName(s, "unknown");
                        }
                        i01.onServiceDisconnected(componentName0);
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(hashMap1);
                    throw throwable1;
                }
                __monitor_exit(hashMap1);
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

