package y2;

import android.content.Context;

public abstract class b {
    public b() {
        super();
    }

    public abstract void endConnection();

    public abstract f getInstallReferrer();

    public abstract boolean isReady();

    public static a newBuilder(Context context0) {
        return new a(context0);
    }

    public abstract void startConnection(e arg1);
}

