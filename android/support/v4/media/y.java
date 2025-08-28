package android.support.v4.media;

import android.os.Bundle;
import android.support.v4.media.session.E;
import java.util.List;

public final class y extends x {
    public final z b;

    public y(z z0) {
        this.b = z0;
        super(z0);
    }

    @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onChildrenLoaded(String s, List list0, Bundle bundle0) {
        E.ensureClassLoader(bundle0);
        List list1 = MediaBrowserCompat.MediaItem.fromMediaItemList(list0);
        this.b.onChildrenLoaded(s, list1, bundle0);
    }

    @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onError(String s, Bundle bundle0) {
        E.ensureClassLoader(bundle0);
        this.b.onError(s, bundle0);
    }
}

