package com.google.android.exoplayer2.trackselection;

import S3.r;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;

public final class n extends f {
    public final int a;
    public final Object b;

    public n(TrackGroup trackGroup0, int v) {
        this(trackGroup0, v, 0, null);
    }

    public n(TrackGroup trackGroup0, int v, int v1, Object object0) {
        super(trackGroup0, new int[]{v});
        this.a = v1;
        this.b = object0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectedIndex() {
        return 0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public Object getSelectionData() {
        return this.b;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public int getSelectionReason() {
        return this.a;
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override  // com.google.android.exoplayer2.trackselection.f
    public void updateSelectedTrack(long v, long v1, long v2, List list0, r[] arr_r) {
    }
}

