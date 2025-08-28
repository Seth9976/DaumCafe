package y4;

import android.content.Context;
import android.util.Log;
import u4.s;

public final class h {
    public h() {
        super();
    }

    public static boolean addDynamiteErrorToDropBox(Context context0, Throwable throwable0) {
        try {
            s.checkNotNull(context0);
            s.checkNotNull(throwable0);
        }
        catch(Exception exception0) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", exception0);
        }
        return false;
    }
}

