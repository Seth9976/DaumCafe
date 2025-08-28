package com.google.android.exoplayer2.source.hls;

import S3.d;
import android.net.Uri;

public final class e {
    public d chunk;
    public boolean endOfStream;
    public Uri playlistUrl;

    public e() {
        super();
        this.clear();
    }

    public void clear() {
        this.chunk = null;
        this.endOfStream = false;
        this.playlistUrl = null;
    }
}

