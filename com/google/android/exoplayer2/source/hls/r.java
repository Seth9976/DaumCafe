package com.google.android.exoplayer2.source.hls;

import Q3.i0;
import Q3.j0;
import android.net.Uri;

public interface r extends i0 {
    @Override  // Q3.i0
    void onContinueLoadingRequested(j0 arg1);

    void onPlaylistRefreshRequired(Uri arg1);

    void onPrepared();
}

