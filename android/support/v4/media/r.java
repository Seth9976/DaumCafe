package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.os.Bundle;

public final class r extends q {
    @Override  // android.support.v4.media.p
    public void subscribe(String s, Bundle bundle0, z z0) {
        if(this.g != null && this.f >= 2) {
            super.subscribe(s, bundle0, z0);
            return;
        }
        MediaBrowser mediaBrowser0 = this.b;
        if(bundle0 == null) {
            mediaBrowser0.subscribe(s, z0.a);
            return;
        }
        mediaBrowser0.subscribe(s, bundle0, z0.a);
    }

    @Override  // android.support.v4.media.p
    public void unsubscribe(String s, z z0) {
        if(this.g != null && this.f >= 2) {
            super.unsubscribe(s, z0);
            return;
        }
        MediaBrowser mediaBrowser0 = this.b;
        if(z0 == null) {
            mediaBrowser0.unsubscribe(s);
            return;
        }
        mediaBrowser0.unsubscribe(s, z0.a);
    }
}

