package android.support.v4.media;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.session.E;
import android.support.v4.os.ResultReceiver;
import android.util.Log;

class MediaBrowserCompat.CustomActionResultReceiver extends ResultReceiver {
    public final String e;
    public final Bundle f;
    public final e g;

    public MediaBrowserCompat.CustomActionResultReceiver(String s, Bundle bundle0, e e0, Handler handler0) {
        super(handler0);
        this.e = s;
        this.f = bundle0;
        this.g = e0;
    }

    @Override  // android.support.v4.os.ResultReceiver
    public final void a(int v, Bundle bundle0) {
        e e0 = this.g;
        if(e0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        String s = this.e;
        Bundle bundle1 = this.f;
        switch(v) {
            case -1: {
                e0.onError(s, bundle1, bundle0);
                return;
            }
            case 0: {
                e0.onResult(s, bundle1, bundle0);
                return;
            }
            default: {
                if(v != 1) {
                    Log.w("MediaBrowserCompat", "Unknown result code: " + v + " (extras=" + bundle1 + ", resultData=" + bundle0 + ")");
                    return;
                }
                e0.onProgressUpdate(s, bundle1, bundle0);
            }
        }
    }
}

