package com.google.android.exoplayer2.source.hls;

import V3.d;
import V3.j;
import V3.r;
import android.net.Uri;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.s;
import h4.N;
import h4.i;
import j4.T;
import j4.Y;
import j4.a;
import java.util.List;

public final class h {
    public final k a;
    public final i b;
    public final i c;
    public final x d;
    public final Uri[] e;
    public final Format[] f;
    public final r g;
    public final TrackGroup h;
    public final List i;
    public final FullSegmentEncryptionKeyCache j;
    public boolean k;
    public byte[] l;
    public BehindLiveWindowException m;
    public Uri n;
    public boolean o;
    public s p;
    public long q;
    public boolean r;

    public h(k k0, r r0, Uri[] arr_uri, Format[] arr_format, com.google.android.exoplayer2.source.hls.i i0, N n0, x x0, List list0) {
        super();
        this.a = k0;
        this.g = r0;
        this.e = arr_uri;
        this.f = arr_format;
        this.d = x0;
        this.i = list0;
        this.j = new FullSegmentEncryptionKeyCache(4);
        this.l = Y.EMPTY_BYTE_ARRAY;
        this.q = 0x8000000000000001L;
        i i1 = ((b)i0).createDataSource(1);
        this.b = i1;
        if(n0 != null) {
            i1.addTransferListener(n0);
        }
        this.c = ((b)i0).createDataSource(3);
        this.h = new TrackGroup(arr_format);
        int[] arr_v = new int[arr_uri.length];
        for(int v = 0; v < arr_uri.length; ++v) {
            arr_v[v] = v;
        }
        this.p = new g(this.h, arr_v);
    }

    public final long a(m m0, boolean z, j j0, long v, long v1) {
        if(m0 != null && !z) {
            return m0.getNextChunkIndex();
        }
        long v2 = j0.durationUs + v;
        if(m0 != null && !this.o) {
            v1 = m0.startTimeUs;
        }
        if(!j0.hasEndTag && v1 >= v2) {
            return j0.mediaSequence + ((long)j0.segments.size());
        }
        Long long0 = (long)(v1 - v);
        return !((d)this.g).isLive() || m0 == null ? ((long)Y.binarySearchFloor(j0.segments, long0, true, true)) + j0.mediaSequence : ((long)Y.binarySearchFloor(j0.segments, long0, true, false)) + j0.mediaSequence;
    }

    public final com.google.android.exoplayer2.source.hls.d b(Uri uri0, int v) {
        if(uri0 == null) {
            return null;
        }
        FullSegmentEncryptionKeyCache fullSegmentEncryptionKeyCache0 = this.j;
        byte[] arr_b = fullSegmentEncryptionKeyCache0.remove(uri0);
        if(arr_b != null) {
            fullSegmentEncryptionKeyCache0.put(uri0, arr_b);
            return null;
        }
        h4.k k0 = new h4.k(uri0, 0L, -1L, null, 1);
        Format format0 = this.f[v];
        int v1 = this.p.getSelectionReason();
        Object object0 = this.p.getSelectionData();
        return new com.google.android.exoplayer2.source.hls.d(this.c, k0, format0, v1, object0, this.l);
    }

    public S3.r[] createMediaChunkIterators(m m0, long v) {
        int v1 = m0 == null ? -1 : this.h.indexOf(m0.trackFormat);
        int v2 = this.p.length();
        S3.r[] arr_r = new S3.r[v2];
        for(int v3 = 0; v3 < v2; ++v3) {
            int v4 = this.p.getIndexInTrackGroup(v3);
            Uri uri0 = this.e[v4];
            r r0 = this.g;
            if(((d)r0).isSnapshotValid(uri0)) {
                j j0 = ((d)r0).getPlaylistSnapshot(uri0, false);
                a.checkNotNull(j0);
                long v5 = ((d)r0).getInitialStartTimeUs();
                long v6 = j0.startTimeUs - v5;
                long v7 = this.a(m0, v4 != v1, j0, v6, v);
                long v8 = j0.mediaSequence;
                arr_r[v3] = v7 < v8 ? S3.r.EMPTY : new f(j0, v6, ((int)(v7 - v8)));
            }
            else {
                arr_r[v3] = S3.r.EMPTY;
            }
        }
        return arr_r;
    }

