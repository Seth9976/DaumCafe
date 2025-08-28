package s4;

import E4.i;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

public final class l extends i {
    public final Context a;
    public final c b;

    public l(c c0, Context context0) {
        this.b = c0;
        super((Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()));
        this.a = context0.getApplicationContext();
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        int v = message0.what;
        if(v != 1) {
            Log.w("GoogleApiAvailability", "Don\'t know how to handle this message: " + v);
            return;
        }
        c c0 = this.b;
        Context context0 = this.a;
        int v1 = c0.isGooglePlayServicesAvailable(context0);
        if(c0.isUserResolvableError(v1)) {
            c0.showErrorNotification(context0, v1);
        }
    }
}

