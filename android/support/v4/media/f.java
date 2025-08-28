package android.support.v4.media;

import android.media.browse.MediaBrowser.ItemCallback;
import android.media.browse.MediaBrowser.MediaItem;

public final class f extends MediaBrowser.ItemCallback {
    public final g a;

    public f(g g0) {
        this.a = g0;
        super();
    }

    @Override  // android.media.browse.MediaBrowser$ItemCallback
    public void onError(String s) {
        this.a.onError(s);
    }

    @Override  // android.media.browse.MediaBrowser$ItemCallback
    public void onItemLoaded(MediaBrowser.MediaItem mediaBrowser$MediaItem0) {
        MediaBrowserCompat.MediaItem mediaBrowserCompat$MediaItem0 = MediaBrowserCompat.MediaItem.fromMediaItem(mediaBrowser$MediaItem0);
        this.a.onItemLoaded(mediaBrowserCompat$MediaItem0);
    }
}

