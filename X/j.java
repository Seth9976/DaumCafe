package x;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import g.b;

public final class j extends b {
    public final Handler a;
    public final c b;

    public j(c c0) {
        this.b = c0;
        super();
        this.a = new Handler(Looper.getMainLooper());
    }

    @Override  // g.b
    public void extraCallback(String s, Bundle bundle0) {
        if(this.b == null) {
            return;
        }
        f f0 = new f(this, s, bundle0);
        this.a.post(f0);
    }

    @Override  // g.b
    public Bundle extraCallbackWithResult(String s, Bundle bundle0) {
        return null;
    }

    @Override  // g.b
    public void onMessageChannelReady(Bundle bundle0) {
        if(this.b == null) {
            return;
        }
        g g0 = new g(this, bundle0);
        this.a.post(g0);
    }

    @Override  // g.b
    public void onNavigationEvent(int v, Bundle bundle0) {
        if(this.b == null) {
            return;
        }
        e e0 = new e(this, v, bundle0);
        this.a.post(e0);
    }

    @Override  // g.b
    public void onPostMessage(String s, Bundle bundle0) {
        if(this.b == null) {
            return;
        }
        h h0 = new h(this, s, bundle0);
        this.a.post(h0);
    }

    @Override  // g.b
    public void onRelationshipValidationResult(int v, Uri uri0, boolean z, Bundle bundle0) {
        if(this.b == null) {
            return;
        }
        i i0 = new i(this, v, uri0, z, bundle0);
        this.a.post(i0);
    }
}

