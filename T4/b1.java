package t4;

import N4.k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

public final class b1 extends y0 {
    public final z a;
    public final k b;
    public final w c;

    public b1(int v, z z0, k k0, w w0) {
        super(v);
        this.b = k0;
        this.a = z0;
        this.c = w0;
        if(v == 2 && z0.shouldAutoResolveMissingFeatures()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override  // t4.y0
    public final boolean zaa(q0 q00) {
        return this.a.shouldAutoResolveMissingFeatures();
    }

    @Override  // t4.y0
    public final Feature[] zab(q0 q00) {
        return this.a.zab();
    }

    @Override  // t4.d1
    public final void zad(Status status0) {
        Exception exception0 = ((a)this.c).getException(status0);
        this.b.trySetException(exception0);
    }

    @Override  // t4.d1
    public final void zae(Exception exception0) {
        this.b.trySetException(exception0);
    }

    @Override  // t4.d1
    public final void zaf(q0 q00) {
        k k0;
        try {
            k0 = this.b;
            this.a.a(q00.zaf(), k0);
        }
        catch(DeadObjectException deadObjectException0) {
            throw deadObjectException0;
        }
        catch(RemoteException remoteException0) {
            this.zad(d1.a(remoteException0));
        }
        catch(RuntimeException runtimeException0) {
            k0.trySetException(runtimeException0);
        }
    }

    @Override  // t4.d1
    public final void zag(E e0, boolean z) {
        e0.b.put(this.b, Boolean.valueOf(z));
        D d0 = new D(e0, this.b);
        this.b.getTask().addOnCompleteListener(d0);
    }
}

