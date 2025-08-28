package S3;

import Q3.M;
import Q3.g0;
import Q3.h0;
import Q3.i0;
import Q3.j0;
import T3.t;
import android.net.Uri;
import android.os.Looper;
import com.google.android.exoplayer2.Format;
import h4.A;
import h4.B;
import h4.D;
import h4.E;
import h4.G;
import h4.b;
import h4.s;
import h4.z;
import j4.Y;
import j4.a;
import j4.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.daum.android.cafe.widget.errorlayout.d;
import r3.F;
import r3.b0;
import v3.e;
import w3.p;

public final class k implements h0, j0, A, E {
    public final int[] b;
    public final Format[] c;
    public final boolean[] d;
    public final l e;
    public final i0 f;
    public final M g;
    public final z h;
    public final G i;
    public final h j;
    public final ArrayList k;
    public final List l;
    public final g0 m;
    public final g0[] n;
    public final c o;
    public Format p;
    public final int primaryTrackType;
    public j q;
    public long r;
    public long s;
    public int t;
    public long u;
    public boolean v;

    public k(int v, int[] arr_v, Format[] arr_format, l l0, i0 i00, b b0, long v1, p p0, z z0, M m0) {
        super();
        this.primaryTrackType = v;
        this.b = arr_v;
        this.c = arr_format;
        this.e = l0;
        this.f = i00;
        this.g = m0;
        this.h = z0;
        this.i = new G("Loader:ChunkSampleStream");
        this.j = new h();
        ArrayList arrayList0 = new ArrayList();
        this.k = arrayList0;
        this.l = Collections.unmodifiableList(arrayList0);
        int v3 = arr_v == null ? 0 : arr_v.length;
        this.n = new g0[v3];
        this.d = new boolean[v3];
        int[] arr_v1 = new int[v3 + 1];
        g0[] arr_g0 = new g0[v3 + 1];
        g0 g00 = new g0(b0, ((Looper)a.checkNotNull(Looper.myLooper())), p0);
        this.m = g00;
        arr_v1[0] = v;
        arr_g0[0] = g00;
        for(int v2 = 0; v2 < v3; ++v2) {
            g0 g01 = new g0(b0, ((Looper)a.checkNotNull(Looper.myLooper())), p.getDummyDrmSessionManager());
            this.n[v2] = g01;
            arr_g0[v2 + 1] = g01;
            arr_v1[v2 + 1] = arr_v[v2];
        }
        this.o = new c(arr_v1, arr_g0);
        this.r = v1;
        this.s = v1;
    }

    public final S3.a a(int v) {
        S3.a a0 = (S3.a)this.k.get(v);
        Y.removeRange(this.k, v, this.k.size());
        this.t = Math.max(this.t, this.k.size());
        int v1 = 0;
        int v2 = a0.getFirstSampleIndex(0);
        this.m.discardUpstreamSamples(v2);
        while(true) {
            g0[] arr_g0 = this.n;
            if(v1 >= arr_g0.length) {
                break;
            }
            g0 g00 = arr_g0[v1];
            ++v1;
            g00.discardUpstreamSamples(a0.getFirstSampleIndex(v1));
        }
        return a0;
    }

    public final S3.a b() {
        return (S3.a)d.b(this.k, 1);
    }

    public final boolean c(int v) {
        S3.a a0 = (S3.a)this.k.get(v);
        int v1 = a0.getFirstSampleIndex(0);
        if(this.m.getReadIndex() > v1) {
            return true;
        }
        int v2 = 0;
        while(true) {
            g0[] arr_g0 = this.n;
            if(v2 >= arr_g0.length) {
                break;
            }
            int v3 = arr_g0[v2].getReadIndex();
            ++v2;
            if(v3 > a0.getFirstSampleIndex(v2)) {
                return true;
            }
        }
        return false;
    }

