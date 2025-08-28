package t4;

import E4.i;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.util.concurrent.atomic.AtomicReference;
import s4.c;

public abstract class k1 extends LifecycleCallback implements DialogInterface.OnCancelListener {
    public volatile boolean c;
    public final AtomicReference d;
    public final i e;
    public final c f;

    public k1(k k0, c c0) {
        super(k0);
        this.d = new AtomicReference(null);
        this.e = new i(Looper.getMainLooper());
        this.f = c0;
    }

    public abstract void b(ConnectionResult arg1, int arg2);

    public abstract void c();

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int v, int v1, Intent intent0) {
        int v2 = 13;
        AtomicReference atomicReference0 = this.d;
        h1 h10 = (h1)atomicReference0.get();
    alab1:
        switch(v) {
            case 1: {
                switch(v1) {
                    case -1: {
                        atomicReference0.set(null);
                        this.c();
                        return;
                    }
                    case 0: {
                        if(h10 == null) {
                            return;
                        }
                        if(intent0 != null) {
                            v2 = intent0.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                        }
                        ConnectionResult connectionResult0 = new ConnectionResult(v2, null, h10.b.toString());
                        atomicReference0.set(null);
                        this.b(connectionResult0, h10.a);
                        return;
                    }
                    default: {
                        break alab1;
                    }
                }
            }
            case 2: {
                Activity activity0 = this.getActivity();
                int v3 = this.f.isGooglePlayServicesAvailable(activity0);
                if(v3 == 0) {
                    atomicReference0.set(null);
                    this.c();
                    return;
                }
                if(h10 == null) {
                    return;
                }
                if(h10.b.getErrorCode() == 18 && v3 == 18) {
                    return;
                }
            }
        }
        if(h10 != null) {
            atomicReference0.set(null);
            this.b(h10.b, h10.a);
        }
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        ConnectionResult connectionResult0 = new ConnectionResult(13, null);
        h1 h10 = (h1)this.d.get();
        this.d.set(null);
        this.b(connectionResult0, (h10 == null ? -1 : h10.a));
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(bundle0 != null) {
            h1 h10 = bundle0.getBoolean("resolving_error", false) ? new h1(new ConnectionResult(bundle0.getInt("failed_status"), ((PendingIntent)bundle0.getParcelable("failed_resolution"))), bundle0.getInt("failed_client_id", -1)) : null;
            this.d.set(h10);
        }
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        h1 h10 = (h1)this.d.get();
        if(h10 == null) {
            return;
        }
        bundle0.putBoolean("resolving_error", true);
        bundle0.putInt("failed_client_id", h10.a);
        bundle0.putInt("failed_status", h10.b.getErrorCode());
        bundle0.putParcelable("failed_resolution", h10.b.getResolution());
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.c = true;
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.c = false;
    }

    public final void zah(ConnectionResult connectionResult0, int v) {
        h1 h10 = new h1(connectionResult0, v);
        AtomicReference atomicReference0 = this.d;
        do {
            if(atomicReference0.compareAndSet(null, h10)) {
                j1 j10 = new j1(this, h10);
                this.e.post(j10);
                return;
            }
        }
        while(atomicReference0.get() == null);
    }
}

