package u4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.common.j;
import java.util.HashMap;
import java.util.concurrent.Executor;
import x4.a;

public final class k0 extends l {
    public final HashMap e;
    public final Context f;
    public volatile j g;
    public final j0 h;
    public final a i;
    public final long j;
    public final long k;

    public k0(Context context0, Looper looper0) {
        super();
        this.e = new HashMap();
        j0 j00 = new j0(this);
        this.h = j00;
        this.f = context0.getApplicationContext();
        this.g = new j(looper0, j00);
        this.i = a.getInstance();
        this.j = 5000L;
        this.k = 300000L;
    }

    @Override  // u4.l
    public final void a(g0 g00, ServiceConnection serviceConnection0, String s) {
        s.checkNotNull(serviceConnection0, "ServiceConnection must not be null");
        HashMap hashMap0 = this.e;
        __monitor_enter(hashMap0);
        try {
            i0 i00 = (i0)this.e.get(g00);
            if(i00 == null) {
                throw new IllegalStateException("Nonexistent connection status for service config: " + g00.toString());
            }
            if(!i00.zzh(serviceConnection0)) {
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + g00.toString());
            }
            i00.zzf(serviceConnection0, s);
            if(i00.zzi()) {
                Message message0 = this.g.obtainMessage(0, g00);
                this.g.sendMessageDelayed(message0, this.j);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
    }

    @Override  // u4.l
    public final boolean b(g0 g00, ServiceConnection serviceConnection0, String s, Executor executor0) {
        i0 i00;
        s.checkNotNull(serviceConnection0, "ServiceConnection must not be null");
        HashMap hashMap0 = this.e;
        __monitor_enter(hashMap0);
        try {
            i00 = (i0)this.e.get(g00);
            if(i00 == null) {
                i00 = new i0(this, g00);
                i00.zzd(serviceConnection0, serviceConnection0, s);
                i00.zze(s, executor0);
                this.e.put(g00, i00);
            }
            else {
                this.g.removeMessages(0, g00);
                if(i00.zzh(serviceConnection0)) {
                    throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + g00.toString());
                }
                i00.zzd(serviceConnection0, serviceConnection0, s);
                switch(i00.zza()) {
                    case 1: {
                        serviceConnection0.onServiceConnected(i00.zzb(), i00.zzc());
                        break;
                    }
                    case 2: {
                        i00.zze(s, executor0);
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
        return i00.zzj();
    }
}

