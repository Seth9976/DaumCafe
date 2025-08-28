package U1;

import android.net.ConnectivityManager.NetworkCallback;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.impl.constraints.e;
import androidx.work.z;
import kotlin.jvm.internal.A;

public final class j extends ConnectivityManager.NetworkCallback {
    public final k a;

    public j(k k0) {
        this.a = k0;
        super();
    }

    @Override  // android.net.ConnectivityManager$NetworkCallback
    public void onCapabilitiesChanged(Network network0, NetworkCapabilities networkCapabilities0) {
        A.checkNotNullParameter(network0, "network");
        A.checkNotNullParameter(networkCapabilities0, "capabilities");
        z.get().debug(l.access$getTAG$p(), "Network capabilities changed: " + networkCapabilities0);
        e e0 = l.getActiveNetworkState(k.access$getConnectivityManager$p(this.a));
        this.a.setState(e0);
    }

    @Override  // android.net.ConnectivityManager$NetworkCallback
    public void onLost(Network network0) {
        A.checkNotNullParameter(network0, "network");
        z.get().debug(l.access$getTAG$p(), "Network connection lost");
        e e0 = l.getActiveNetworkState(k.access$getConnectivityManager$p(this.a));
        this.a.setState(e0);
    }
}

