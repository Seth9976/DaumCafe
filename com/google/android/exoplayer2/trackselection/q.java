package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;

public final class q {
    public final Object data;
    public final TrackGroup group;
    public final int reason;
    public final int[] tracks;

    public q(TrackGroup trackGroup0, int[] arr_v) {
        this(trackGroup0, arr_v, 0, null);
    }

    public q(TrackGroup trackGroup0, int[] arr_v, int v, Object object0) {
        super();
        this.group = trackGroup0;
        this.tracks = arr_v;
        this.reason = v;
        this.data = object0;
    }
}

