package com.google.android.exoplayer2.source.hls;

import Q3.B;
import Q3.C;
import Q3.M;
import Q3.h0;
import Q3.j0;
import Q3.j;
import V3.d;
import V3.f;
import V3.g;
import V3.p;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.s;
import h4.N;
import h4.b;
import h4.z;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r3.b0;

public final class n implements C, p, r {
    public final k b;
    public final V3.r c;
    public final i d;
    public final N e;
    public final w3.p f;
    public final z g;
    public final M h;
    public final b i;
    public final IdentityHashMap j;
    public final x k;
    public final j l;
    public final boolean m;
    public final int n;
    public final boolean o;
    public B p;
    public int q;
    public TrackGroupArray r;
    public u[] s;
    public u[] t;
    public int[][] u;
    public j0 v;
    public boolean w;

    public n(k k0, V3.r r0, i i0, N n0, w3.p p0, z z0, M m0, b b0, j j0, boolean z1, int v, boolean z2) {
        super();
        this.b = k0;
        this.c = r0;
        this.d = i0;
        this.e = n0;
        this.f = p0;
        this.g = z0;
        this.h = m0;
        this.i = b0;
        this.l = j0;
        this.m = z1;
        this.n = v;
        this.o = z2;
        this.v = ((Q3.r)j0).createCompositeSequenceableLoader(new j0[0]);
        this.j = new IdentityHashMap();
        this.k = new x();
        this.s = new u[0];
        this.t = new u[0];
        this.u = new int[0][];
        m0.mediaPeriodCreated();
    }

    public final u a(int v, Uri[] arr_uri, Format[] arr_format, Format format0, List list0, Map map0, long v1) {
        return new u(v, this, new h(this.b, this.c, arr_uri, arr_format, this.d, this.e, this.k, list0), map0, this.i, v1, format0, this.f, this.g, this.h, this.n);
    }

    public static Format b(Format format0, Format format1, boolean z) {
        String s2;
        String s1;
        int v3;
        int v2;
        int v1;
        Metadata metadata0;
        String s;
        String s5;
        int v6;
        int v5;
        int v4;
        Metadata metadata1;
        String s4;
        String s3;
        int v = -1;
        if(format1 == null) {
            s = Y.getCodecsOfType(format0.codecs, 1);
            metadata0 = format0.metadata;
            if(z) {
                v1 = format0.channelCount;
                v2 = format0.selectionFlags;
                v3 = format0.roleFlags;
                s1 = format0.language;
                s2 = format0.label;
            label_18:
                s3 = s2;
                s4 = s;
                metadata1 = metadata0;
                v4 = v1;
                v5 = v2;
                v6 = v3;
                s5 = s1;
            }
            else {
                v4 = -1;
                s4 = s;
                metadata1 = metadata0;
                v5 = 0;
                v6 = 0;
                s3 = null;
                s5 = null;
            }
        }
        else {
            s = format1.codecs;
            metadata0 = format1.metadata;
            v1 = format1.channelCount;
            v2 = format1.selectionFlags;
            v3 = format1.roleFlags;
            s1 = format1.language;
            s2 = format1.label;
            goto label_18;
        }
        String s6 = j4.z.getMediaMimeType(s4);
        if(z) {
            v = format0.bitrate;
        }
        return Format.createAudioContainerFormat(format0.id, s3, format0.containerMimeType, s6, s4, metadata1, v, v4, -1, null, v5, v6, s5);
    }

    @Override  // Q3.C
    public boolean continueLoading(long v) {
        if(this.r == null) {
            u[] arr_u = this.s;
            for(int v1 = 0; v1 < arr_u.length; ++v1) {
                arr_u[v1].continuePreparing();
            }
            return false;
        }
        return this.v.continueLoading(v);
    }

