package W1;

import android.net.ConnectivityManager.NetworkCallback;
import android.net.ConnectivityManager;
import kotlin.jvm.internal.A;

public abstract class r {
    public static final void registerDefaultNetworkCallbackCompat(ConnectivityManager connectivityManager0, ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        A.checkNotNullParameter(connectivityManager$NetworkCallback0, "networkCallback");
        connectivityManager0.registerDefaultNetworkCallback(connectivityManager$NetworkCallback0);
    }
}

