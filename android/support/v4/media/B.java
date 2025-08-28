package android.support.v4.media;

import android.media.browse.MediaBrowser.ConnectionCallback;

public final class b extends MediaBrowser.ConnectionCallback {
    public final d a;

    public b(d d0) {
        this.a = d0;
        super();
    }

    @Override  // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnected() {
        d d0 = this.a;
        p p0 = d0.b;
        if(p0 != null) {
            p0.onConnected();
        }
        d0.onConnected();
    }

    @Override  // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnectionFailed() {
        d d0 = this.a;
        p p0 = d0.b;
        if(p0 != null) {
            p0.onConnectionFailed();
        }
        d0.onConnectionFailed();
    }

    @Override  // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnectionSuspended() {
        d d0 = this.a;
        p p0 = d0.b;
        if(p0 != null) {
            p0.onConnectionSuspended();
        }
        d0.onConnectionSuspended();
    }
}

