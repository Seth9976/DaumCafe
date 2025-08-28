package com.google.android.exoplayer2.source.hls;

import S3.p;
import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import h4.i;
import h4.k;
import j4.E;
import j4.Q;
import j4.T;
import j4.Y;
import j4.a;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import x3.j;
import x3.z;

public final class m extends p {
    public static final String PRIV_TIMESTAMP_FRAME_OWNER = "com.apple.streaming.transportStreamTimestamp";
    public final i b;
    public final k c;
    public final x3.m d;
    public final int discontinuitySequenceNumber;
    public final boolean e;
    public final boolean f;
    public final Q g;
    public final boolean h;
    public final com.google.android.exoplayer2.source.hls.k i;
    public final List j;
    public final DrmInitData k;
    public final N3.i l;
    public final E m;
    public final boolean n;
    public final boolean o;
    public x3.m p;
    public final Uri playlistUrl;
    public boolean q;
    public u r;
    public int s;
    public boolean t;
    public volatile boolean u;
    public final int uid;
    public boolean v;
    public static final z w;
    public static final AtomicInteger x;

    static {
        m.w = new z();
        m.x = new AtomicInteger();
    }

    public m(com.google.android.exoplayer2.source.hls.k k0, i i0, k k1, Format format0, boolean z, i i1, k k2, boolean z1, Uri uri0, List list0, int v, Object object0, long v1, long v2, long v3, int v4, boolean z2, boolean z3, Q q0, DrmInitData drmInitData0, x3.m m0, N3.i i2, E e0, boolean z4) {
        super(i0, k1, format0, v, object0, v1, v2, v3);
        this.n = z;
        this.discontinuitySequenceNumber = v4;
        this.c = k2;
        this.b = i1;
        this.t = k2 != null;
        this.o = z1;
        this.playlistUrl = uri0;
        this.e = z3;
        this.g = q0;
        this.f = z2;
        this.i = k0;
        this.j = list0;
        this.k = drmInitData0;
        this.d = m0;
        this.l = i2;
        this.m = e0;
        this.h = z4;
        this.uid = m.x.getAndIncrement();
    }

    public final void a(i i0, k k0, boolean z) {
        k k1;
        int v1;
        if(z) {
            v1 = this.s == 0 ? 0 : 1;
            k1 = k0;
        }
        else {
            k1 = k0.subrange(((long)this.s));
            v1 = 0;
        }
        try {
            j j0 = this.c(i0, k1);
            if(v1 != 0) {
                j0.skipFully(this.s);
            }
            for(int v = 0; v == 0; v = this.p.read(j0, m.w)) {
                try {
                    if(this.u) {
                        break;
                    }
                }
                catch(Throwable throwable1) {
                    this.s = (int)(j0.getPosition() - k0.absoluteStreamPosition);
                    throw throwable1;
                }
            }
            this.s = (int)(j0.getPosition() - k0.absoluteStreamPosition);
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(i0);
            throw throwable0;
        }
        Y.closeQuietly(i0);
    }

    public static byte[] b(String s) {
        if(Y.toLowerInvariant(s).startsWith("0x")) {
            s = s.substring(2);
        }
        byte[] arr_b = new BigInteger(s, 16).toByteArray();
        byte[] arr_b1 = new byte[16];
        int v = arr_b.length <= 16 ? 0 : arr_b.length - 16;
        System.arraycopy(arr_b, v, arr_b1, 16 - arr_b.length + v, arr_b.length - v);
        return arr_b1;
    }

