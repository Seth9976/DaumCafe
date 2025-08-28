package U1;

import W1.p;
import W1.q;
import X1.b;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.impl.constraints.e;
import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final String a;

    static {
        String s = z.tagWithPrefix("NetworkStateTracker");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"NetworkStateTracker\")");
        l.a = s;
    }

    public static final h NetworkStateTracker(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        return new k(context0, b0);
    }

    public static final String access$getTAG$p() {
        return l.a;
    }

    public static final e getActiveNetworkState(ConnectivityManager connectivityManager0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        NetworkInfo networkInfo0 = connectivityManager0.getActiveNetworkInfo();
        boolean z = false;
        boolean z1 = networkInfo0 != null && networkInfo0.isConnected();
        boolean z2 = l.isActiveNetworkValidated(connectivityManager0);
        boolean z3 = C0.b.isActiveNetworkMetered(connectivityManager0);
        if(networkInfo0 != null && !networkInfo0.isRoaming()) {
            z = true;
        }
        return new e(z1, z2, z3, z);
    }

    public static void getActiveNetworkState$annotations(ConnectivityManager connectivityManager0) {
    }

    public static final boolean isActiveNetworkValidated(ConnectivityManager connectivityManager0) {
        A.checkNotNullParameter(connectivityManager0, "<this>");
        try {
            NetworkCapabilities networkCapabilities0 = p.getNetworkCapabilitiesCompat(connectivityManager0, q.getActiveNetworkCompat(connectivityManager0));
            if(networkCapabilities0 != null) {
                return p.hasCapabilityCompat(networkCapabilities0, 16);
            }
        }
        catch(SecurityException securityException0) {
            z.get().error(l.a, "Unable to validate active network", securityException0);
        }
        return false;
    }
}

