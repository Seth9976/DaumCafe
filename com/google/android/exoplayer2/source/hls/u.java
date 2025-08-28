package com.google.android.exoplayer2.source.hls;

import Ab.k;
import Q3.M;
import Q3.f0;
import Q3.g0;
import Q3.h0;
import Q3.j0;
import S3.d;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import h4.A;
import h4.B;
import h4.D;
import h4.E;
import h4.G;
import h4.b;
import h4.z;
import j4.Y;
import j4.a;
import j4.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r3.F;
import w3.p;
import x3.C;
import x3.l;
import x3.o;

public final class u implements f0, j0, A, E, o {
    public boolean A;
    public boolean B;
    public int C;
    public Format D;
    public Format E;
    public boolean F;
    public TrackGroupArray G;
    public Set H;
    public int[] I;
    public int J;
    public boolean K;
    public boolean[] L;
    public boolean[] M;
    public long N;
    public long O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_FATAL = -2;
    public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_NON_FATAL = -3;
    public static final int SAMPLE_QUEUE_INDEX_PENDING = -1;
    public long T;
    public DrmInitData U;
    public int V;
    public static final Set W;
    public final int b;
    public final r c;
    public final h d;
    public final b e;
    public final Format f;
    public final p g;
    public final z h;
    public final G i;
    public final M j;
    public final int k;
    public final e l;
    public final ArrayList m;
    public final List n;
    public final q o;
    public final q p;
    public final Handler q;
    public final ArrayList r;
    public final Map s;
    public t[] t;
    public int[] u;
    public final HashSet v;
    public final SparseIntArray w;
    public s x;
    public int y;
    public int z;

