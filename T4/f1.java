package t4;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.r;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import s4.c;
import u4.s;

public final class f1 extends k1 {
    public final SparseArray g;

    public f1(k k0) {
        super(k0, c.getInstance());
        this.g = new SparseArray();
        k0.addCallback("AutoManageHelper", this);
    }

    @Override  // t4.k1
    public final void b(ConnectionResult connectionResult0, int v) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if(v < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        e1 e10 = (e1)this.g.get(v);
        if(e10 != null) {
            this.zae(v);
            q q0 = e10.zac;
            if(q0 != null) {
                q0.onConnectionFailed(connectionResult0);
            }
        }
    }

    @Override  // t4.k1
    public final void c() {
        for(int v = 0; v < this.g.size(); ++v) {
            e1 e10 = this.d(v);
            if(e10 != null) {
                e10.zab.connect();
            }
        }
    }

    public final e1 d(int v) {
        return this.g.size() > v ? ((e1)this.g.get(this.g.keyAt(v))) : null;
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        for(int v = 0; v < this.g.size(); ++v) {
            e1 e10 = this.d(v);
            if(e10 != null) {
                printWriter0.append(s).append("GoogleApiClient #").print(e10.zaa);
                printWriter0.println(":");
                e10.zab.dump(s + "  ", fileDescriptor0, printWriter0, arr_s);
            }
        }
    }

    @Override  // t4.k1
    public final void onStart() {
        super.onStart();
        Log.d("AutoManageHelper", "onStart " + this.c + " " + this.g);
        if(this.d.get() == null) {
            for(int v = 0; v < this.g.size(); ++v) {
                e1 e10 = this.d(v);
                if(e10 != null) {
                    e10.zab.connect();
                }
            }
        }
    }

    @Override  // t4.k1
    public final void onStop() {
        super.onStop();
        for(int v = 0; v < this.g.size(); ++v) {
            e1 e10 = this.d(v);
            if(e10 != null) {
                e10.zab.disconnect();
            }
        }
    }

    public static f1 zaa(j j0) {
        k k0 = LifecycleCallback.a(j0);
        f1 f10 = (f1)k0.getCallbackOrNull("AutoManageHelper", f1.class);
        return f10 == null ? new f1(k0) : f10;
    }

    public final void zad(int v, r r0, q q0) {
        s.checkNotNull(r0, "GoogleApiClient instance cannot be null");
        s.checkState(this.g.indexOfKey(v) < 0, "Already managing a GoogleApiClient with id " + v);
        h1 h10 = (h1)this.d.get();
        Log.d("AutoManageHelper", "starting AutoManage for client " + v + " " + this.c + " " + h10);
        e1 e10 = new e1(this, v, r0, q0);
        r0.registerConnectionFailedListener(e10);
        this.g.put(v, e10);
        if(this.c && h10 == null) {
            Log.d("AutoManageHelper", "connecting " + r0.toString());
            r0.connect();
        }
    }

    public final void zae(int v) {
        e1 e10 = (e1)this.g.get(v);
        this.g.remove(v);
        if(e10 != null) {
            e10.zab.unregisterConnectionFailedListener(e10);
            e10.zab.disconnect();
        }
    }
}

