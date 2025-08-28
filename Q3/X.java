package Q3;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.s;
import h4.b;
import java.util.List;
import r3.b0;

public final class x implements B, C {
    public final b b;
    public C c;
    public B d;
    public final long e;
    public long f;
    public final D id;
    public final F mediaSource;

    public x(F f0, D d0, b b0, long v) {
        super();
        this.id = d0;
        this.b = b0;
        this.mediaSource = f0;
        this.e = v;
        this.f = 0x8000000000000001L;
    }

    @Override  // Q3.C
    public boolean continueLoading(long v) {
        return this.c != null && this.c.continueLoading(v);
    }

    public void createPeriod(D d0) {
        long v = this.e;
        long v1 = this.f;
        if(v1 != 0x8000000000000001L) {
            v = v1;
        }
        C c0 = this.mediaSource.createPeriod(d0, this.b, v);
        this.c = c0;
        if(this.d != null) {
            c0.prepare(this, v);
        }
    }

    @Override  // Q3.C
    public void discardBuffer(long v, boolean z) {
        this.c.discardBuffer(v, z);
    }

    @Override  // Q3.C
    public long getAdjustedSeekPositionUs(long v, b0 b00) {
        return this.c.getAdjustedSeekPositionUs(v, b00);
    }

    @Override  // Q3.C
    public long getBufferedPositionUs() {
        return this.c.getBufferedPositionUs();
    }

    @Override  // Q3.C
    public long getNextLoadPositionUs() {
        return this.c.getNextLoadPositionUs();
    }

    public long getPreparePositionUs() {
        return this.e;
    }

    @Override  // Q3.C
    public List getStreamKeys(List list0) {
        return C.super.getStreamKeys(list0);
    }

    @Override  // Q3.C
    public TrackGroupArray getTrackGroups() {
        return this.c.getTrackGroups();
    }

    @Override  // Q3.C
    public boolean isLoading() {
        return this.c != null && this.c.isLoading();
    }

    @Override  // Q3.C
    public void maybeThrowPrepareError() {
        C c0 = this.c;
        if(c0 != null) {
            c0.maybeThrowPrepareError();
            return;
        }
        this.mediaSource.maybeThrowSourceInfoRefreshError();
    }

    public void onContinueLoadingRequested(C c0) {
        this.d.onContinueLoadingRequested(this);
    }

    @Override  // Q3.B
    public void onContinueLoadingRequested(j0 j00) {
        this.onContinueLoadingRequested(((C)j00));
    }

    @Override  // Q3.B
    public void onPrepared(C c0) {
        this.d.onPrepared(this);
    }

    public void overridePreparePositionUs(long v) {
        this.f = v;
    }

    @Override  // Q3.C
    public void prepare(B b0, long v) {
        this.d = b0;
        C c0 = this.c;
        if(c0 != null) {
            long v1 = this.e;
            long v2 = this.f;
            if(v2 != 0x8000000000000001L) {
                v1 = v2;
            }
            c0.prepare(this, v1);
        }
    }

    @Override  // Q3.C
    public long readDiscontinuity() {
        return this.c.readDiscontinuity();
    }

    @Override  // Q3.C
    public void reevaluateBuffer(long v) {
        this.c.reevaluateBuffer(v);
    }

    public void releasePeriod() {
        C c0 = this.c;
        if(c0 != null) {
            this.mediaSource.releasePeriod(c0);
        }
    }

    @Override  // Q3.C
    public long seekToUs(long v) {
        return this.c.seekToUs(v);
    }

    @Override  // Q3.C
    public long selectTracks(s[] arr_s, boolean[] arr_z, h0[] arr_h0, boolean[] arr_z1, long v) {
        long v1 = this.f;
        if(v1 != 0x8000000000000001L && v == this.e) {
            this.f = 0x8000000000000001L;
            return this.c.selectTracks(arr_s, arr_z, arr_h0, arr_z1, v1);
        }
        return this.c.selectTracks(arr_s, arr_z, arr_h0, arr_z1, v);
    }

    public void setPrepareErrorListener(w w0) {
    }
}

