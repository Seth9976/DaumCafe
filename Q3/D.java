package Q3;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.s;
import j4.Y;
import j4.a;
import j4.z;
import java.util.List;
import r3.b0;

public final class d implements B, C {
    public B b;
    public c[] c;
    public long d;
    public long e;
    public long f;
    public final C mediaPeriod;

    public d(C c0, boolean z, long v, long v1) {
        super();
        this.mediaPeriod = c0;
        this.c = new c[0];
        this.d = z ? v : 0x8000000000000001L;
        this.e = v;
        this.f = v1;
    }

    public final boolean a() {
        return this.d != 0x8000000000000001L;
    }

    @Override  // Q3.C
    public boolean continueLoading(long v) {
        return this.mediaPeriod.continueLoading(v);
    }

    @Override  // Q3.C
    public void discardBuffer(long v, boolean z) {
        this.mediaPeriod.discardBuffer(v, z);
    }

    @Override  // Q3.C
    public long getAdjustedSeekPositionUs(long v, b0 b00) {
        long v1 = this.e;
        if(v == v1) {
            return v1;
        }
        long v2 = Y.constrainValue(b00.toleranceBeforeUs, 0L, v - v1);
        long v3 = Y.constrainValue(b00.toleranceAfterUs, 0L, (this.f == 0x8000000000000000L ? 0x7FFFFFFFFFFFFFFFL : this.f - v));
        if(v2 != b00.toleranceBeforeUs || v3 != b00.toleranceAfterUs) {
            b00 = new b0(v2, v3);
        }
        return this.mediaPeriod.getAdjustedSeekPositionUs(v, b00);
    }

    @Override  // Q3.C
    public long getBufferedPositionUs() {
        long v = this.mediaPeriod.getBufferedPositionUs();
        return v == 0x8000000000000000L || this.f != 0x8000000000000000L && v >= this.f ? 0x8000000000000000L : v;
    }

    @Override  // Q3.C
    public long getNextLoadPositionUs() {
        long v = this.mediaPeriod.getNextLoadPositionUs();
        return v == 0x8000000000000000L || this.f != 0x8000000000000000L && v >= this.f ? 0x8000000000000000L : v;
    }

    @Override  // Q3.C
    public List getStreamKeys(List list0) {
        return C.super.getStreamKeys(list0);
    }

    @Override  // Q3.C
    public TrackGroupArray getTrackGroups() {
        return this.mediaPeriod.getTrackGroups();
    }

    @Override  // Q3.C
    public boolean isLoading() {
        return this.mediaPeriod.isLoading();
    }

    @Override  // Q3.C
    public void maybeThrowPrepareError() {
        this.mediaPeriod.maybeThrowPrepareError();
    }

    public void onContinueLoadingRequested(C c0) {
        ((B)a.checkNotNull(this.b)).onContinueLoadingRequested(this);
    }

    @Override  // Q3.B
    public void onContinueLoadingRequested(j0 j00) {
        this.onContinueLoadingRequested(((C)j00));
    }

    @Override  // Q3.B
    public void onPrepared(C c0) {
        ((B)a.checkNotNull(this.b)).onPrepared(this);
    }

    @Override  // Q3.C
    public void prepare(B b0, long v) {
        this.b = b0;
        this.mediaPeriod.prepare(this, v);
    }

    @Override  // Q3.C
    public long readDiscontinuity() {
        if(this.a()) {
            long v = this.d;
            this.d = 0x8000000000000001L;
            long v1 = this.readDiscontinuity();
            return v1 == 0x8000000000000001L ? v : v1;
        }
        boolean z = false;
        long v2 = this.mediaPeriod.readDiscontinuity();
        if(v2 == 0x8000000000000001L) {
            return 0x8000000000000001L;
        }
        a.checkState(Long.compare(v2, this.e) >= 0);
        if(this.f == 0x8000000000000000L || v2 <= this.f) {
            z = true;
        }
        a.checkState(z);
        return v2;
    }

    @Override  // Q3.C
    public void reevaluateBuffer(long v) {
        this.mediaPeriod.reevaluateBuffer(v);
    }

    @Override  // Q3.C
    public long seekToUs(long v) {
        this.d = 0x8000000000000001L;
        c[] arr_c = this.c;
        boolean z = false;
        for(int v1 = 0; v1 < arr_c.length; ++v1) {
            c c0 = arr_c[v1];
            if(c0 != null) {
                c0.clearSentEos();
            }
        }
        long v2 = this.mediaPeriod.seekToUs(v);
        if(v2 == v || v2 >= this.e && (this.f == 0x8000000000000000L || v2 <= this.f)) {
            z = true;
        }
        a.checkState(z);
        return v2;
    }

    @Override  // Q3.C
    public long selectTracks(s[] arr_s, boolean[] arr_z, h0[] arr_h0, boolean[] arr_z1, long v) {
        this.c = new c[arr_h0.length];
        h0[] arr_h01 = new h0[arr_h0.length];
        for(int v2 = 0; true; ++v2) {
            h0 h00 = null;
            if(v2 >= arr_h0.length) {
                break;
            }
            c[] arr_c = this.c;
            c c0 = (c)arr_h0[v2];
            arr_c[v2] = c0;
            if(c0 != null) {
                h00 = c0.childStream;
            }
            arr_h01[v2] = h00;
        }
        long v3 = 0x8000000000000001L;
        long v4 = this.mediaPeriod.selectTracks(arr_s, arr_z, arr_h01, arr_z1, v);
        if(this.a() && (v == this.e && this.e != 0L)) {
            for(int v5 = 0; v5 < arr_s.length; ++v5) {
                s s0 = arr_s[v5];
                if(s0 != null && !z.isAudio(s0.getSelectedFormat().sampleMimeType)) {
                    v3 = v4;
                    break;
                }
            }
        }
        this.d = v3;
        a.checkState(v4 == v || v4 >= this.e && (this.f == 0x8000000000000000L || v4 <= this.f));
        for(int v1 = 0; v1 < arr_h0.length; ++v1) {
            h0 h01 = arr_h01[v1];
            if(h01 == null) {
                this.c[v1] = null;
            }
            else {
                c[] arr_c1 = this.c;
                c c1 = arr_c1[v1];
                if(c1 == null || c1.childStream != h01) {
                    arr_c1[v1] = new c(this, h01);
                }
            }
            arr_h0[v1] = this.c[v1];
        }
        return v4;
    }

    public void updateClipping(long v, long v1) {
        this.e = v;
        this.f = v1;
    }
}

