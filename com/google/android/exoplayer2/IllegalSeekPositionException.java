package com.google.android.exoplayer2;

import r3.j0;

public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final j0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(j0 j00, int v, long v1) {
        super();
        this.timeline = j00;
        this.windowIndex = v;
        this.positionMs = v1;
    }
}

