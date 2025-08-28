package n4;

import D4.e;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import s4.a;
import u4.s;

public class b {
    public a a;
    public e b;
    public boolean c;
    public final Object d;
    public d e;
    public final Context f;
    public final long g;

    public b(Context context0) {
        this(context0, 30000L, false, false);
    }

    public b(Context context0, long v, boolean z, boolean z1) {
        super();
        this.d = new Object();
        s.checkNotNull(context0);
        if(z) {
            Context context1 = context0.getApplicationContext();
            if(context1 != null) {
                context0 = context1;
            }
        }
        this.f = context0;
        this.c = false;
        this.g = v;
    }

    public final void a(boolean z) {
        e e0;
        a a0;
        s.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        __monitor_enter(this);
        try {
            if(this.c) {
                this.zza();
            }
            Context context0 = this.f;
            try {
                context0.getPackageManager().getPackageInfo("com.android.vending", 0);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                throw new GooglePlayServicesNotAvailableException(9);
            }
            switch(s4.d.getInstance().isGooglePlayServicesAvailable(context0, 12451000)) {
                case 0: 
                case 2: {
                    a0 = new a();
                    Intent intent0 = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent0.setPackage("com.google.android.gms");
                    break;
                }
                default: {
                    throw new IOException("Google Play services not available");
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            if(!x4.a.getInstance().bindService(context0, intent0, a0, 1)) {
                throw new IOException("Connection failure");
            }
            this.a = a0;
        }
        catch(Throwable throwable1) {
            try {
                throw new IOException(throwable1);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        try {
            e0 = D4.d.zza(a0.getServiceWithTimeout(10000L, TimeUnit.MILLISECONDS));
            goto label_23;
        }
        catch(InterruptedException unused_ex) {
        }
        catch(Throwable throwable2) {
            throw new IOException(throwable2);
        }
        try {
            throw new IOException("Interrupted exception");
        label_23:
            this.b = e0;
            this.c = true;
            if(z) {
                this.d();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public static void b(n4.a a0, long v, Throwable throwable0) {
        if(Math.random() <= 0.0) {
            HashMap hashMap0 = new HashMap();
            String s = "1";
            hashMap0.put("app_context", "1");
            if(a0 != null) {
                if(!a0.isLimitAdTrackingEnabled()) {
                    s = "0";
                }
                hashMap0.put("limit_ad_tracking", s);
                String s1 = a0.getId();
                if(s1 != null) {
                    hashMap0.put("ad_id_size", Integer.toString(s1.length()));
                }
            }
            if(throwable0 != null) {
                hashMap0.put("error", throwable0.getClass().getName());
            }
            hashMap0.put("tag", "AdvertisingIdClient");
            hashMap0.put("time_spent", Long.toString(v));
            new c(hashMap0).start();
        }
    }

    public final n4.a c() {
        n4.a a0;
        s.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        __monitor_enter(this);
        try {
            if(!this.c) {
                Object object0 = this.d;
                __monitor_enter(object0);
                try {
                    if(this.e == null || !this.e.e) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object0);
                    throw throwable1;
                }
                __monitor_exit(object0);
                try {
                    this.a(false);
                }
                catch(Exception exception0) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", exception0);
                }
                if(!this.c) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.");
                }
            }
            s.checkNotNull(this.a);
            s.checkNotNull(this.b);
            try {
                a0 = new n4.a(((D4.c)this.b).zzc(), ((D4.c)this.b).zze(true));
            }
            catch(RemoteException remoteException0) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", remoteException0);
                throw new IOException("Remote exception");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.d();
        return a0;
    }

    public final void d() {
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            d d0 = this.e;
            if(d0 != null) {
                d0.d.countDown();
                try {
                    this.e.join();
                }
                catch(InterruptedException unused_ex) {
                }
            }
            long v = this.g;
            if(v > 0L) {
                this.e = new d(this, v);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public final void finalize() {
        this.zza();
        super.finalize();
    }

    public static n4.a getAdvertisingIdInfo(Context context0) {
        n4.a a0;
        b b0 = new b(context0, -1L, true, false);
        try {
            long v = SystemClock.elapsedRealtime();
            b0.a(false);
            a0 = b0.c();
            b.b(a0, SystemClock.elapsedRealtime() - v, null);
        }
        catch(Throwable throwable0) {
            try {
                b.b(null, -1L, throwable0);
                throw throwable0;
            }
            catch(Throwable throwable1) {
                b0.zza();
                throw throwable1;
            }
        }
        b0.zza();
        return a0;
    }

    public n4.a getInfo() {
        return this.c();
    }

    public static boolean getIsAdIdFakeForDebugLogging(Context context0) {
        boolean z;
        b b0 = new b(context0, -1L, false, false);
        try {
            b0.a(false);
            s.checkNotMainThread("Calling this from your main thread can lead to deadlock");
            __monitor_enter(b0);
            try {
                if(!b0.c) {
                    Object object0 = b0.d;
                    __monitor_enter(object0);
                    try {
                        if(b0.e == null || !b0.e.e) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    catch(Throwable throwable2) {
                        __monitor_exit(object0);
                        throw throwable2;
                    }
                    __monitor_exit(object0);
                    try {
                        b0.a(false);
                    }
                    catch(Exception exception0) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", exception0);
                    }
                    if(!b0.c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                }
                s.checkNotNull(b0.a);
                s.checkNotNull(b0.b);
                try {
                    z = ((D4.c)b0.b).zzd();
                }
                catch(RemoteException remoteException0) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", remoteException0);
                    throw new IOException("Remote exception");
                }
            }
            catch(Throwable throwable1) {
                __monitor_exit(b0);
                throw throwable1;
            }
            __monitor_exit(b0);
            b0.d();
        }
        catch(Throwable throwable0) {
            b0.zza();
            throw throwable0;
        }
        b0.zza();
        return z;
    }

    public static void setShouldSkipGmsCoreVersionCheck(boolean z) {
    }

    public void start() {
        this.a(true);
    }

    public final void zza() {
        s.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        __monitor_enter(this);
        try {
            if(this.f != null && this.a != null) {
                if(this.c) {
                    x4.a.getInstance().unbindService(this.f, this.a);
                }
                this.c = false;
                this.b = null;
                this.a = null;
                goto label_15;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            try {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", throwable0);
                this.c = false;
                this.b = null;
                this.a = null;
                goto label_15;
            }
            catch(Throwable throwable1) {
            }
        }
        __monitor_exit(this);
        throw throwable1;
    label_15:
        __monitor_exit(this);
        return;
    label_17:
        __monitor_exit(this);
    }
}

