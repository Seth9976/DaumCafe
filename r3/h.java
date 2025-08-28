package r3;

import Q3.C;
import Q3.F;
import Q3.d;
import Q3.h0;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import com.google.android.exoplayer2.trackselection.x;
import com.google.android.exoplayer2.trackselection.y;
import h4.b;
import j4.a;
import j4.v;

public final class H {
    public final boolean[] a;
    public final Y[] b;
    public final x c;
    public final F d;
    public H e;
    public TrackGroupArray f;
    public y g;
    public long h;
    public boolean hasEnabledTracks;
    public I info;
    public final C mediaPeriod;
    public boolean prepared;
    public final h0[] sampleStreams;
    public final Object uid;

    public H(Y[] arr_y, long v, x x0, b b0, F f0, I i0, y y0) {
        super();
        this.b = arr_y;
        this.h = v;
        this.c = x0;
        this.d = f0;
        this.uid = i0.id.periodUid;
        this.info = i0;
        this.f = TrackGroupArray.EMPTY;
        this.g = y0;
        this.sampleStreams = new h0[arr_y.length];
        this.a = new boolean[arr_y.length];
        long v1 = i0.endPositionUs;
        C c0 = f0.createPeriod(i0.id, b0, i0.startPositionUs);
        if(v1 != 0x8000000000000001L && v1 != 0x8000000000000000L) {
            c0 = new d(c0, true, 0L, v1);
        }
        this.mediaPeriod = c0;
    }

    public final void a() {
        if(this.e == null) {
            for(int v = 0; true; ++v) {
                y y0 = this.g;
                if(v >= y0.length) {
                    break;
                }
                boolean z = y0.isRendererEnabled(v);
                s s0 = this.g.selections.get(v);
                if(z && s0 != null) {
                    s0.disable();
                }
            }
        }
    }

    public long applyTrackSelection(y y0, long v, boolean z) {
        return this.applyTrackSelection(y0, v, z, new boolean[this.b.length]);
    }

    public long applyTrackSelection(y y0, long v, boolean z, boolean[] arr_z) {
        for(int v1 = 0; true; ++v1) {
            boolean z1 = true;
            if(v1 >= y0.length) {
                break;
            }
            if(z || !y0.isEquivalent(this.g, v1)) {
                z1 = false;
            }
            this.a[v1] = z1;
        }
        h0[] arr_h0 = this.sampleStreams;
        for(int v2 = 0; true; ++v2) {
            Y[] arr_y = this.b;
            if(v2 >= arr_y.length) {
                break;
            }
            if(((j)arr_y[v2]).getTrackType() == 6) {
                arr_h0[v2] = null;
            }
        }
        this.a();
        this.g = y0;
        this.b();
        t t0 = y0.selections;
        s[] arr_s = t0.getAll();
        long v3 = this.mediaPeriod.selectTracks(arr_s, this.a, this.sampleStreams, arr_z, v);
        h0[] arr_h01 = this.sampleStreams;
        for(int v4 = 0; v4 < arr_y.length; ++v4) {
            if(((j)arr_y[v4]).getTrackType() == 6 && this.g.isRendererEnabled(v4)) {
                arr_h01[v4] = new Q3.s();
            }
        }
        this.hasEnabledTracks = false;
        for(int v5 = 0; true; ++v5) {
            h0[] arr_h02 = this.sampleStreams;
            if(v5 >= arr_h02.length) {
                break;
            }
            if(arr_h02[v5] == null) {
                a.checkState(t0.get(v5) == null);
            }
            else {
                a.checkState(y0.isRendererEnabled(v5));
                if(((j)arr_y[v5]).getTrackType() != 6) {
                    this.hasEnabledTracks = true;
                }
            }
        }
        return v3;
    }

    public final void b() {
        if(this.e == null) {
            for(int v = 0; true; ++v) {
                y y0 = this.g;
                if(v >= y0.length) {
                    break;
                }
                boolean z = y0.isRendererEnabled(v);
                s s0 = this.g.selections.get(v);
                if(z && s0 != null) {
                    s0.enable();
                }
            }
        }
    }

    public void continueLoading(long v) {
        a.checkState(this.e == null);
        long v1 = this.toPeriodTime(v);
        this.mediaPeriod.continueLoading(v1);
    }

    public long getBufferedPositionUs() {
        if(!this.prepared) {
            return this.info.startPositionUs;
        }
        long v = this.hasEnabledTracks ? this.mediaPeriod.getBufferedPositionUs() : 0x8000000000000000L;
        return v == 0x8000000000000000L ? this.info.durationUs : v;
    }

    public H getNext() {
        return this.e;
    }

    public long getNextLoadPositionUs() {
        return this.prepared ? this.mediaPeriod.getNextLoadPositionUs() : 0L;
    }

    public long getRendererOffset() {
        return this.h;
    }

    public long getStartPositionRendererTime() {
        return this.info.startPositionUs + this.h;
    }

    public TrackGroupArray getTrackGroups() {
        return this.f;
    }

    public y getTrackSelectorResult() {
        return this.g;
    }

    public void handlePrepared(float f, j0 j00) {
        this.prepared = true;
        this.f = this.mediaPeriod.getTrackGroups();
        long v = this.applyTrackSelection(this.selectTracks(f, j00), this.info.startPositionUs, false);
        this.h = this.info.startPositionUs - v + this.h;
        this.info = this.info.copyWithStartPositionUs(v);
    }

    // 去混淆评级： 低(20)
    public boolean isFullyBuffered() {
        return this.prepared && (!this.hasEnabledTracks || this.mediaPeriod.getBufferedPositionUs() == 0x8000000000000000L);
    }

    public void reevaluateBuffer(long v) {
        a.checkState(this.e == null);
        if(this.prepared) {
            long v1 = this.toPeriodTime(v);
            this.mediaPeriod.reevaluateBuffer(v1);
        }
    }

    public void release() {
        this.a();
        long v = this.info.endPositionUs;
        C c0 = this.mediaPeriod;
        F f0 = this.d;
        try {
            if(Long.compare(v, 0x8000000000000001L) != 0 && v != 0x8000000000000000L) {
                f0.releasePeriod(((d)c0).mediaPeriod);
                return;
            }
            f0.releasePeriod(c0);
            return;
        }
        catch(RuntimeException runtimeException0) {
        }
        v.e("MediaPeriodHolder", "Period release failed.", runtimeException0);
    }

    public y selectTracks(float f, j0 j00) {
        y y0 = this.c.selectTracks(this.b, this.getTrackGroups(), this.info.id, j00);
        s[] arr_s = y0.selections.getAll();
        for(int v = 0; v < arr_s.length; ++v) {
            s s0 = arr_s[v];
            if(s0 != null) {
                s0.onPlaybackSpeed(f);
            }
        }
        return y0;
    }

    public void setNext(H h0) {
        if(h0 == this.e) {
            return;
        }
        this.a();
        this.e = h0;
        this.b();
    }

    public void setRendererOffset(long v) {
        this.h = v;
    }

    public long toPeriodTime(long v) {
        return v - this.getRendererOffset();
    }

    public long toRendererTime(long v) {
        return this.getRendererOffset() + v;
    }
}

