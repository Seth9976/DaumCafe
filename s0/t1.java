package s0;

import android.app.RemoteInput.Builder;
import android.app.RemoteInput;
import android.content.Intent;
import java.util.Map;
import java.util.Set;

public abstract class t1 {
    public static void a(x1 x10, Intent intent0, Map map0) {
        RemoteInput.addDataResultToIntent(s1.fromCompat(x10), intent0, map0);
    }

    public static Set b(Object object0) {
        return ((RemoteInput)object0).getAllowedDataTypes();
    }

    public static Map c(Intent intent0, String s) {
        return RemoteInput.getDataResultsFromIntent(intent0, s);
    }

    public static RemoteInput.Builder d(RemoteInput.Builder remoteInput$Builder0, String s, boolean z) {
        return remoteInput$Builder0.setAllowDataType(s, z);
    }
}

