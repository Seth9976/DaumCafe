package com.google.android.exoplayer2.trackselection;

import S3.p;
import S3.r;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import j4.N;
import j4.Y;
import java.lang.reflect.Array;
import java.util.List;

public class d extends f {
    public static final float DEFAULT_BANDWIDTH_FRACTION = 0.7f;
    public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75f;
    public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
    public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
    public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
    public static final long DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 2000L;
    private final a bandwidthProvider;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final j4.d clock;
    private long lastBufferEvaluationMs;
    private final long maxDurationForQualityDecreaseUs;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private final long minTimeBetweenBufferReevaluationMs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    public d(TrackGroup trackGroup0, int[] arr_v, b b0, long v, long v1, long v2, float f, long v3, j4.d d0) {
        super(trackGroup0, arr_v);
        this.bandwidthProvider = b0;
        this.minDurationForQualityIncreaseUs = v * 1000L;
        this.maxDurationForQualityDecreaseUs = v1 * 1000L;
        this.minDurationToRetainAfterDiscardUs = v2 * 1000L;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f;
        this.minTimeBetweenBufferReevaluationMs = v3;
        this.clock = d0;
        this.playbackSpeed = 1.0f;
        this.reason = 0;
        this.lastBufferEvaluationMs = 0x8000000000000001L;
    }

    public d(TrackGroup trackGroup0, int[] arr_v, h4.d d0) {
        this(trackGroup0, arr_v, d0, 0L, 10000L, 25000L, 25000L, 0.7f, 0.75f, 2000L, j4.d.DEFAULT);
    }

    public d(TrackGroup trackGroup0, int[] arr_v, h4.d d0, long v, long v1, long v2, long v3, float f, float f1, long v4, j4.d d1) {
        this(trackGroup0, arr_v, new b(d0, f, v), v1, v2, v3, f1, v4, d1);
    }

    public final int a(long v) {
        long v1 = ((b)this.bandwidthProvider).getAllocatedBandwidth();
        int v3 = 0;
        for(int v2 = 0; v2 < this.length; ++v2) {
            if(v == 0x8000000000000000L || !this.isBlacklisted(v2, v)) {
                Format format0 = this.getFormat(v2);
                if(this.canSelectFormat(format0, format0.bitrate, this.playbackSpeed, v1)) {
                    return v2;
                }
                v3 = v2;
            }
        }
        return v3;
    }

    public static long[][][] access$000(long[][] arr2_v) {
        double[][] arr2_f = new double[arr2_v.length][];
        for(int v = 0; v < arr2_v.length; ++v) {
            arr2_f[v] = new double[arr2_v[v].length];
            for(int v1 = 0; true; ++v1) {
                long[] arr_v = arr2_v[v];
                if(v1 >= arr_v.length) {
                    break;
                }
                double[] arr_f = arr2_f[v];
                long v2 = arr_v[v1];
                arr_f[v1] = v2 == -1L ? 0.0 : Math.log(v2);
            }
        }
        double[][] arr2_f1 = new double[arr2_v.length][];
        for(int v3 = 0; v3 < arr2_v.length; ++v3) {
            int v4 = arr2_f[v3].length - 1;
            arr2_f1[v3] = new double[v4];
            if(v4 != 0) {
                double[] arr_f1 = arr2_f[v3];
                double f = arr_f1[arr_f1.length - 1] - arr_f1[0];
                for(int v5 = 0; true; ++v5) {
                    double[] arr_f2 = arr2_f[v3];
                    if(v5 >= arr_f2.length - 1) {
                        break;
                    }
                    arr2_f1[v3][v5] = f == 0.0 ? 1.0 : ((arr_f2[v5] + arr_f2[v5 + 1]) * 0.5 - arr_f2[0]) / f;
                }
            }
        }
        int v7 = 0;
        for(int v6 = 0; v6 < arr2_v.length; ++v6) {
            v7 += arr2_f1[v6].length;
        }
        int[] arr_v1 = new int[3];
        arr_v1[2] = 2;
        arr_v1[1] = v7 + 3;
        arr_v1[0] = arr2_v.length;
        long[][][] arr3_v = (long[][][])Array.newInstance(Long.TYPE, arr_v1);
        int[] arr_v2 = new int[arr2_v.length];
        d.b(arr3_v, 1, arr2_v, arr_v2);
        for(int v8 = 2; v8 < v7 + 2; ++v8) {
            double f1 = 1.797693E+308;
            int v10 = 0;
            for(int v9 = 0; v9 < arr2_v.length; ++v9) {
                int v11 = arr_v2[v9];
                if(v11 + 1 != arr2_f[v9].length) {
                    double f2 = arr2_f1[v9][v11];
                    if(f2 < f1) {
                        v10 = v9;
                        f1 = f2;
                    }
                }
            }
            ++arr_v2[v10];
            d.b(arr3_v, v8, arr2_v, arr_v2);
        }
        for(int v12 = 0; v12 < arr3_v.length; ++v12) {
            long[][] arr2_v1 = arr3_v[v12];
            long[] arr_v3 = arr2_v1[v7 + 2];
            long[] arr_v4 = arr2_v1[v7 + 1];
            arr_v3[0] = arr_v4[0] * 2L;
            arr_v3[1] = arr_v4[1] * 2L;
        }
        return arr3_v;
    }

