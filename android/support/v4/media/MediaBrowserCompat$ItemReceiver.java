package android.support.v4.media;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.support.v4.media.session.E;
import android.support.v4.os.ResultReceiver;

class MediaBrowserCompat.ItemReceiver extends ResultReceiver {
    public final String e;
    public final g f;

    public MediaBrowserCompat.ItemReceiver(String s, g g0, Handler handler0) {
        super(handler0);
        this.e = s;
        this.f = g0;
    }

    @Override  // android.support.v4.os.ResultReceiver
    public final void a(int v, Bundle bundle0) {
        if(bundle0 != null) {
            bundle0 = E.unparcelWithClassLoader(bundle0);
        }
        String s = this.e;
        g g0 = this.f;
        if(v == 0 && bundle0 != null && bundle0.containsKey("media_item")) {
            Parcelable parcelable0 = bundle0.getParcelable("media_item");
            if(parcelable0 != null && !(parcelable0 instanceof MediaBrowserCompat.MediaItem)) {
                g0.onError(s);
                return;
            }
            g0.onItemLoaded(((MediaBrowserCompat.MediaItem)parcelable0));
            return;
        }
        g0.onError(s);
    }
}

