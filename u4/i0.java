package u4;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode.VmPolicy.Builder;
import android.os.StrictMode.VmPolicy;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.concurrent.Executor;
import y4.m;

public final class i0 implements ServiceConnection {
    public final HashMap b;
    public int c;
    public boolean d;
    public IBinder e;
    public final g0 f;
    public ComponentName g;
    public final k0 h;

    public i0(k0 k00, g0 g00) {
        this.h = k00;
        super();
        this.f = g00;
        this.b = new HashMap();
        this.c = 2;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        HashMap hashMap0 = this.h.e;
        __monitor_enter(hashMap0);
        try {
            this.h.g.removeMessages(1, this.f);
            this.e = iBinder0;
            this.g = componentName0;
            for(Object object0: this.b.values()) {
                ((ServiceConnection)object0).onServiceConnected(componentName0, iBinder0);
            }
            this.c = 1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        HashMap hashMap0 = this.h.e;
        __monitor_enter(hashMap0);
        try {
            this.h.g.removeMessages(1, this.f);
            this.e = null;
            this.g = componentName0;
            for(Object object0: this.b.values()) {
                ((ServiceConnection)object0).onServiceDisconnected(componentName0);
            }
            this.c = 2;
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
    }

    public final int zza() {
        return this.c;
    }

    public final ComponentName zzb() {
        return this.g;
    }

    public final IBinder zzc() {
        return this.e;
    }

    public final void zzd(ServiceConnection serviceConnection0, ServiceConnection serviceConnection1, String s) {
        this.b.put(serviceConnection0, serviceConnection1);
    }

    public final void zze(String s, Executor executor0) {
        this.c = 3;
        StrictMode.VmPolicy strictMode$VmPolicy0 = StrictMode.getVmPolicy();
        if(m.isAtLeastS()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(strictMode$VmPolicy0).permitUnsafeIntentLaunch().build());
        }
        try {
            Intent intent0 = this.f.zzc(this.h.f);
            boolean z = this.h.i.zza(this.h.f, s, intent0, this, this.f.zza(), executor0);
            this.d = z;
            if(z) {
                Message message0 = this.h.g.obtainMessage(1, this.f);
                this.h.g.sendMessageDelayed(message0, this.h.k);
            }
            else {
                this.c = 2;
                try {
                    this.h.i.unbindService(this.h.f, this);
                }
                catch(IllegalArgumentException unused_ex) {
                }
            }
        }
        catch(Throwable throwable0) {
            StrictMode.setVmPolicy(strictMode$VmPolicy0);
            throw throwable0;
        }
        StrictMode.setVmPolicy(strictMode$VmPolicy0);
    }

    public final void zzf(ServiceConnection serviceConnection0, String s) {
        this.b.remove(serviceConnection0);
    }

    public final void zzg(String s) {
        this.h.g.removeMessages(1, this.f);
        this.h.i.unbindService(this.h.f, this);
        this.d = false;
        this.c = 2;
    }

    public final boolean zzh(ServiceConnection serviceConnection0) {
        return this.b.containsKey(serviceConnection0);
    }

    public final boolean zzi() {
        return this.b.isEmpty();
    }

    public final boolean zzj() {
        return this.d;
    }
}