    public final j c(i i0, k k0) {
        long v4;
        long v = i0.open(k0);
        j j0 = new j(i0, k0.absoluteStreamPosition, v);
        if(this.p == null) {
            E e0 = this.m;
            j0.resetPeekPosition();
            try {
                j0.peekFully(e0.data, 0, 10);
            }
            catch(EOFException unused_ex) {
                goto label_28;
            }
            e0.reset(10);
            if(e0.readUnsignedInt24() == 4801587) {
                e0.skipBytes(3);
                int v1 = e0.readSynchSafeInt();
                if(v1 + 10 > e0.capacity()) {
                    byte[] arr_b = e0.data;
                    e0.reset(v1 + 10);
                    System.arraycopy(arr_b, 0, e0.data, 0, 10);
                }
                j0.peekFully(e0.data, 10, v1);
                Metadata metadata0 = this.l.decode(e0.data, v1);
                if(metadata0 != null) {
                    int v2 = metadata0.length();
                    int v3 = 0;
                    while(v3 < v2) {
                        Entry metadata$Entry0 = metadata0.get(v3);
                        if(metadata$Entry0 instanceof PrivFrame && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame)metadata$Entry0).owner)) {
                            System.arraycopy(((PrivFrame)metadata$Entry0).privateData, 0, e0.data, 0, 8);
                            e0.reset(8);
                            v4 = e0.readLong() & 0x1FFFFFFFFL;
                            goto label_29;
                        }
                        ++v3;
                    }
                }
            }
        label_28:
            v4 = 0x8000000000000001L;
        label_29:
            j0.resetPeekPosition();
            Map map0 = i0.getResponseHeaders();
            com.google.android.exoplayer2.source.hls.j j1 = ((c)this.i).createExtractor(this.d, k0.uri, this.trackFormat, this.j, this.g, map0, j0);
            this.p = j1.extractor;
            this.q = j1.isReusable;
            if(j1.isPackedAudioExtractor) {
                this.r.setSampleOffsetUs((v4 == 0x8000000000000001L ? this.startTimeUs : this.g.adjustTsTimestamp(v4)));
            }
            else {
                this.r.setSampleOffsetUs(0L);
            }
            this.r.onNewExtractor();
            this.p.init(this.r);
        }
        this.r.setDrmInitData(this.k);
        return j0;
    }

    @Override  // S3.p
    public void cancelLoad() {
        this.u = true;
    }

    public static m createInstance(com.google.android.exoplayer2.source.hls.k k0, i i0, Format format0, long v, V3.j j0, int v1, Uri uri0, List list0, int v2, Object object0, boolean z, x x0, m m0, byte[] arr_b, byte[] arr_b1) {
        x3.m m1;
        boolean z3;
        N3.i i5;
        E e0;
        boolean z1;
        k k3;
        i i4;
        i i2;
        V3.i i1 = (V3.i)j0.segments.get(v1);
        k k1 = new k(T.resolveToUri(j0.baseUri, i1.url), i1.byterangeOffset, i1.byterangeLength, null);
        byte[] arr_b2 = arr_b == null ? m.b(((String)a.checkNotNull(i1.encryptionIV))) : null;
        if(arr_b == null) {
            i2 = i0;
        }
        else {
            a.checkNotNull(arr_b2);
            i2 = new com.google.android.exoplayer2.source.hls.a(i0, arr_b, arr_b2);
        }
        V3.i i3 = i1.initializationSegment;
        if(i3 == null) {
            i4 = null;
            k3 = null;
            z1 = false;
        }
        else {
            byte[] arr_b3 = arr_b1 == null ? m.b(((String)a.checkNotNull(i3.encryptionIV))) : null;
            k k2 = new k(T.resolveToUri(j0.baseUri, i3.url), i3.byterangeOffset, i3.byterangeLength, null);
            if(arr_b1 != null) {
                a.checkNotNull(arr_b3);
                i0 = new com.google.android.exoplayer2.source.hls.a(i0, arr_b1, arr_b3);
            }
            i4 = i0;
            k3 = k2;
            z1 = arr_b1 != null;
        }
        long v3 = v + i1.relativeStartTimeUs;
        long v4 = v3 + i1.durationUs;
        int v5 = j0.discontinuitySequence + i1.relativeDiscontinuitySequence;
        if(m0 == null) {
            i5 = new N3.i();
            e0 = new E(10);
            m1 = null;
            z3 = false;
        }
        else {
            boolean z2 = !uri0.equals(m0.playlistUrl) || !m0.v;
            e0 = m0.m;
            i5 = m0.l;
            z3 = z2;
            m1 = !m0.q || m0.discontinuitySequenceNumber != v5 || z2 ? null : m0.p;
        }
        Q q0 = x0.getAdjuster(v5);
        return new m(k0, i2, k1, format0, arr_b != null, i4, k3, z1, uri0, list0, v2, object0, v3, v4, j0.mediaSequence + ((long)v1), v5, i1.hasGapTag, z, q0, i1.drmInitData, m1, i5, e0, z3);
    }

    public void init(u u0) {
        this.r = u0;
        u0.init(this.uid, this.h);
    }

    @Override  // S3.p
    public boolean isLoadCompleted() {
        return this.v;
    }

    @Override  // S3.p
    public void load() {
        a.checkNotNull(this.r);
        if(this.p == null) {
            x3.m m0 = this.d;
            if(m0 != null) {
                this.p = m0;
                this.q = true;
                this.t = false;
            }
        }
        if(this.t) {
            a.checkNotNull(this.b);
            a.checkNotNull(this.c);
            this.a(this.b, this.c, this.o);
            this.s = 0;
            this.t = false;
        }
        if(!this.u) {
            if(!this.f) {
                Q q0 = this.g;
                if(!this.e) {
                    q0.waitUntilInitialized();
                }
                else if(q0.getFirstSampleTimestampUs() == 0x7FFFFFFFFFFFFFFFL) {
                    q0.setFirstSampleTimestampUs(this.startTimeUs);
                }
                this.a(this.a, this.dataSpec, this.n);
            }
            this.v = true;
        }
    }
}

