package s0;

import android.os.Bundle;
import android.os.IBinder;

public abstract class w {
    public static IBinder getBinder(Bundle bundle0, String s) {
        return bundle0.getBinder(s);
    }

    public static void putBinder(Bundle bundle0, String s, IBinder iBinder0) {
        bundle0.putBinder(s, iBinder0);
    }
}

