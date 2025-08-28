package t4;

import androidx.fragment.app.O;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public class H extends r {
    public final String b;

    public H(String s) {
        super();
        this.b = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult blockingConnect(long v, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final u clearDefaultAccountAndReconnect() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void connect() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void disconnect() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult getConnectionResult(j j0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean hasConnectedApi(j j0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnected() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnecting() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnectionCallbacksRegistered(p p0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnectionFailedListenerRegistered(q q0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void reconnect() {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void registerConnectionCallbacks(p p0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void registerConnectionFailedListener(q q0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void stopAutoManage(O o0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void unregisterConnectionCallbacks(p p0) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void unregisterConnectionFailedListener(q q0) {
        throw new UnsupportedOperationException(this.b);
    }
}

