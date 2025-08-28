package coil.network;

import android.content.Context;
import android.net.ConnectivityManager;
import coil.util.d;
import coil.util.m;
import coil.util.w;
import u0.h;

public abstract class g {
    public static final f NetworkObserver(Context context0, e e0, w w0) {
        ConnectivityManager connectivityManager0 = (ConnectivityManager)h.getSystemService(context0, ConnectivityManager.class);
        if(connectivityManager0 != null && d.isPermissionGranted(context0, "android.permission.ACCESS_NETWORK_STATE")) {
            try {
                return new i(connectivityManager0, e0);
            }
            catch(Exception exception0) {
                if(w0 != null) {
                    m.log(w0, "NetworkObserver", new RuntimeException("Failed to register network observer.", exception0));
                }
                return new coil.network.d();
            }
        }
        if(w0 != null && w0.a() <= 5) {
            w0.b();
        }
        return new coil.network.d();
    }
}

