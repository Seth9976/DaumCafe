package W1;

import android.net.ConnectivityManager.NetworkCallback;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.A;

public abstract class p {
    public static final NetworkCapabilities getNetworkCapabilitiesCompat(ConnectivityManager connectivityManager0, Network network0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        return connectivityManager0.getNetworkCapabilities(network0);
    }

    public static final boolean hasCapabilityCompat(NetworkCapabilities networkCapabilities0, int v) {
        A.checkNotNullParameter(networkCapabilities0, "<this>");
        return networkCapabilities0.hasCapability(v);
    }

    public static final void unregisterNetworkCallbackCompat(ConnectivityManager connectivityManager0, ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        A.checkNotNullParameter(connectivityManager$NetworkCallback0, "networkCallback");
        connectivityManager0.unregisterNetworkCallback(connectivityManager$NetworkCallback0);
    }
}

