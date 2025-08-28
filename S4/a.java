package s4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u4.s;

public final class a implements ServiceConnection {
    public boolean b;
    public final LinkedBlockingQueue c;

    public a() {
        super();
        this.b = false;
        this.c = new LinkedBlockingQueue();
    }

    public IBinder getService() {
        s.checkNotMainThread("BlockingServiceConnection.getService() called on main thread");
        if(this.b) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.b = true;
        return (IBinder)this.c.take();
    }

    public IBinder getServiceWithTimeout(long v, TimeUnit timeUnit0) {
        s.checkNotMainThread("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if(this.b) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.b = true;
        IBinder iBinder0 = (IBinder)this.c.poll(v, timeUnit0);
        if(iBinder0 == null) {
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        return iBinder0;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        this.c.add(iBinder0);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
    }
}

