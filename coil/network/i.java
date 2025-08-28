package coil.network;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest.Builder;
import coil.util.z;
import kotlin.jvm.internal.A;

public final class i implements f {
    public final ConnectivityManager a;
    public final e b;
    public final h c;

    public i(ConnectivityManager connectivityManager0, e e0) {
        super();
        this.a = connectivityManager0;
        this.b = e0;
        h h0 = new h(this);
        this.c = h0;
        connectivityManager0.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), h0);
    }

    public static final void access$onConnectivityChange(i i0, Network network0, boolean z) {
        boolean z2;
        Network[] arr_network = i0.a.getAllNetworks();
        boolean z1 = false;
        for(int v = 0; v < arr_network.length; ++v) {
            Network network1 = arr_network[v];
            if(A.areEqual(network1, network0)) {
                z2 = z;
            }
            else {
                NetworkCapabilities networkCapabilities0 = i0.a.getNetworkCapabilities(network1);
                z2 = networkCapabilities0 != null && networkCapabilities0.hasCapability(12);
            }
            if(z2) {
                z1 = true;
                break;
            }
        }
        ((z)i0.b).onConnectivityChange(z1);
    }

    @Override  // coil.network.f
    public boolean isOnline() {
        ConnectivityManager connectivityManager0 = this.a;
        Network[] arr_network = connectivityManager0.getAllNetworks();
        for(int v = 0; v < arr_network.length; ++v) {
            NetworkCapabilities networkCapabilities0 = connectivityManager0.getNetworkCapabilities(arr_network[v]);
            if(networkCapabilities0 != null && networkCapabilities0.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override  // coil.network.f
    public void shutdown() {
        this.a.unregisterNetworkCallback(this.c);
    }
}

