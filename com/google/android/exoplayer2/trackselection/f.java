package com.google.android.exoplayer2.trackselection;

import S3.r;
import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import j4.Y;
import j4.a;
import java.util.Arrays;
import java.util.List;

public abstract class f implements s {
    private final long[] blacklistUntilTimes;
    private final Format[] formats;
    protected final TrackGroup group;
    private int hashCode;
    protected final int length;
    protected final int[] tracks;

    public f(TrackGroup trackGroup0, int[] arr_v) {
        super();
        int v2;
        a.checkState(arr_v.length > 0);
        this.group = (TrackGroup)a.checkNotNull(trackGroup0);
        this.length = arr_v.length;
        this.formats = new Format[arr_v.length];
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            this.formats[v1] = trackGroup0.getFormat(arr_v[v1]);
        }
        e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrays.sort(this.formats, e0);
        this.tracks = new int[this.length];
        for(int v = 0; true; ++v) {
            v2 = this.length;
            if(v >= v2) {
                break;
            }
            this.tracks[v] = trackGroup0.indexOf(this.formats[v]);
        }
        this.blacklistUntilTimes = new long[v2];
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final boolean blacklist(int v, long v1) {
        long v2 = SystemClock.elapsedRealtime();
        boolean z = this.isBlacklisted(v, v2);
        for(int v3 = 0; v3 < this.length && !z; ++v3) {
            z = v3 != v && !this.isBlacklisted(v3, v2);
        }
        if(!z) {
            return false;
        }
        this.blacklistUntilTimes[v] = Math.max(this.blacklistUntilTimes[v], Y.addWithOverflowDefault(v2, v1, 0x7FFFFFFFFFFFFFFFL));
        return true;
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public void disable() {
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public void enable() {
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && (this.group == ((f)object0).group && Arrays.equals(this.tracks, ((f)object0).tracks));
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public int evaluateQueueSize(long v, List list0) {
        return list0.size();
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final Format getFormat(int v) {
        return this.formats[v];
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final int getIndexInTrackGroup(int v) {
        return this.tracks[v];
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final Format getSelectedFormat() {
        return this.formats[this.getSelectedIndex()];
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public abstract int getSelectedIndex();

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final int getSelectedIndexInTrackGroup() {
        return this.tracks[this.getSelectedIndex()];
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public abstract Object getSelectionData();

    @Override  // com.google.android.exoplayer2.trackselection.s
    public abstract int getSelectionReason();

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final TrackGroup getTrackGroup() {
        return this.group;
    }

    @Override
    public int hashCode() {
        if(this.hashCode == 0) {
            this.hashCode = Arrays.hashCode(this.tracks) + System.identityHashCode(this.group) * 0x1F;
        }
        return this.hashCode;
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final int indexOf(int v) {
        for(int v1 = 0; v1 < this.length; ++v1) {
            if(this.tracks[v1] == v) {
                return v1;
            }
        }
        return -1;
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final int indexOf(Format format0) {
        for(int v = 0; v < this.length; ++v) {
            if(this.formats[v] == format0) {
                return v;
            }
        }
        return -1;
    }

    public final boolean isBlacklisted(int v, long v1) {
        return this.blacklistUntilTimes[v] > v1;
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public final int length() {
        return this.tracks.length;
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public void onDiscontinuity() {
        s.super.onDiscontinuity();
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public void onPlaybackSpeed(float f) {
    }

    @Override  // com.google.android.exoplayer2.trackselection.s
    public abstract void updateSelectedTrack(long arg1, long arg2, long arg3, List arg4, r[] arg5);
}

