package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import java.io.IOException;

public final class HlsPlaylistTracker.PlaylistResetException extends IOException {
    public final Uri url;

    public HlsPlaylistTracker.PlaylistResetException(Uri uri0) {
        super();
        this.url = uri0;
    }
}

