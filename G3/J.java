package g3;

import android.content.Context;
import p3.a;

public abstract class j {
    public j() {
        super();
    }

    public static j create(Context context0, a a0, a a1) {
        return new d(context0, a0, a1, "cct");
    }

    public static j create(Context context0, a a0, a a1, String s) {
        return new d(context0, a0, a1, s);
    }

    public abstract Context getApplicationContext();

    public abstract String getBackendName();

    public abstract a getMonotonicClock();

    public abstract a getWallClock();
}

