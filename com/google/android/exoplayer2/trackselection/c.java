package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import h4.d;
import java.util.ArrayList;

public class c implements r {
    private final float bandwidthFraction;
    private final d bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final j4.d clock;
    private final int maxDurationForQualityDecreaseMs;
    private final int minDurationForQualityIncreaseMs;
    private final int minDurationToRetainAfterDiscardMs;
    private final long minTimeBetweenBufferReevaluationMs;

    public c() {
        this(10000, 25000, 25000, 0.7f, 0.75f, 2000L, j4.d.DEFAULT);
    }

    public c(int v, int v1, int v2, float f) {
        this(v, v1, v2, f, 0.75f, 2000L, j4.d.DEFAULT);
    }

    public c(int v, int v1, int v2, float f, float f1, long v3, j4.d d0) {
        this(null, v, v1, v2, f, f1, v3, d0);
    }

    @Deprecated
    public c(d d0) {
        this(d0, 10000, 25000, 25000, 0.7f, 0.75f, 2000L, j4.d.DEFAULT);
    }

    @Deprecated
    public c(d d0, int v, int v1, int v2, float f) {
        this(d0, v, v1, v2, f, 0.75f, 2000L, j4.d.DEFAULT);
    }

    @Deprecated
    public c(d d0, int v, int v1, int v2, float f, float f1, long v3, j4.d d1) {
        super();
        this.bandwidthMeter = d0;
        this.minDurationForQualityIncreaseMs = v;
        this.maxDurationForQualityDecreaseMs = v1;
        this.minDurationToRetainAfterDiscardMs = v2;
        this.bandwidthFraction = f;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f1;
        this.minTimeBetweenBufferReevaluationMs = v3;
        this.clock = d1;
    }

    public com.google.android.exoplayer2.trackselection.d createAdaptiveTrackSelection(TrackGroup trackGroup0, d d0, int[] arr_v, int v) {
        return new com.google.android.exoplayer2.trackselection.d(trackGroup0, arr_v, new b(d0, this.bandwidthFraction, ((long)v)), ((long)this.minDurationForQualityIncreaseMs), ((long)this.maxDurationForQualityDecreaseMs), ((long)this.minDurationToRetainAfterDiscardMs), this.bufferedFractionToLiveEdgeForQualityIncrease, this.minTimeBetweenBufferReevaluationMs, this.clock);
    }

    @Override  // com.google.android.exoplayer2.trackselection.r
    public final s[] createTrackSelections(q[] arr_q, d d0) {
        d d1 = this.bandwidthMeter;
        if(d1 != null) {
            d0 = d1;
        }
        s[] arr_s = new s[arr_q.length];
        int v2 = 0;
        for(int v1 = 0; v1 < arr_q.length; ++v1) {
            q q0 = arr_q[v1];
            if(q0 != null) {
                int[] arr_v = q0.tracks;
                if(arr_v.length == 1) {
                    arr_s[v1] = new n(q0.group, arr_v[0], q0.reason, q0.data);
                    int v3 = q0.group.getFormat(q0.tracks[0]).bitrate;
                    if(v3 != -1) {
                        v2 += v3;
                    }
                }
            }
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v4 = 0; v4 < arr_q.length; ++v4) {
            q q1 = arr_q[v4];
            if(q1 != null) {
                int[] arr_v1 = q1.tracks;
                if(arr_v1.length > 1) {
                    com.google.android.exoplayer2.trackselection.d d2 = this.createAdaptiveTrackSelection(q1.group, d0, arr_v1, v2);
                    arrayList0.add(d2);
                    arr_s[v4] = d2;
                }
            }
        }
        if(arrayList0.size() > 1) {
            long[][] arr2_v = new long[arrayList0.size()][];
            for(int v5 = 0; v5 < arrayList0.size(); ++v5) {
                com.google.android.exoplayer2.trackselection.d d3 = (com.google.android.exoplayer2.trackselection.d)arrayList0.get(v5);
                arr2_v[v5] = new long[d3.length()];
                for(int v6 = 0; v6 < d3.length(); ++v6) {
                    arr2_v[v5][v6] = (long)d3.getFormat(d3.length() - v6 - 1).bitrate;
                }
            }
            long[][][] arr3_v = com.google.android.exoplayer2.trackselection.d.access$000(arr2_v);
            for(int v = 0; v < arrayList0.size(); ++v) {
                ((com.google.android.exoplayer2.trackselection.d)arrayList0.get(v)).experimental_setBandwidthAllocationCheckpoints(arr3_v[v]);
            }
        }
        return arr_s;
    }
}

