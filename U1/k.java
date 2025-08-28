package U1;

import W1.p;
import W1.r;
import X1.b;
import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.impl.constraints.e;
import androidx.work.z;
import kotlin.jvm.internal.A;

public final class k extends h {
    public final ConnectivityManager f;
    public final j g;

    public k(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        super(context0, b0);
        Object object0 = this.b.getSystemService("connectivity");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f = (ConnectivityManager)object0;
        this.g = new j(this);
    }

    public static final ConnectivityManager access$getConnectivityManager$p(k k0) {
        return k0.f;
    }

    public e readSystemState() {
        return l.getActiveNetworkState(this.f);
    }

    @Override  // U1.h
    public Object readSystemState() {
        return this.readSystemState();
    }

    @Override  // U1.h
    public void startTracking() {
        try {
            z.get().debug(l.access$getTAG$p(), "Registering network callback");
            r.registerDefaultNetworkCallbackCompat(this.f, this.g);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            z.get().error(l.access$getTAG$p(), "Received exception while registering network callback", illegalArgumentException0);
        }
        catch(SecurityException securityException0) {
            z.get().error(l.access$getTAG$p(), "Received exception while registering network callback", securityException0);
        }
    }

    @Override  // U1.h
    public void stopTracking() {
        try {
            z.get().debug(l.access$getTAG$p(), "Unregistering network callback");
            p.unregisterNetworkCallbackCompat(this.f, this.g);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            z.get().error(l.access$getTAG$p(), "Received exception while unregistering network callback", illegalArgumentException0);
        }
        catch(SecurityException securityException0) {
            z.get().error(l.access$getTAG$p(), "Received exception while unregistering network callback", securityException0);
        }
    }
}

