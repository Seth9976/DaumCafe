package f3;

import android.annotation.SuppressLint;
import c3.g;
import com.google.android.datatransport.Priority;
import j3.a;

public abstract class x {
    @SuppressLint({"DiscouragedApi"})
    public static void sendBlocking(g g0, Priority priority0) {
        if(g0 instanceof G) {
            E e0 = ((G)g0).a.withPriority(priority0);
            I.getInstance().getUploader().logAndUpdateState(e0, 1);
            return;
        }
        a.w("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", g0);
    }
}