    @Override  // Q3.C
    public void discardBuffer(long v, boolean z) {
        u[] arr_u = this.t;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            arr_u[v1].discardBuffer(v, z);
        }
    }

    @Override  // Q3.C
    public long getAdjustedSeekPositionUs(long v, b0 b00) {
        return v;
    }

    @Override  // Q3.C
    public long getBufferedPositionUs() {
        return this.v.getBufferedPositionUs();
    }

    @Override  // Q3.C
    public long getNextLoadPositionUs() {
        return this.v.getNextLoadPositionUs();
    }

    @Override  // Q3.C
    public List getStreamKeys(List list0) {
        int v2;
        TrackGroupArray trackGroupArray0;
        int[] arr_v;
        V3.h h0 = (V3.h)a.checkNotNull(((d)this.c).getMasterPlaylist());
        boolean z = h0.variants.isEmpty();
        int v = this.s.length;
        int v1 = h0.subtitles.size();
        if(z) {
            arr_v = new int[0];
            trackGroupArray0 = TrackGroupArray.EMPTY;
            v2 = 0;
        }
        else {
            u u0 = this.s[0];
            arr_v = this.u[0];
            trackGroupArray0 = u0.getTrackGroups();
            v2 = u0.getPrimaryTrackGroupIndex();
        }
        List list1 = new ArrayList();
        boolean z1 = false;
        boolean z2 = false;
        Iterator iterator0 = list0.iterator();
    label_17:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            s s0 = (s)object0;
            TrackGroup trackGroup0 = s0.getTrackGroup();
            int v3 = trackGroupArray0.indexOf(trackGroup0);
            if(v3 == -1) {
                int v5 = !z;
                while(true) {
                    u[] arr_u = this.s;
                    if(v5 >= arr_u.length) {
                        continue label_17;
                    }
                    if(arr_u[v5].getTrackGroups().indexOf(trackGroup0) != -1) {
                        break;
                    }
                    ++v5;
                }
                int v6 = v5 >= v - v1 ? 2 : 1;
                int[] arr_v1 = this.u[v5];
                for(int v7 = 0; v7 < s0.length(); ++v7) {
                    ((ArrayList)list1).add(new StreamKey(v6, arr_v1[s0.getIndexInTrackGroup(v7)]));
                }
            }
            else if(v3 == v2) {
                for(int v4 = 0; v4 < s0.length(); ++v4) {
                    ((ArrayList)list1).add(new StreamKey(0, arr_v[s0.getIndexInTrackGroup(v4)]));
                }
                z2 = true;
            }
            else {
                z1 = true;
            }
        }
        if(z1 && !z2) {
            int v8 = arr_v[0];
            int v9 = ((g)h0.variants.get(v8)).format.bitrate;
            for(int v10 = 1; v10 < arr_v.length; ++v10) {
                int v11 = ((g)h0.variants.get(arr_v[v10])).format.bitrate;
                if(v11 < v9) {
                    v8 = arr_v[v10];
                    v9 = v11;
                }
            }
            ((ArrayList)list1).add(new StreamKey(0, v8));
        }
        return list1;
    }

    @Override  // Q3.C
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray)a.checkNotNull(this.r);
    }

    @Override  // Q3.C
    public boolean isLoading() {
        return this.v.isLoading();
    }

    @Override  // Q3.C
    public void maybeThrowPrepareError() {
        u[] arr_u = this.s;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].maybeThrowPrepareError();
        }
    }

    @Override  // com.google.android.exoplayer2.source.hls.r
    public void onContinueLoadingRequested(j0 j00) {
        this.onContinueLoadingRequested(((u)j00));
    }

    public void onContinueLoadingRequested(u u0) {
        this.p.onContinueLoadingRequested(this);
    }

    @Override  // V3.p
    public void onPlaylistChanged() {
        this.p.onContinueLoadingRequested(this);
    }

    @Override  // V3.p
    public boolean onPlaylistError(Uri uri0, long v) {
        u[] arr_u = this.s;
        boolean z = true;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            z &= arr_u[v1].onPlaylistError(uri0, v);
        }
        this.p.onContinueLoadingRequested(this);
        return z;
    }

    @Override  // com.google.android.exoplayer2.source.hls.r
    public void onPlaylistRefreshRequired(Uri uri0) {
        ((d)this.c).refreshPlaylist(uri0);
    }

    @Override  // com.google.android.exoplayer2.source.hls.r
    public void onPrepared() {
        int v = this.q - 1;
        this.q = v;
        if(v > 0) {
            return;
        }
        u[] arr_u = this.s;
        int v2 = 0;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            v2 += arr_u[v1].getTrackGroups().length;
        }
        TrackGroup[] arr_trackGroup = new TrackGroup[v2];
        u[] arr_u1 = this.s;
        for(int v3 = 0; v3 < arr_u1.length; ++v3) {
            u u0 = arr_u1[v3];
            int v5 = u0.getTrackGroups().length;
            int v6 = 0;
            for(int v4 = 0; v6 < v5; ++v4) {
                arr_trackGroup[v4] = u0.getTrackGroups().get(v6);
                ++v6;
            }
        }
        this.r = new TrackGroupArray(arr_trackGroup);
        this.p.onPrepared(this);
    }

    @Override  // Q3.C
    public void prepare(B b0, long v) {
        ArrayList arrayList10;
        ArrayList arrayList9;
        ArrayList arrayList5;
        List list4;
        Map map1;
        ArrayList arrayList4;
        u u1;
        List list3;
        boolean z2;
        int v11;
        boolean z1;
        int v8;
        int v7;
        Map map0;
        this.p = b0;
        ((d)this.c).addListener(this);
        Object object0 = a.checkNotNull(((d)this.c).getMasterPlaylist());
        if(this.o) {
            List list0 = ((V3.h)object0).sessionKeyDrmInitData;
            ArrayList arrayList0 = new ArrayList(list0);
            map0 = new HashMap();
            int v1 = 0;
            while(v1 < arrayList0.size()) {
                DrmInitData drmInitData0 = (DrmInitData)list0.get(v1);
                String s = drmInitData0.schemeType;
                ++v1;
                int v2 = v1;
                while(v2 < arrayList0.size()) {
                    DrmInitData drmInitData1 = (DrmInitData)arrayList0.get(v2);
                    if(TextUtils.equals(drmInitData1.schemeType, s)) {
                        drmInitData0 = drmInitData0.merge(drmInitData1);
                        arrayList0.remove(v2);
                    }
                    else {
                        ++v2;
                    }
                }
                ((HashMap)map0).put(s, drmInitData0);
            }
        }
        else {
            map0 = Collections.emptyMap();
        }
        List list1 = ((V3.h)object0).audios;
        List list2 = ((V3.h)object0).subtitles;
        this.q = 0;
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.m;
        if(((V3.h)object0).variants.isEmpty()) {
            z2 = z;
            arrayList4 = arrayList2;
            map1 = map0;
            list4 = list1;
            list3 = list2;
            arrayList5 = arrayList1;
        }
        else {
            int v3 = ((V3.h)object0).variants.size();
            int[] arr_v = new int[v3];
            int v5 = 0;
            int v6 = 0;
            for(int v4 = 0; v4 < ((V3.h)object0).variants.size(); ++v4) {
                Format format0 = ((g)((V3.h)object0).variants.get(v4)).format;
                if(format0.height > 0 || Y.getCodecsOfType(format0.codecs, 2) != null) {
                    arr_v[v4] = 2;
                    ++v5;
                }
                else if(Y.getCodecsOfType(format0.codecs, 1) == null) {
                    arr_v[v4] = -1;
                }
                else {
                    arr_v[v4] = 1;
                    ++v6;
                }
            }
            if(v5 > 0) {
                v7 = v5;
                v8 = 1;
                z1 = false;
            }
            else if(v6 < v3) {
                v7 = v3 - v6;
                v8 = 0;
                z1 = true;
            }
            else {
                v7 = v3;
                v8 = 0;
                z1 = false;
            }
            Uri[] arr_uri = new Uri[v7];
            Format[] arr_format = new Format[v7];
            int[] arr_v1 = new int[v7];
            int v9 = 0;
            int v10 = 0;
            while(v9 < ((V3.h)object0).variants.size()) {
                if(v8 == 0) {
                    v11 = 0;
                }
                else {
                    v11 = v8;
                    if(arr_v[v9] != 2) {
                        goto label_80;
                    }
                }
                if(!z1 || arr_v[v9] != 1) {
                    g g0 = (g)((V3.h)object0).variants.get(v9);
                    arr_uri[v10] = g0.url;
                    arr_format[v10] = g0.format;
                    arr_v1[v10] = v9;
                    ++v10;
                }
            label_80:
                ++v9;
                v8 = v11;
            }
            String s1 = arr_format[0].codecs;
            z2 = z;
            list3 = list2;
            u u0 = this.a(0, arr_uri, arr_format, ((V3.h)object0).muxedAudioFormat, ((V3.h)object0).muxedCaptionFormats, map0, v);
            arrayList1.add(u0);
            arrayList2.add(arr_v1);
            if(!z2 || s1 == null) {
                arrayList4 = arrayList2;
                map1 = map0;
                list4 = list1;
                arrayList5 = arrayList1;
            }
            else {
                boolean z3 = Y.getCodecsOfType(s1, 2) != null;
                boolean z4 = Y.getCodecsOfType(s1, 1) != null;
                ArrayList arrayList3 = new ArrayList();
                if(z3) {
                    Format[] arr_format1 = new Format[v7];
                    for(int v12 = 0; v12 < v7; ++v12) {
                        Format format1 = arr_format[v12];
                        String s2 = Y.getCodecsOfType(format1.codecs, 2);
                        String s3 = j4.z.getMediaMimeType(s2);
                        arr_format1[v12] = Format.createVideoContainerFormat(format1.id, format1.label, format1.containerMimeType, s3, s2, format1.metadata, format1.bitrate, format1.width, format1.height, format1.frameRate, null, format1.selectionFlags, format1.roleFlags);
                    }
                    u1 = u0;
                    arrayList4 = arrayList2;
                    map1 = map0;
                    list4 = list1;
                    arrayList5 = arrayList1;
                    arrayList3.add(new TrackGroup(arr_format1));
                    if(z4 && (((V3.h)object0).muxedAudioFormat != null || ((V3.h)object0).audios.isEmpty())) {
                        arrayList3.add(new TrackGroup(new Format[]{n.b(arr_format[0], ((V3.h)object0).muxedAudioFormat, false)}));
                    }
                    List list5 = ((V3.h)object0).muxedCaptionFormats;
                    if(list5 != null) {
                        for(int v13 = 0; v13 < list5.size(); ++v13) {
                            arrayList3.add(new TrackGroup(new Format[]{((Format)list5.get(v13))}));
                        }
                    }
                    goto label_132;
                }
                else {
                    u1 = u0;
                    arrayList4 = arrayList2;
                    map1 = map0;
                    list4 = list1;
                    arrayList5 = arrayList1;
                    if(!z4) {
                        throw new IllegalArgumentException("Unexpected codecs attribute: " + s1);
                    }
                    Format[] arr_format2 = new Format[v7];
                    for(int v14 = 0; v14 < v7; ++v14) {
                        arr_format2[v14] = n.b(arr_format[v14], ((V3.h)object0).muxedAudioFormat, true);
                    }
                    arrayList3.add(new TrackGroup(arr_format2));
                label_132:
                    TrackGroup trackGroup0 = new TrackGroup(new Format[]{Format.createSampleFormat("ID3", "application/id3", null, -1, null)});
                    arrayList3.add(trackGroup0);
                    u1.prepareWithMasterPlaylistInfo(((TrackGroup[])arrayList3.toArray(new TrackGroup[0])), 0, new int[]{arrayList3.indexOf(trackGroup0)});
                }
            }
        }
        ArrayList arrayList6 = new ArrayList(list4.size());
        ArrayList arrayList7 = new ArrayList(list4.size());
        ArrayList arrayList8 = new ArrayList(list4.size());
        HashSet hashSet0 = new HashSet();
        int v15 = 0;
        while(v15 < list4.size()) {
            String s4 = ((f)list4.get(v15)).name;
            if(hashSet0.add(s4)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                int v16 = 1;
                for(int v17 = 0; v17 < list4.size(); ++v17) {
                    if(Y.areEqual(s4, ((f)list4.get(v17)).name)) {
                        f f0 = (f)list4.get(v17);
                        arrayList8.add(v17);
                        arrayList6.add(f0.url);
                        arrayList7.add(f0.format);
                        v16 &= (f0.format.codecs == null ? 0 : 1);
                    }
                }
                u u2 = this.a(1, ((Uri[])arrayList6.toArray(new Uri[0])), ((Format[])arrayList7.toArray(new Format[0])), null, Collections.emptyList(), map1, v);
                arrayList10 = arrayList4;
                arrayList10.add(Y.toArray(arrayList8));
                arrayList9 = arrayList5;
                arrayList9.add(u2);
                if(z2 && v16 != 0) {
                    u2.prepareWithMasterPlaylistInfo(new TrackGroup[]{new TrackGroup(((Format[])arrayList7.toArray(new Format[0])))}, 0, new int[0]);
                }
            }
            else {
                arrayList9 = arrayList5;
                arrayList10 = arrayList4;
            }
            ++v15;
            arrayList4 = arrayList10;
            arrayList5 = arrayList9;
        }
        for(int v18 = 0; v18 < list3.size(); ++v18) {
            Object object1 = list3.get(v18);
            List list6 = Collections.emptyList();
            u u3 = this.a(3, new Uri[]{((f)object1).url}, new Format[]{((f)object1).format}, null, list6, map1, v);
            arrayList4.add(new int[]{v18});
            arrayList5.add(u3);
            u3.prepareWithMasterPlaylistInfo(new TrackGroup[]{new TrackGroup(new Format[]{((f)object1).format})}, 0, new int[0]);
        }
        this.s = (u[])arrayList5.toArray(new u[0]);
        this.u = (int[][])arrayList4.toArray(new int[0][]);
        this.q = this.s.length;
        this.s[0].setIsTimestampMaster(true);
        u[] arr_u = this.s;
        for(int v19 = 0; v19 < arr_u.length; ++v19) {
            arr_u[v19].continuePreparing();
        }
        this.t = this.s;
    }

    @Override  // Q3.C
    public long readDiscontinuity() {
        if(!this.w) {
            this.h.readingStarted();
            this.w = true;
        }
        return 0x8000000000000001L;
    }

    @Override  // Q3.C
    public void reevaluateBuffer(long v) {
        this.v.reevaluateBuffer(v);
    }

    public void release() {
        ((d)this.c).removeListener(this);
        u[] arr_u = this.s;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].release();
        }
        this.p = null;
        this.h.mediaPeriodReleased();
    }

    @Override  // Q3.C
    public long seekToUs(long v) {
        u[] arr_u = this.t;
        if(arr_u.length > 0) {
            boolean z = arr_u[0].seekToUs(v, false);
            for(int v1 = 1; true; ++v1) {
                u[] arr_u1 = this.t;
                if(v1 >= arr_u1.length) {
                    break;
                }
                arr_u1[v1].seekToUs(v, z);
            }
            if(z) {
                this.k.reset();
            }
        }
        return v;
    }

    @Override  // Q3.C
    public long selectTracks(s[] arr_s, boolean[] arr_z, h0[] arr_h0, boolean[] arr_z1, long v) {
        u[] arr_u2;
        IdentityHashMap identityHashMap0;
        int[] arr_v = new int[arr_s.length];
        int[] arr_v1 = new int[arr_s.length];
        for(int v1 = 0; true; ++v1) {
            identityHashMap0 = this.j;
            if(v1 >= arr_s.length) {
                break;
            }
            h0 h00 = arr_h0[v1];
            arr_v[v1] = h00 == null ? -1 : ((int)(((Integer)identityHashMap0.get(h00))));
            arr_v1[v1] = -1;
            s s0 = arr_s[v1];
            if(s0 != null) {
                TrackGroup trackGroup0 = s0.getTrackGroup();
                for(int v2 = 0; true; ++v2) {
                    u[] arr_u = this.s;
                    if(v2 >= arr_u.length) {
                        break;
                    }
                    if(arr_u[v2].getTrackGroups().indexOf(trackGroup0) != -1) {
                        arr_v1[v1] = v2;
                        break;
                    }
                }
            }
        }
        identityHashMap0.clear();
        h0[] arr_h01 = new h0[arr_s.length];
        h0[] arr_h02 = new h0[arr_s.length];
        s[] arr_s1 = new s[arr_s.length];
        u[] arr_u1 = new u[this.s.length];
        int v3 = 0;
        int v4 = 0;
        boolean z = false;
        while(v4 < this.s.length) {
            for(int v5 = 0; true; ++v5) {
                s s1 = null;
                if(v5 >= arr_s.length) {
                    break;
                }
                arr_h02[v5] = arr_v[v5] == v4 ? arr_h0[v5] : null;
                if(arr_v1[v5] == v4) {
                    s1 = arr_s[v5];
                }
                arr_s1[v5] = s1;
            }
            u u0 = this.s[v4];
            u u1 = u0;
            int v6 = v3;
            int v7 = v4;
            boolean z1 = u0.selectTracks(arr_s1, arr_z, arr_h02, arr_z1, v, z);
            boolean z2 = false;
            for(int v8 = 0; true; ++v8) {
                boolean z3 = true;
                if(v8 >= arr_s.length) {
                    break;
                }
                h0 h01 = arr_h02[v8];
                if(arr_v1[v8] == v7) {
                    a.checkNotNull(h01);
                    arr_h01[v8] = h01;
                    identityHashMap0.put(h01, v7);
                    z2 = true;
                }
                else if(arr_v[v8] == v7) {
                    if(h01 != null) {
                        z3 = false;
                    }
                    a.checkState(z3);
                }
            }
            if(z2) {
                arr_u1[v3] = u1;
                ++v3;
                if(v6 == 0) {
                    u1.setIsTimestampMaster(true);
                    if(z1) {
                        arr_u2 = arr_u1;
                        this.k.reset();
                        z = true;
                    }
                    else {
                        arr_u2 = arr_u1;
                        if(this.t.length == 0 || u1 != this.t[0]) {
                            this.k.reset();
                            z = true;
                        }
                    }
                }
                else {
                    arr_u2 = arr_u1;
                    u1.setIsTimestampMaster(false);
                }
            }
            else {
                arr_u2 = arr_u1;
            }
            v4 = v7 + 1;
            arr_u1 = arr_u2;
        }
        System.arraycopy(arr_h01, 0, arr_h0, 0, arr_s.length);
        u[] arr_u3 = (u[])Y.nullSafeArrayCopy(arr_u1, v3);
        this.t = arr_u3;
        this.v = ((Q3.r)this.l).createCompositeSequenceableLoader(arr_u3);
        return v;
    }
}

