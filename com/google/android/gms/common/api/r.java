package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.O;
import com.google.android.gms.common.ConnectionResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import t4.W0;
import t4.e;
import t4.n;
import t4.v;

public abstract class r {
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;
    public static final Set a;

    static {
        r.a = Collections.newSetFromMap(new WeakHashMap());
    }

    public r() {
        super();
    }

    public abstract ConnectionResult blockingConnect();

    public abstract ConnectionResult blockingConnect(long arg1, TimeUnit arg2);

    public abstract u clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int v) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    public static void dumpAll(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        Set set0 = r.a;
        __monitor_enter(set0);
        try {
            int v = 0;
            for(Object object0: set0) {
                printWriter0.append(s).append("GoogleApiClient#").println(v);
                ((r)object0).dump(s + "  ", fileDescriptor0, printWriter0, arr_s);
                ++v;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(set0);
            throw throwable0;
        }
        __monitor_exit(set0);
    }

    public e enqueue(e e0) {
        throw new UnsupportedOperationException();
    }

    public e execute(e e0) {
        throw new UnsupportedOperationException();
    }

    public static Set getAllClients() {
        __monitor_enter(r.a);
        __monitor_exit(r.a);
        return r.a;
    }

    public h getClient(c c0) {
        throw new UnsupportedOperationException();
    }

    public abstract ConnectionResult getConnectionResult(j arg1);

    public Context getContext() {
        throw new UnsupportedOperationException();
    }

    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }

    public boolean hasApi(j j0) {
        throw new UnsupportedOperationException();
    }

    public abstract boolean hasConnectedApi(j arg1);

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract boolean isConnectionCallbacksRegistered(p arg1);

    public abstract boolean isConnectionFailedListenerRegistered(q arg1);

    public boolean maybeSignIn(v v0) {
        throw new UnsupportedOperationException();
    }

    public void maybeSignOut() {
        throw new UnsupportedOperationException();
    }

    public abstract void reconnect();

    public abstract void registerConnectionCallbacks(p arg1);

    public abstract void registerConnectionFailedListener(q arg1);

    public n registerListener(Object object0) {
        throw new UnsupportedOperationException();
    }

    public abstract void stopAutoManage(O arg1);

    public abstract void unregisterConnectionCallbacks(p arg1);

    public abstract void unregisterConnectionFailedListener(q arg1);

    public void zao(W0 w00) {
        throw new UnsupportedOperationException();
    }

    public void zap(W0 w00) {
        throw new UnsupportedOperationException();
    }
}

