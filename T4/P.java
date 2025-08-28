package t4;

import E4.i;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;
import u4.e;
import u4.g;
import u4.n;
import u4.s;

public final class p implements ServiceConnection, h {
    public final String b;
    public final String c;
    public final ComponentName d;
    public final Context e;
    public final t4.h f;
    public final i g;
    public final q h;
    public IBinder i;
    public boolean j;
    public String k;

    public p(Context context0, Looper looper0, ComponentName componentName0, t4.h h0, q q0) {
        this(context0, looper0, null, null, componentName0, h0, q0);
    }

    public p(Context context0, Looper looper0, String s, String s1, ComponentName componentName0, t4.h h0, q q0) {
        super();
        this.j = false;
        this.k = null;
        this.e = context0;
        this.g = new i(looper0);
        this.f = h0;
        this.h = q0;
        if(s == null || s1 == null) {
            if(componentName0 != null) {
                this.b = s;
                this.c = s1;
                this.d = componentName0;
                return;
            }
        }
        else if(componentName0 == null) {
            componentName0 = null;
            this.b = s;
            this.c = s1;
            this.d = componentName0;
            return;
        }
        throw new AssertionError("Must specify either package or component, but not both");
    }

    public p(Context context0, Looper looper0, String s, String s1, t4.h h0, q q0) {
        this(context0, looper0, s, s1, null, h0, q0);
    }

    public final void a() {
        if(Thread.currentThread() != this.g.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient\'s handler thread.");
        }
    }

    @Override  // com.google.android.gms.common.api.h
    public final void connect(e e0) {
        this.a();
        if(this.isConnected()) {
            try {
                this.disconnect("connect() called when already connected");
            }
            catch(Exception unused_ex) {
            }
        }
        try {
            Intent intent0 = new Intent();
            ComponentName componentName0 = this.d;
            if(componentName0 == null) {
                intent0.setPackage(this.b).setAction(this.c);
            }
            else {
                intent0.setComponent(componentName0);
            }
            boolean z = this.e.bindService(intent0, this, 0x1081);
            this.j = z;
        }
        catch(SecurityException securityException0) {
            this.j = false;
            this.i = null;
            throw securityException0;
        }
        if(!z) {
            this.i = null;
            ConnectionResult connectionResult0 = new ConnectionResult(16);
            this.h.onConnectionFailed(connectionResult0);
        }
    }

    @Override  // com.google.android.gms.common.api.h
    public final void disconnect() {
        this.a();
        try {
            this.e.unbindService(this);
        }
        catch(IllegalArgumentException unused_ex) {
        }
        this.j = false;
        this.i = null;
    }

    @Override  // com.google.android.gms.common.api.h
    public final void disconnect(String s) {
        this.a();
        this.k = s;
        this.disconnect();
    }

    @Override  // com.google.android.gms.common.api.h
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // com.google.android.gms.common.api.h
    public final Feature[] getAvailableFeatures() {
        return new Feature[0];
    }

    public IBinder getBinder() {
        this.a();
        return this.i;
    }

    @Override  // com.google.android.gms.common.api.h
    public final String getEndpointPackageName() {
        String s = this.b;
        if(s != null) {
            return s;
        }
        s.checkNotNull(this.d);
        return this.d.getPackageName();
    }

    @Override  // com.google.android.gms.common.api.h
    public final String getLastDisconnectMessage() {
        return this.k;
    }

    @Override  // com.google.android.gms.common.api.h
    public final int getMinApkVersion() {
        return 0;
    }

    @Override  // com.google.android.gms.common.api.h
    public final void getRemoteService(n n0, Set set0) {
    }

    @Override  // com.google.android.gms.common.api.h
    public final Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override  // com.google.android.gms.common.api.h
    public final Set getScopesForConnectionlessNonSignIn() {
        return Collections.emptySet();
    }

    @Override  // com.google.android.gms.common.api.h
    public final IBinder getServiceBrokerBinder() {
        return null;
    }

    @Override  // com.google.android.gms.common.api.h
    public final Intent getSignInIntent() {
        return new Intent();
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean isConnected() {
        this.a();
        return this.i != null;
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean isConnecting() {
        this.a();
        return this.j;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        F0 f00 = new F0(this, iBinder0);
        this.g.post(f00);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        E0 e00 = new E0(this);
        this.g.post(e00);
    }

    @Override  // com.google.android.gms.common.api.h
    public final void onUserSignOut(g g0) {
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean providesSignIn() {
        return false;
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean requiresAccount() {
        return false;
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean requiresGooglePlayServices() {
        return false;
    }

    @Override  // com.google.android.gms.common.api.h
    public final boolean requiresSignIn() {
        return false;
    }

    public final void zac(String s) {
    }
}

