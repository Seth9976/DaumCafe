package coil.network;

import android.net.ConnectivityManager.NetworkCallback;
import android.net.Network;

public final class h extends ConnectivityManager.NetworkCallback {
    public final i a;

    public h(i i0) {
        this.a = i0;
        super();
    }

    @Override  // android.net.ConnectivityManager$NetworkCallback
    public void onAvailable(Network network0) {
        i.access$onConnectivityChange(this.a, network0, true);
    }

    @Override  // android.net.ConnectivityManager$NetworkCallback
    public void onLost(Network network0) {
        i.access$onConnectivityChange(this.a, network0, false);
    }
}