    @Override  // Q3.j0
    public boolean continueLoading(long v) {
        long v1;
        List list0;
        if(!this.v) {
            G g0 = this.i;
            if(!g0.isLoading() && !g0.hasFatalError()) {
                boolean z = this.d();
                if(z) {
                    list0 = Collections.emptyList();
                    v1 = this.r;
                }
                else {
                    v1 = this.b().endTimeUs;
                    list0 = this.l;
                }
                ((t)this.e).getNextChunk(v, v1, list0, this.j);
                boolean z1 = this.j.endOfStream;
                S3.d d0 = this.j.chunk;
                this.j.clear();
                if(z1) {
                    this.r = 0x8000000000000001L;
                    this.v = true;
                    return true;
                }
                if(d0 == null) {
                    return false;
                }
                c c0 = this.o;
                if(d0 instanceof S3.a) {
                    if(z) {
                        this.u = ((S3.a)d0).startTimeUs == this.r ? 0L : this.r;
                        this.r = 0x8000000000000001L;
                    }
                    ((S3.a)d0).init(c0);
                    this.k.add(((S3.a)d0));
                }
                else if(d0 instanceof o) {
                    ((o)d0).init(c0);
                }
                long v2 = g0.startLoading(d0, this, ((s)this.h).getMinimumLoadableRetryCount(d0.type));
                this.g.loadStarted(d0.dataSpec, d0.type, this.primaryTrackType, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v2);
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        return this.r != 0x8000000000000001L;
    }

    public void discardBuffer(long v, boolean z) {
        if(this.d()) {
            return;
        }
        g0 g00 = this.m;
        g00.discardTo(v, z, true);
        int v1 = g00.getFirstIndex();
        if(v1 > g00.getFirstIndex()) {
            long v2 = g00.getFirstTimestampUs();
            for(int v3 = 0; true; ++v3) {
                g0[] arr_g0 = this.n;
                if(v3 >= arr_g0.length) {
                    break;
                }
                arr_g0[v3].discardTo(v2, z, this.d[v3]);
            }
        }
        int v4 = Math.min(this.f(v1, 0), this.t);
        if(v4 > 0) {
            Y.removeRange(this.k, 0, v4);
            this.t -= v4;
        }
    }

    public final void e() {
        int v = this.f(this.m.getReadIndex(), this.t - 1);
        int v1;
        while((v1 = this.t) <= v) {
            this.t = v1 + 1;
            S3.a a0 = (S3.a)this.k.get(v1);
            Format format0 = a0.trackFormat;
            if(!format0.equals(this.p)) {
                this.g.downstreamFormatChanged(this.primaryTrackType, format0, a0.trackSelectionReason, a0.trackSelectionData, a0.startTimeUs);
            }
            this.p = format0;
        }
    }

    public final int f(int v, int v1) {
        ArrayList arrayList0;
        while(true) {
            ++v1;
            arrayList0 = this.k;
            if(v1 >= arrayList0.size()) {
                break;
            }
            if(((S3.a)arrayList0.get(v1)).getFirstSampleIndex(0) > v) {
                return v1 - 1;
            }
        }
        return arrayList0.size() - 1;
    }

    public long getAdjustedSeekPositionUs(long v, b0 b00) {
        return ((t)this.e).getAdjustedSeekPositionUs(v, b00);
    }

    @Override  // Q3.j0
    public long getBufferedPositionUs() {
        if(this.v) {
            return 0x8000000000000000L;
        }
        if(this.d()) {
            return this.r;
        }
        long v = this.s;
        S3.a a0 = this.b();
        if(!a0.isLoadCompleted()) {
            a0 = this.k.size() <= 1 ? null : ((S3.a)d.b(this.k, 2));
        }
        if(a0 != null) {
            v = Math.max(v, a0.endTimeUs);
        }
        return Math.max(v, this.m.getLargestQueuedTimestampUs());
    }

    public l getChunkSource() {
        return this.e;
    }

    @Override  // Q3.j0
    public long getNextLoadPositionUs() {
        if(this.d()) {
            return this.r;
        }
        return this.v ? 0x8000000000000000L : this.b().endTimeUs;
    }

    @Override  // Q3.j0
    public boolean isLoading() {
        return this.i.isLoading();
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public boolean isReady() {
        return !this.d() && this.m.isReady(this.v);
    }

    @Override  // Q3.h0
    public void maybeThrowError() {
        this.i.maybeThrowError();
        this.m.maybeThrowError();
        if(!this.i.isLoading()) {
            ((t)this.e).maybeThrowError();
        }
    }

    public void onLoadCanceled(S3.d d0, long v, long v1, boolean z) {
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        long v2 = d0.bytesLoaded();
        this.g.loadCanceled(d0.dataSpec, uri0, map0, d0.type, this.primaryTrackType, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v2);
        if(!z) {
            this.m.reset();
            g0[] arr_g0 = this.n;
            for(int v3 = 0; v3 < arr_g0.length; ++v3) {
                arr_g0[v3].reset();
            }
            this.f.onContinueLoadingRequested(this);
        }
    }

    @Override  // h4.A
    public void onLoadCanceled(D d0, long v, long v1, boolean z) {
        this.onLoadCanceled(((S3.d)d0), v, v1, z);
    }

    public void onLoadCompleted(S3.d d0, long v, long v1) {
        ((t)this.e).onChunkLoadCompleted(d0);
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        long v2 = d0.bytesLoaded();
        this.g.loadCompleted(d0.dataSpec, uri0, map0, d0.type, this.primaryTrackType, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v2);
        this.f.onContinueLoadingRequested(this);
    }

    @Override  // h4.A
    public void onLoadCompleted(D d0, long v, long v1) {
        this.onLoadCompleted(((S3.d)d0), v, v1);
    }

    public B onLoadError(S3.d d0, long v, long v1, IOException iOException0, int v2) {
        B b0;
        long v3 = d0.bytesLoaded();
        ArrayList arrayList0 = this.k;
        int v4 = arrayList0.size();
        boolean z = true;
        boolean z1 = Long.compare(v3, 0L) == 0 || !(d0 instanceof S3.a) || !this.c(v4 - 1);
        z z2 = this.h;
        long v5 = z1 ? ((s)z2).getBlacklistDurationMsFor(d0.type, v1, iOException0, v2) : 0x8000000000000001L;
        if(!((t)this.e).onChunkLoadError(d0, z1, iOException0, v5)) {
            b0 = null;
        }
        else if(z1) {
            b0 = G.DONT_RETRY;
            if(d0 instanceof S3.a) {
                if(this.a(v4 - 1) != d0) {
                    z = false;
                }
                a.checkState(z);
                if(arrayList0.isEmpty()) {
                    this.r = this.s;
                }
            }
        }
        else {
            v.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            b0 = null;
        }
        if(b0 == null) {
            long v6 = ((s)z2).getRetryDelayMsFor(d0.type, v1, iOException0, v2);
            b0 = v6 == 0x8000000000000001L ? G.DONT_RETRY_FATAL : G.createRetryAction(false, v6);
        }
        boolean z3 = b0.isRetry();
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        this.g.loadError(d0.dataSpec, uri0, map0, d0.type, this.primaryTrackType, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v3, iOException0, !z3);
        if(!z3) {
            this.f.onContinueLoadingRequested(this);
        }
        return b0;
    }

    @Override  // h4.A
    public B onLoadError(D d0, long v, long v1, IOException iOException0, int v2) {
        return this.onLoadError(((S3.d)d0), v, v1, iOException0, v2);
    }

    @Override  // h4.E
    public void onLoaderReleased() {
        this.m.release();
        g0[] arr_g0 = this.n;
        for(int v = 0; v < arr_g0.length; ++v) {
            arr_g0[v].release();
        }
        j j0 = this.q;
        if(j0 != null) {
            ((T3.d)j0).onSampleStreamReleased(this);
        }
    }

    @Override  // Q3.h0
    public int readData(F f0, e e0, boolean z) {
        if(this.d()) {
            return -3;
        }
        this.e();
        return this.m.read(f0, e0, z, this.v, this.u);
    }

    @Override  // Q3.j0
    public void reevaluateBuffer(long v) {
        if(!this.i.isLoading() && !this.i.hasFatalError() && !this.d()) {
            ArrayList arrayList0 = this.k;
            int v1 = arrayList0.size();
            int v2 = ((t)this.e).getPreferredQueueSize(v, this.l);
            if(v1 <= v2) {
                return;
            }
            while(true) {
                if(v2 >= v1) {
                    v2 = v1;
                    break;
                }
                if(!this.c(v2)) {
                    break;
                }
                ++v2;
            }
            if(v2 == v1) {
                return;
            }
            long v3 = this.b().endTimeUs;
            S3.a a0 = this.a(v2);
            if(arrayList0.isEmpty()) {
                this.r = this.s;
            }
            this.v = false;
            this.g.upstreamDiscarded(this.primaryTrackType, a0.startTimeUs, v3);
        }
    }

    public void release() {
        this.release(null);
    }

    public void release(j j0) {
        this.q = j0;
        this.m.preRelease();
        g0[] arr_g0 = this.n;
        for(int v = 0; v < arr_g0.length; ++v) {
            arr_g0[v].preRelease();
        }
        this.i.release(this);
    }

    public void seekToUs(long v) {
        boolean z;
        S3.a a0;
        ArrayList arrayList0;
        this.s = v;
        if(this.d()) {
            this.r = v;
            return;
        }
        int v1 = 0;
        int v2 = 0;
        while(true) {
            arrayList0 = this.k;
            if(v2 < arrayList0.size()) {
                a0 = (S3.a)arrayList0.get(v2);
                int v3 = Long.compare(a0.startTimeUs, v);
                if(v3 == 0 && a0.clippedStartTimeUs == 0x8000000000000001L) {
                    break;
                }
                if(v3 <= 0) {
                    ++v2;
                    continue;
                }
            }
            a0 = null;
            break;
        }
        g0 g00 = this.m;
        if(a0 == null) {
            z = g00.seekTo(v, v < this.getNextLoadPositionUs());
            this.u = this.s;
        }
        else {
            z = g00.seekTo(a0.getFirstSampleIndex(0));
            this.u = 0L;
        }
        g0[] arr_g0 = this.n;
        if(z) {
            this.t = this.f(g00.getReadIndex(), 0);
            while(v1 < arr_g0.length) {
                arr_g0[v1].seekTo(v, true);
                ++v1;
            }
            return;
        }
        this.r = v;
        this.v = false;
        arrayList0.clear();
        this.t = 0;
        G g0 = this.i;
        if(g0.isLoading()) {
            g0.cancelLoading();
            return;
        }
        g0.clearFatalError();
        g00.reset();
        while(v1 < arr_g0.length) {
            arr_g0[v1].reset();
            ++v1;
        }
    }

    public i selectEmbeddedTrack(long v, int v1) {
        for(int v2 = 0; true; ++v2) {
            g0[] arr_g0 = this.n;
            if(v2 >= arr_g0.length) {
                break;
            }
            if(this.b[v2] == v1) {
                a.checkState(!this.d[v2]);
                this.d[v2] = true;
                arr_g0[v2].seekTo(v, true);
                return new i(this, this, arr_g0[v2], v2);
            }
        }
        throw new IllegalStateException();
    }

    @Override  // Q3.h0
    public int skipData(long v) {
        if(this.d()) {
            return 0;
        }
        int v1 = !this.v || v <= this.m.getLargestQueuedTimestampUs() ? this.m.advanceTo(v) : this.m.advanceToEnd();
        this.e();
        return v1;
    }
}

