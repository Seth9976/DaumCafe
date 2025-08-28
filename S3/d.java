package s3;

import Q3.D;
import r3.j0;

public final class d {
    public final long currentPlaybackPositionMs;
    public final long eventPlaybackPositionMs;
    public final D mediaPeriodId;
    public final long realtimeMs;
    public final j0 timeline;
    public final long totalBufferedDurationMs;
    public final int windowIndex;

    public d(long v, j0 j00, int v1, D d0, long v2, long v3, long v4) {
        super();
        this.realtimeMs = v;
        this.timeline = j00;
        this.windowIndex = v1;
        this.mediaPeriodId = d0;
        this.eventPlaybackPositionMs = v2;
        this.currentPlaybackPositionMs = v3;
        this.totalBufferedDurationMs = v4;
    }
}

