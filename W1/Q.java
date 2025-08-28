package W1;

import android.net.ConnectivityManager;
import android.net.Network;
import kotlin.jvm.internal.A;

public abstract class q {
    public static final Network getActiveNetworkCompat(ConnectivityManager connectivityManager0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        return connectivityManager0.getActiveNetwork();
    }
}