    public void getNextChunk(long v, long v1, List list0, boolean z, e e0) {
        Uri uri4;
        int v16;
        Uri uri2;
        int v12;
        long v11;
        j j2;
        long v7;
        m m0 = list0.isEmpty() ? null : ((m)j0.l(1, list0));
        int v2 = m0 == null ? -1 : this.h.indexOf(m0.trackFormat);
        long v3 = v1 - v;
        long v4 = 0x8000000000000001L;
        long v5 = this.q == 0x8000000000000001L ? 0x8000000000000001L : this.q - v;
        if(m0 == null || this.o) {
            v7 = v5;
        }
        else {
            long v6 = m0.getDurationUs();
            v3 = Math.max(0L, v3 - v6);
            v7 = v5 == 0x8000000000000001L ? 0x8000000000000001L : Math.max(0L, v5 - v6);
        }
        S3.r[] arr_r = this.createMediaChunkIterators(m0, v1);
        this.p.updateSelectedTrack(v, v3, v7, list0, arr_r);
        int v8 = this.p.getSelectedIndexInTrackGroup();
        boolean z1 = v2 != v8;
        Uri[] arr_uri = this.e;
        Uri uri0 = arr_uri[v8];
        d d0 = (d)this.g;
        if(!d0.isSnapshotValid(uri0)) {
            e0.playlistUrl = uri0;
            this.r &= uri0.equals(this.n);
            this.n = uri0;
            return;
        }
        j j0 = d0.getPlaylistSnapshot(uri0, true);
        a.checkNotNull(j0);
        this.o = j0.hasIndependentSegments;
        if(!j0.hasEndTag) {
            v4 = j0.getEndTimeUs() - d0.getInitialStartTimeUs();
        }
        this.q = v4;
        long v9 = j0.startTimeUs - d0.getInitialStartTimeUs();
        long v10 = this.a(m0, z1, j0, v9, v1);
        if(v10 >= j0.mediaSequence || m0 == null || !z1) {
            v12 = v8;
            uri2 = uri0;
            j2 = j0;
            v11 = v9;
        }
        else {
            Uri uri1 = arr_uri[v2];
            j j1 = d0.getPlaylistSnapshot(uri1, true);
            a.checkNotNull(j1);
            j2 = j1;
            v11 = j1.startTimeUs - d0.getInitialStartTimeUs();
            v12 = v2;
            uri2 = uri1;
            v10 = m0.getNextChunkIndex();
        }
        long v13 = j2.mediaSequence;
        if(v10 < v13) {
            this.m = new BehindLiveWindowException();
            return;
        }
        int v14 = (int)(v10 - v13);
        int v15 = j2.segments.size();
        if(v14 >= v15) {
            if(j2.hasEndTag) {
                if(!z && v15 != 0) {
                    v16 = v15 - 1;
                    goto label_66;
                }
                e0.endOfStream = true;
                return;
            }
            e0.playlistUrl = uri2;
            this.r &= uri2.equals(this.n);
            this.n = uri2;
            return;
        }
        else {
            v16 = v14;
        }
    label_66:
        this.r = false;
        Uri uri3 = null;
        this.n = null;
        V3.i i0 = (V3.i)j2.segments.get(v16);
        V3.i i1 = i0.initializationSegment;
        if(i1 == null) {
            uri4 = null;
        }
        else {
            String s = i1.fullSegmentEncryptionKeyUri;
            uri4 = s == null ? null : T.resolveToUri(j2.baseUri, s);
        }
        com.google.android.exoplayer2.source.hls.d d1 = this.b(uri4, v12);
        e0.chunk = d1;
        if(d1 != null) {
            return;
        }
        String s1 = i0.fullSegmentEncryptionKeyUri;
        if(s1 != null) {
            uri3 = T.resolveToUri(j2.baseUri, s1);
        }
        com.google.android.exoplayer2.source.hls.d d2 = this.b(uri3, v12);
        e0.chunk = d2;
        if(d2 != null) {
            return;
        }
        Format format0 = this.f[v12];
        int v17 = this.p.getSelectionReason();
        Object object0 = this.p.getSelectionData();
        boolean z2 = this.k;
        byte[] arr_b = this.j.get(uri3);
        byte[] arr_b1 = this.j.get(uri4);
        e0.chunk = m.createInstance(this.a, this.b, format0, v11, j2, v16, uri2, this.i, v17, object0, z2, this.d, m0, arr_b, arr_b1);
    }

    public TrackGroup getTrackGroup() {
        return this.h;
    }

    public s getTrackSelection() {
        return this.p;
    }

    public boolean maybeBlacklistTrack(S3.d d0, long v) {
        return this.p.blacklist(this.p.indexOf(this.h.indexOf(d0.trackFormat)), v);
    }

    public void maybeThrowError() {
        BehindLiveWindowException behindLiveWindowException0 = this.m;
        if(behindLiveWindowException0 != null) {
            throw behindLiveWindowException0;
        }
        Uri uri0 = this.n;
        if(uri0 != null && this.r) {
            ((d)this.g).maybeThrowPlaylistRefreshError(uri0);
        }
    }

    public void onChunkLoadCompleted(S3.d d0) {
        if(d0 instanceof com.google.android.exoplayer2.source.hls.d) {
            this.l = ((com.google.android.exoplayer2.source.hls.d)d0).getDataHolder();
            byte[] arr_b = (byte[])a.checkNotNull(((com.google.android.exoplayer2.source.hls.d)d0).getResult());
            this.j.put(((com.google.android.exoplayer2.source.hls.d)d0).dataSpec.uri, arr_b);
        }
    }

    public boolean onPlaylistError(Uri uri0, long v) {
        int v1;
        for(v1 = 0; true; ++v1) {
            Uri[] arr_uri = this.e;
            if(v1 >= arr_uri.length) {
                v1 = -1;
                break;
            }
            if(arr_uri[v1].equals(uri0)) {
                break;
            }
        }
        if(v1 == -1) {
            return true;
        }
        int v2 = this.p.indexOf(v1);
        if(v2 == -1) {
            return true;
        }
        boolean z = this.r;
        this.r = uri0.equals(this.n) | z;
        return v == 0x8000000000000001L || this.p.blacklist(v2, v);
    }

    public void reset() {
        this.m = null;
    }

    public void setIsTimestampMaster(boolean z) {
        this.k = z;
    }

    public void setTrackSelection(s s0) {
        this.p = s0;
    }
}

