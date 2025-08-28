package com.google.android.exoplayer2.source.hls;

import S3.r;
import android.os.SystemClock;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.f;
import java.util.List;

public final class g extends f {
    public int a;

    public g(TrackGroup trackGroup0, int[] arr_v) {
        super(trackGroup0, arr_v);
        this.a = this.indexOf(trackGroup0.getFormat(0));
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectedIndex() {
        return this.a;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public Object getSelectionData() {
        return null;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectionReason() {
        return 0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void updateSelectedTrack(long v, long v1, long v2, List list0, r[] arr_r) {
        long v3 = SystemClock.elapsedRealtime();
        if(!this.isBlacklisted(this.a, v3)) {
            return;
        }
        for(int v4 = this.length - 1; v4 >= 0; --v4) {
            if(!this.isBlacklisted(v4, v3)) {
                this.a = v4;
                return;
            }
        }
        throw new IllegalStateException();
    }
}

