package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import java.io.IOException;

public final class HlsPlaylistTracker.PlaylistStuckException extends IOException {
    public final Uri url;

    public HlsPlaylistTracker.PlaylistStuckException(Uri uri0) {
        super();
        this.url = uri0;
    }
}