    public static void b(long[][][] arr3_v, int v, long[][] arr2_v, int[] arr_v) {
        long v1 = 0L;
        for(int v2 = 0; v2 < arr3_v.length; ++v2) {
            long[] arr_v1 = arr3_v[v2][v];
            long v3 = arr2_v[v2][arr_v[v2]];
            arr_v1[1] = v3;
            v1 += v3;
        }
        for(int v4 = 0; v4 < arr3_v.length; ++v4) {
            arr3_v[v4][v][0] = v1;
        }
    }

    public boolean canSelectFormat(Format format0, int v, float f, long v1) {
        return ((long)Math.round(((float)v) * f)) <= v1;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void enable() {
        this.lastBufferEvaluationMs = 0x8000000000000001L;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int evaluateQueueSize(long v, List list0) {
        long v1 = ((N)this.clock).elapsedRealtime();
        if(!this.shouldEvaluateQueueSize(v1)) {
            return list0.size();
        }
        this.lastBufferEvaluationMs = v1;
        if(list0.isEmpty()) {
            return 0;
        }
        int v3 = list0.size();
        long v4 = this.getMinDurationToRetainAfterDiscardUs();
        if(Y.getPlayoutDurationForMediaDuration(((p)list0.get(v3 - 1)).startTimeUs - v, this.playbackSpeed) < v4) {
            return v3;
        }
        Format format0 = this.getFormat(this.a(v1));
        for(int v2 = 0; v2 < v3; ++v2) {
            p p0 = (p)list0.get(v2);
            if(Y.getPlayoutDurationForMediaDuration(p0.startTimeUs - v, this.playbackSpeed) >= v4 && p0.trackFormat.bitrate < format0.bitrate && (p0.trackFormat.height != -1 && p0.trackFormat.height < 720 && (p0.trackFormat.width != -1 && p0.trackFormat.width < 0x500 && p0.trackFormat.height < format0.height))) {
                return v2;
            }
        }
        return v3;
    }

    public void experimental_setBandwidthAllocationCheckpoints(long[][] arr2_v) {
        ((b)this.bandwidthProvider).getClass();
        j4.a.checkArgument(arr2_v.length >= 2);
        ((b)this.bandwidthProvider).d = arr2_v;
    }

    public long getMinDurationToRetainAfterDiscardUs() {
        return this.minDurationToRetainAfterDiscardUs;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public Object getSelectionData() {
        return null;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectionReason() {
        return this.reason;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void onPlaybackSpeed(float f) {
        this.playbackSpeed = f;
    }

    public boolean shouldEvaluateQueueSize(long v) {
        return this.lastBufferEvaluationMs == 0x8000000000000001L || v - this.lastBufferEvaluationMs >= this.minTimeBetweenBufferReevaluationMs;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void updateSelectedTrack(long v, long v1, long v2, List list0, r[] arr_r) {
        long v3 = ((N)this.clock).elapsedRealtime();
        if(this.reason == 0) {
            this.reason = 1;
            this.selectedIndex = this.a(v3);
            return;
        }
        int v4 = this.selectedIndex;
        int v5 = this.a(v3);
        this.selectedIndex = v5;
        if(v5 == v4) {
            return;
        }
        if(!this.isBlacklisted(v4, v3)) {
            Format format0 = this.getFormat(v4);
            int v6 = this.getFormat(this.selectedIndex).bitrate;
            int v7 = format0.bitrate;
            if(v6 > v7 && v1 < (v2 == 0x8000000000000001L || v2 > this.minDurationForQualityIncreaseUs ? this.minDurationForQualityIncreaseUs : ((long)(((float)v2) * this.bufferedFractionToLiveEdgeForQualityIncrease)))) {
                this.selectedIndex = v4;
            }
            else if(v6 < v7 && v1 >= this.maxDurationForQualityDecreaseUs) {
                this.selectedIndex = v4;
            }
        }
        if(this.selectedIndex != v4) {
            this.reason = 3;
        }
    }
}