    static {
        u.W = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{1, 2, 4})));
    }

    public u(int v, r r0, h h0, Map map0, b b0, long v1, Format format0, p p0, z z0, M m0, int v2) {
        super();
        this.b = v;
        this.c = r0;
        this.d = h0;
        this.s = map0;
        this.e = b0;
        this.f = format0;
        this.g = p0;
        this.h = z0;
        this.j = m0;
        this.k = v2;
        this.i = new G("Loader:HlsSampleStreamWrapper");
        this.l = new e();
        this.u = new int[0];
        this.v = new HashSet(u.W.size());
        this.w = new SparseIntArray(u.W.size());
        this.t = new t[0];
        this.M = new boolean[0];
        this.L = new boolean[0];
        ArrayList arrayList0 = new ArrayList();
        this.m = arrayList0;
        this.n = Collections.unmodifiableList(arrayList0);
        this.r = new ArrayList();
        this.o = new q(this, 0);
        this.p = new q(this, 1);
        this.q = new Handler();
        this.N = v1;
        this.O = v1;
    }

    public final void a() {
        a.checkState(this.B);
        a.checkNotNull(this.G);
        a.checkNotNull(this.H);
    }

    public static l b(int v, int v1) {
        v.w("HlsSampleStreamWrapper", "Unmapped track with id " + v + " of type " + v1);
        return new l();
    }

    public int bindSampleQueueToSampleStream(int v) {
        this.a();
        a.checkNotNull(this.I);
        int v1 = this.I[v];
        if(v1 == -1) {
            return this.H.contains(this.G.get(v)) ? -3 : -2;
        }
        boolean[] arr_z = this.L;
        if(arr_z[v1]) {
            return -2;
        }
        arr_z[v1] = true;
        return v1;
    }

    public final TrackGroupArray c(TrackGroup[] arr_trackGroup) {
        for(int v = 0; v < arr_trackGroup.length; ++v) {
            TrackGroup trackGroup0 = arr_trackGroup[v];
            Format[] arr_format = new Format[trackGroup0.length];
            for(int v1 = 0; v1 < trackGroup0.length; ++v1) {
                Format format0 = trackGroup0.getFormat(v1);
                DrmInitData drmInitData0 = format0.drmInitData;
                if(drmInitData0 != null) {
                    format0 = format0.copyWithExoMediaCryptoType(this.g.getExoMediaCryptoType(drmInitData0));
                }
                arr_format[v1] = format0;
            }
            arr_trackGroup[v] = new TrackGroup(arr_format);
        }
        return new TrackGroupArray(arr_trackGroup);
    }

    @Override  // Q3.j0
    public boolean continueLoading(long v) {
        long v1;
        List list0;
        if(!this.R) {
            G g0 = this.i;
            if(!g0.isLoading() && !g0.hasFatalError()) {
                if(this.g()) {
                    list0 = Collections.emptyList();
                    v1 = this.O;
                }
                else {
                    m m0 = this.e();
                    v1 = m0.isLoadCompleted() ? m0.endTimeUs : Math.max(this.N, m0.startTimeUs);
                    list0 = this.n;
                }
                this.d.getNextChunk(v, v1, list0, this.B || !list0.isEmpty(), this.l);
                boolean z = this.l.endOfStream;
                d d0 = this.l.chunk;
                Uri uri0 = this.l.playlistUrl;
                this.l.clear();
                if(z) {
                    this.O = 0x8000000000000001L;
                    this.R = true;
                    return true;
                }
                if(d0 == null) {
                    if(uri0 != null) {
                        ((n)this.c).onPlaylistRefreshRequired(uri0);
                    }
                    return false;
                }
                if(d0 instanceof m) {
                    this.O = 0x8000000000000001L;
                    ((m)d0).init(this);
                    this.m.add(((m)d0));
                    this.D = ((m)d0).trackFormat;
                }
                long v2 = g0.startLoading(d0, this, ((h4.s)this.h).getMinimumLoadableRetryCount(d0.type));
                this.j.loadStarted(d0.dataSpec, d0.type, this.b, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v2);
                return true;
            }
        }
        return false;
    }

    public void continuePreparing() {
        if(!this.B) {
            this.continueLoading(this.N);
        }
    }

    public static Format d(Format format0, Format format1, boolean z) {
        if(format0 == null) {
            return format1;
        }
        int v = z ? format0.bitrate : -1;
        int v1 = format0.channelCount == -1 ? format1.channelCount : format0.channelCount;
        int v2 = j4.z.getTrackType(format1.sampleMimeType);
        String s = Y.getCodecsOfType(format0.codecs, v2);
        String s1 = j4.z.getMediaMimeType(s);
        if(s1 == null) {
            s1 = format1.sampleMimeType;
        }
        return format1.copyWithContainerInfo(format0.id, format0.label, s1, s, format0.metadata, v, format0.width, format0.height, v1, format0.selectionFlags, format0.language);
    }

    public void discardBuffer(long v, boolean z) {
        if(this.A && !this.g()) {
            for(int v1 = 0; v1 < this.t.length; ++v1) {
                this.t[v1].discardTo(v, z, this.L[v1]);
            }
        }
    }

    public final m e() {
        return (m)net.daum.android.cafe.widget.errorlayout.d.b(this.m, 1);
    }

    @Override  // x3.o
    public void endTracks() {
        this.S = true;
        this.q.post(this.p);
    }

    public static int f(int v) {
        if(v != 1) {
            switch(v) {
                case 2: {
                    return 3;
                }
                case 3: {
                    return 1;
                }
                default: {
                    return 0;
                }
            }
        }
        return 2;
    }

    public final boolean g() {
        return this.O != 0x8000000000000001L;
    }

    @Override  // Q3.j0
    public long getBufferedPositionUs() {
        if(this.R) {
            return 0x8000000000000000L;
        }
        if(this.g()) {
            return this.O;
        }
        long v = this.N;
        m m0 = this.e();
        if(!m0.isLoadCompleted()) {
            m0 = this.m.size() <= 1 ? null : ((m)net.daum.android.cafe.widget.errorlayout.d.b(this.m, 2));
        }
        if(m0 != null) {
            v = Math.max(v, m0.endTimeUs);
        }
        if(this.A) {
            t[] arr_t = this.t;
            for(int v1 = 0; v1 < arr_t.length; ++v1) {
                v = Math.max(v, arr_t[v1].getLargestQueuedTimestampUs());
            }
        }
        return v;
    }

    @Override  // Q3.j0
    public long getNextLoadPositionUs() {
        if(this.g()) {
            return this.O;
        }
        return this.R ? 0x8000000000000000L : this.e().endTimeUs;
    }

    public int getPrimaryTrackGroupIndex() {
        return this.J;
    }

    public TrackGroupArray getTrackGroups() {
        this.a();
        return this.G;
    }

    public final void h() {
        if(!this.F && this.I == null && this.A) {
            t[] arr_t = this.t;
            boolean z = false;
            for(int v = 0; v < arr_t.length; ++v) {
                if(arr_t[v].getUpstreamFormat() == null) {
                    return;
                }
            }
            TrackGroupArray trackGroupArray0 = this.G;
            if(trackGroupArray0 != null) {
                int v1 = trackGroupArray0.length;
                int[] arr_v = new int[v1];
                this.I = arr_v;
                Arrays.fill(arr_v, -1);
                for(int v2 = 0; v2 < v1; ++v2) {
                    for(int v3 = 0; true; ++v3) {
                        t[] arr_t1 = this.t;
                        if(v3 >= arr_t1.length) {
                            break;
                        }
                        Format format0 = arr_t1[v3].getUpstreamFormat();
                        Format format1 = this.G.get(v2).getFormat(0);
                        String s = format0.sampleMimeType;
                        String s1 = format1.sampleMimeType;
                        int v4 = j4.z.getTrackType(s);
                        if(v4 == 3) {
                            if(Y.areEqual(s, s1) && (!"application/cea-608".equals(s) && !"application/cea-708".equals(s) || format0.accessibilityChannel == format1.accessibilityChannel)) {
                                this.I[v2] = v3;
                                break;
                            }
                        }
                        else if(v4 == j4.z.getTrackType(s1)) {
                            this.I[v2] = v3;
                            break;
                        }
                    }
                }
                for(Object object0: this.r) {
                    ((com.google.android.exoplayer2.source.hls.p)object0).bindSampleQueue();
                }
                return;
            }
            int v5 = this.t.length;
            int v7 = -1;
            int v8 = 6;
            for(int v6 = 0; true; ++v6) {
                int v9 = 1;
                if(v6 >= v5) {
                    break;
                }
                String s2 = this.t[v6].getUpstreamFormat().sampleMimeType;
                if(j4.z.isVideo(s2)) {
                    v9 = 2;
                }
                else if(!j4.z.isAudio(s2)) {
                    v9 = j4.z.isText(s2) ? 3 : 6;
                }
                if(u.f(v9) > u.f(v8)) {
                    v7 = v6;
                    v8 = v9;
                }
                else if(v9 == v8 && v7 != -1) {
                    v7 = -1;
                }
            }
            TrackGroup trackGroup0 = this.d.getTrackGroup();
            int v10 = trackGroup0.length;
            this.J = -1;
            this.I = new int[v5];
            for(int v11 = 0; v11 < v5; ++v11) {
                this.I[v11] = v11;
            }
            TrackGroup[] arr_trackGroup = new TrackGroup[v5];
            for(int v12 = 0; v12 < v5; ++v12) {
                Format format2 = this.t[v12].getUpstreamFormat();
                if(v12 == v7) {
                    Format[] arr_format = new Format[v10];
                    if(v10 == 1) {
                        arr_format[0] = format2.copyWithManifestFormatInfo(trackGroup0.getFormat(0));
                    }
                    else {
                        for(int v13 = 0; v13 < v10; ++v13) {
                            arr_format[v13] = u.d(trackGroup0.getFormat(v13), format2, true);
                        }
                    }
                    arr_trackGroup[v12] = new TrackGroup(arr_format);
                    this.J = v12;
                }
                else {
                    arr_trackGroup[v12] = new TrackGroup(new Format[]{u.d((v8 != 2 || !j4.z.isAudio(format2.sampleMimeType) ? null : this.f), format2, false)});
                }
            }
            this.G = this.c(arr_trackGroup);
            if(this.H == null) {
                z = true;
            }
            a.checkState(z);
            this.H = Collections.emptySet();
            this.B = true;
            ((n)this.c).onPrepared();
        }
    }

    public final void i() {
        t[] arr_t = this.t;
        for(int v = 0; v < arr_t.length; ++v) {
            arr_t[v].reset(this.P);
        }
        this.P = false;
    }

    public void init(int v, boolean z) {
        this.V = v;
        t[] arr_t = this.t;
        for(int v2 = 0; v2 < arr_t.length; ++v2) {
            arr_t[v2].sourceId(v);
        }
        if(z) {
            t[] arr_t1 = this.t;
            for(int v1 = 0; v1 < arr_t1.length; ++v1) {
                arr_t1[v1].splice();
            }
        }
    }

    @Override  // Q3.j0
    public boolean isLoading() {
        return this.i.isLoading();
    }

    // 去混淆评级： 低(20)
    public boolean isReady(int v) {
        return !this.g() && this.t[v].isReady(this.R);
    }

    public void maybeThrowError() {
        this.i.maybeThrowError();
        this.d.maybeThrowError();
    }

    public void maybeThrowError(int v) {
        this.maybeThrowError();
        this.t[v].maybeThrowError();
    }

    public void maybeThrowPrepareError() {
        this.maybeThrowError();
        if(this.R && !this.B) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    public void onLoadCanceled(d d0, long v, long v1, boolean z) {
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        long v2 = d0.bytesLoaded();
        this.j.loadCanceled(d0.dataSpec, uri0, map0, d0.type, this.b, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v2);
        if(!z) {
            this.i();
            if(this.C > 0) {
                ((n)this.c).onContinueLoadingRequested(this);
            }
        }
    }

    @Override  // h4.A
    public void onLoadCanceled(D d0, long v, long v1, boolean z) {
        this.onLoadCanceled(((d)d0), v, v1, z);
    }

    public void onLoadCompleted(d d0, long v, long v1) {
        this.d.onChunkLoadCompleted(d0);
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        long v2 = d0.bytesLoaded();
        this.j.loadCompleted(d0.dataSpec, uri0, map0, d0.type, this.b, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v2);
        if(!this.B) {
            this.continueLoading(this.N);
            return;
        }
        ((n)this.c).onContinueLoadingRequested(this);
    }

    @Override  // h4.A
    public void onLoadCompleted(D d0, long v, long v1) {
        this.onLoadCompleted(((d)d0), v, v1);
    }

    public B onLoadError(d d0, long v, long v1, IOException iOException0, int v2) {
        B b0;
        long v3 = d0.bytesLoaded();
        h4.s s0 = (h4.s)this.h;
        long v4 = s0.getBlacklistDurationMsFor(d0.type, v1, iOException0, v2);
        boolean z = false;
        boolean z1 = Long.compare(v4, 0x8000000000000001L) == 0 ? false : this.d.maybeBlacklistTrack(d0, v4);
        if(z1) {
            if(d0 instanceof m && v3 == 0L) {
                ArrayList arrayList0 = this.m;
                if(((m)arrayList0.remove(arrayList0.size() - 1)) == d0) {
                    z = true;
                }
                a.checkState(z);
                if(arrayList0.isEmpty()) {
                    this.O = this.N;
                }
            }
            b0 = G.DONT_RETRY;
        }
        else {
            long v5 = s0.getRetryDelayMsFor(d0.type, v1, iOException0, v2);
            b0 = v5 == 0x8000000000000001L ? G.DONT_RETRY_FATAL : G.createRetryAction(false, v5);
        }
        Uri uri0 = d0.getUri();
        Map map0 = d0.getResponseHeaders();
        boolean z2 = b0.isRetry();
        this.j.loadError(d0.dataSpec, uri0, map0, d0.type, this.b, d0.trackFormat, d0.trackSelectionReason, d0.trackSelectionData, d0.startTimeUs, d0.endTimeUs, v, v1, v3, iOException0, !z2);
        if(z1) {
            if(!this.B) {
                this.continueLoading(this.N);
                return b0;
            }
            ((n)this.c).onContinueLoadingRequested(this);
        }
        return b0;
    }

    @Override  // h4.A
    public B onLoadError(D d0, long v, long v1, IOException iOException0, int v2) {
        return this.onLoadError(((d)d0), v, v1, iOException0, v2);
    }

    @Override  // h4.E
    public void onLoaderReleased() {
        t[] arr_t = this.t;
        for(int v = 0; v < arr_t.length; ++v) {
            arr_t[v].release();
        }
    }

    public void onNewExtractor() {
        this.v.clear();
    }

    public boolean onPlaylistError(Uri uri0, long v) {
        return this.d.onPlaylistError(uri0, v);
    }

    @Override  // Q3.f0
    public void onUpstreamFormatChanged(Format format0) {
        this.q.post(this.o);
    }

    public void prepareWithMasterPlaylistInfo(TrackGroup[] arr_trackGroup, int v, int[] arr_v) {
        this.G = this.c(arr_trackGroup);
        this.H = new HashSet();
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            this.H.add(this.G.get(arr_v[v1]));
        }
        this.J = v;
        this.c.getClass();
        k k0 = new k(this.c, 21);
        this.q.post(k0);
        this.B = true;
    }

    public int readData(int v, F f0, v3.e e0, boolean z) {
        if(this.g()) {
            return -3;
        }
        ArrayList arrayList0 = this.m;
        int v1 = 0;
        if(!arrayList0.isEmpty()) {
            int v2 = 0;
        alab1:
            while(v2 < arrayList0.size() - 1) {
                int v3 = ((m)arrayList0.get(v2)).uid;
                for(int v4 = 0; v4 < this.t.length; ++v4) {
                    if(this.L[v4] && this.t[v4].peekSourceId() == v3) {
                        break alab1;
                    }
                }
                ++v2;
            }
            Y.removeRange(arrayList0, 0, v2);
            m m0 = (m)arrayList0.get(0);
            Format format0 = m0.trackFormat;
            if(!format0.equals(this.E)) {
                this.j.downstreamFormatChanged(this.b, format0, m0.trackSelectionReason, m0.trackSelectionData, m0.startTimeUs);
            }
            this.E = format0;
        }
        int v5 = this.t[v].read(f0, e0, z, this.R, this.N);
        if(v5 == -5) {
            Format format1 = (Format)a.checkNotNull(f0.format);
            if(v == this.z) {
                int v6 = this.t[v].peekSourceId();
                while(v1 < arrayList0.size() && ((m)arrayList0.get(v1)).uid != v6) {
                    ++v1;
                }
                format1 = format1.copyWithManifestFormatInfo((v1 >= arrayList0.size() ? ((Format)a.checkNotNull(this.D)) : ((m)arrayList0.get(v1)).trackFormat));
            }
            f0.format = format1;
        }
        return v5;
    }

    @Override  // Q3.j0
    public void reevaluateBuffer(long v) {
    }

    public void release() {
        if(this.B) {
            t[] arr_t = this.t;
            for(int v = 0; v < arr_t.length; ++v) {
                arr_t[v].preRelease();
            }
        }
        this.i.release(this);
        this.q.removeCallbacksAndMessages(null);
        this.F = true;
        this.r.clear();
    }

    @Override  // x3.o
    public void seekMap(C c0) {
    }

    public boolean seekToUs(long v, boolean z) {
        this.N = v;
        if(this.g()) {
            this.O = v;
            return true;
        }
        if(this.A && !z) {
            int v1 = 0;
            while(v1 < this.t.length) {
                if(!this.t[v1].seekTo(v, false) && (this.M[v1] || !this.K)) {
                    goto label_11;
                }
                ++v1;
            }
            return false;
        }
    label_11:
        this.O = v;
        this.R = false;
        this.m.clear();
        G g0 = this.i;
        if(g0.isLoading()) {
            g0.cancelLoading();
            return true;
        }
        g0.clearFatalError();
        this.i();
        return true;
    }

    public boolean selectTracks(com.google.android.exoplayer2.trackselection.s[] arr_s, boolean[] arr_z, h0[] arr_h0, boolean[] arr_z1, long v, boolean z) {
        boolean z3;
        this.a();
        int v1 = this.C;
        for(int v3 = 0; v3 < arr_s.length; ++v3) {
            com.google.android.exoplayer2.source.hls.p p0 = (com.google.android.exoplayer2.source.hls.p)arr_h0[v3];
            if(p0 != null && (arr_s[v3] == null || !arr_z[v3])) {
                --this.C;
                p0.unbindSampleQueue();
                arr_h0[v3] = null;
            }
        }
        boolean z1 = z || (this.Q ? v1 == 0 : v != this.N);
        h h0 = this.d;
        com.google.android.exoplayer2.trackselection.s s0 = h0.getTrackSelection();
        boolean z2 = z1;
        com.google.android.exoplayer2.trackselection.s s1 = s0;
        for(int v4 = 0; v4 < arr_s.length; ++v4) {
            com.google.android.exoplayer2.trackselection.s s2 = arr_s[v4];
            if(s2 != null) {
                int v5 = this.G.indexOf(s2.getTrackGroup());
                if(v5 == this.J) {
                    h0.setTrackSelection(s2);
                    s1 = s2;
                }
                if(arr_h0[v4] == null) {
                    ++this.C;
                    com.google.android.exoplayer2.source.hls.p p1 = new com.google.android.exoplayer2.source.hls.p(this, v5);
                    arr_h0[v4] = p1;
                    arr_z1[v4] = true;
                    if(this.I != null) {
                        p1.bindSampleQueue();
                        if(!z2) {
                            t t0 = this.t[this.I[v5]];
                            z2 = !t0.seekTo(v, true) && t0.getReadIndex() != 0;
                        }
                    }
                }
            }
        }
        long v6 = 0L;
        ArrayList arrayList0 = this.m;
        if(this.C == 0) {
            h0.reset();
            this.E = null;
            this.P = true;
            arrayList0.clear();
            G g0 = this.i;
            if(g0.isLoading()) {
                if(this.A) {
                    t[] arr_t = this.t;
                    for(int v7 = 0; v7 < arr_t.length; ++v7) {
                        arr_t[v7].discardToEnd();
                    }
                }
                g0.cancelLoading();
            }
            else {
                this.i();
            }
        }
        else {
            if(arrayList0.isEmpty() || Y.areEqual(s1, s0)) {
                z3 = z;
            }
            else if(!this.Q) {
                if(v < 0L) {
                    v6 = -v;
                }
                m m0 = this.e();
                S3.r[] arr_r = h0.createMediaChunkIterators(m0, v);
                s1.updateSelectedTrack(v, v6, 0x8000000000000001L, this.n, arr_r);
                int v8 = h0.getTrackGroup().indexOf(m0.trackFormat);
                if(s1.getSelectedIndexInTrackGroup() == v8) {
                    z3 = z;
                    goto label_73;
                }
                goto label_68;
            }
            else {
            label_68:
                this.P = true;
                z3 = true;
                z2 = true;
            }
        label_73:
            if(z2) {
                this.seekToUs(v, z3);
                for(int v9 = 0; v9 < arr_h0.length; ++v9) {
                    if(arr_h0[v9] != null) {
                        arr_z1[v9] = true;
                    }
                }
            }
        }
        ArrayList arrayList1 = this.r;
        arrayList1.clear();
        for(int v2 = 0; v2 < arr_h0.length; ++v2) {
            h0 h00 = arr_h0[v2];
            if(h00 != null) {
                arrayList1.add(((com.google.android.exoplayer2.source.hls.p)h00));
            }
        }
        this.Q = true;
        return z2;
    }

    public void setDrmInitData(DrmInitData drmInitData0) {
        if(!Y.areEqual(this.U, drmInitData0)) {
            this.U = drmInitData0;
            for(int v = 0; true; ++v) {
                t[] arr_t = this.t;
                if(v >= arr_t.length) {
                    break;
                }
                if(this.M[v]) {
                    arr_t[v].setDrmInitData(drmInitData0);
                }
            }
        }
    }

    public void setIsTimestampMaster(boolean z) {
        this.d.setIsTimestampMaster(z);
    }

    public void setSampleOffsetUs(long v) {
        if(this.T != v) {
            this.T = v;
            t[] arr_t = this.t;
            for(int v1 = 0; v1 < arr_t.length; ++v1) {
                arr_t[v1].setSampleOffsetUs(v);
            }
        }
    }

    public int skipData(int v, long v1) {
        if(this.g()) {
            return 0;
        }
        t t0 = this.t[v];
        return !this.R || v1 <= t0.getLargestQueuedTimestampUs() ? t0.advanceTo(v1) : t0.advanceToEnd();
    }

    @Override  // x3.o
    public x3.F track(int v, int v1) {
        Set set0 = u.W;
        boolean z = set0.contains(v1);
        HashSet hashSet0 = this.v;
        SparseIntArray sparseIntArray0 = this.w;
        boolean z1 = false;
        x3.F f0 = null;
        if(z) {
            a.checkArgument(set0.contains(v1));
            int v2 = sparseIntArray0.get(v1, -1);
            if(v2 != -1) {
                if(hashSet0.add(v1)) {
                    this.u[v2] = v;
                }
                t t0 = this.u[v2] == v ? this.t[v2] : u.b(v, v1);
                f0 = t0;
            }
        }
        else {
            for(int v3 = 0; true; ++v3) {
                t[] arr_t = this.t;
                if(v3 >= arr_t.length) {
                    break;
                }
                if(this.u[v3] == v) {
                    f0 = arr_t[v3];
                    break;
                }
            }
        }
        if(f0 == null) {
            if(this.S) {
                return u.b(v, v1);
            }
            int v4 = this.t.length;
            if(v1 == 1 || v1 == 2) {
                z1 = true;
            }
            Looper looper0 = this.q.getLooper();
            f0 = new t(this.e, looper0, this.g, this.s);
            if(z1) {
                ((t)f0).setDrmInitData(this.U);
            }
            ((g0)f0).setSampleOffsetUs(this.T);
            ((g0)f0).sourceId(this.V);
            ((g0)f0).setUpstreamFormatChangeListener(this);
            int[] arr_v = Arrays.copyOf(this.u, v4 + 1);
            this.u = arr_v;
            arr_v[v4] = v;
            this.t = (t[])Y.nullSafeArrayAppend(this.t, f0);
            boolean[] arr_z = Arrays.copyOf(this.M, v4 + 1);
            this.M = arr_z;
            arr_z[v4] = z1;
            this.K |= z1;
            hashSet0.add(v1);
            sparseIntArray0.append(v1, v4);
            if(u.f(v1) > u.f(this.y)) {
                this.z = v4;
                this.y = v1;
            }
            this.L = Arrays.copyOf(this.L, v4 + 1);
        }
        if(v1 == 4) {
            if(this.x == null) {
                this.x = new s(f0, this.k);
            }
            return this.x;
        }
        return f0;
    }

    public void unbindSampleQueue(int v) {
        this.a();
        a.checkNotNull(this.I);
        int v1 = this.I[v];
        a.checkState(this.L[v1]);
        this.L[v1] = false;
    }
}

