package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import h4.d;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import r3.C;
import r3.Z;

public final class m extends p {
    public final r d;
    public final AtomicReference e;
    public boolean f;
    public static final int[] g;

    static {
        m.g = new int[0];
    }

    @Deprecated
    public m() {
        this(new c());
    }

    public m(Context context0) {
        this(context0, new c());
    }

    public m(Context context0, r r0) {
        this(DefaultTrackSelector.Parameters.getDefaults(context0), r0);
    }

    public m(DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0, r r0) {
        super();
        this.d = r0;
        this.e = new AtomicReference(defaultTrackSelector$Parameters0);
    }

    @Deprecated
    public m(r r0) {
        this(DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT, r0);
    }

    @Deprecated
    public m(d d0) {
        this(new c(d0));
    }

    @Override  // com.google.android.exoplayer2.trackselection.p
    public final Pair a(o o0, int[][][] arr3_v, int[] arr_v) {
        int v83;
        String s5;
        int v68;
        DefaultTrackSelector.Parameters defaultTrackSelector$Parameters3;
        TrackGroupArray trackGroupArray3;
        String s6;
        int[][] arr2_v5;
        TrackGroupArray trackGroupArray5;
        int v57;
        q q1;
        int[] arr_v7;
        Pair pair0;
        String s3;
        int v49;
        int v48;
        DefaultTrackSelector.Parameters defaultTrackSelector$Parameters1;
        int v47;
        TrackGroup trackGroup5;
        int v36;
        o o2;
        int v33;
        TrackGroup trackGroup3;
        q q0;
        int[] arr_v3;
        int[][] arr2_v1;
        int v22;
        String s;
        int v16;
        int v14;
        int v12;
        int[] arr_v1;
        o o1 = o0;
        DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0 = (DefaultTrackSelector.Parameters)this.e.get();
        int v = o0.getRendererCount();
        int v1 = o0.getRendererCount();
        q[] arr_q = new q[v1];
        int v2 = 0;
        boolean z = false;
        int v3 = 0;
        while(true) {
            arr_v1 = m.g;
            if(v2 >= v1) {
                break;
            }
            if(2 == o1.getRendererType(v2)) {
                if(z) {
                    v12 = v1;
                    v14 = v3;
                    o2 = o0;
                    v36 = v2;
                }
                else {
                    TrackGroupArray trackGroupArray0 = o1.getTrackGroups(v2);
                    int[][] arr2_v = arr3_v[v2];
                    int v4 = arr_v[v2];
                    if(defaultTrackSelector$Parameters0.forceHighestSupportedBitrate || defaultTrackSelector$Parameters0.forceLowestBitrate) {
                    label_89:
                        v12 = v1;
                        v16 = v2;
                        v14 = v3;
                        arr2_v1 = arr2_v;
                        q0 = null;
                    }
                    else {
                        int v5 = defaultTrackSelector$Parameters0.allowVideoNonSeamlessAdaptiveness ? 24 : 16;
                        int v6 = !defaultTrackSelector$Parameters0.allowVideoMixedMimeTypeAdaptiveness || (v4 & v5) == 0 ? 0 : 1;
                        int v7 = 0;
                        while(true) {
                            if(v7 >= trackGroupArray0.length) {
                                goto label_89;
                            }
                            TrackGroup trackGroup0 = trackGroupArray0.get(v7);
                            int[] arr_v2 = arr2_v[v7];
                            int v8 = defaultTrackSelector$Parameters0.maxVideoWidth;
                            int v9 = defaultTrackSelector$Parameters0.maxVideoHeight;
                            int v10 = defaultTrackSelector$Parameters0.maxVideoFrameRate;
                            int v11 = defaultTrackSelector$Parameters0.maxVideoBitrate;
                            v12 = v1;
                            int v13 = defaultTrackSelector$Parameters0.viewportWidth;
                            v14 = v3;
                            int v15 = defaultTrackSelector$Parameters0.viewportHeight;
                            boolean z1 = defaultTrackSelector$Parameters0.viewportOrientationMayChange;
                            v16 = v2;
                            if(trackGroup0.length >= 2) {
                                ArrayList arrayList0 = m.e(trackGroup0, v13, v15, z1);
                                if(arrayList0.size() >= 2) {
                                    if(v6 == 0) {
                                        HashSet hashSet0 = new HashSet();
                                        int v18 = 0;
                                        s = null;
                                        for(int v17 = 0; v17 < arrayList0.size(); ++v17) {
                                            String s1 = trackGroup0.getFormat(((int)(((Integer)arrayList0.get(v17))))).sampleMimeType;
                                            if(hashSet0.add(s1)) {
                                                int v20 = 0;
                                                for(int v19 = 0; v19 < arrayList0.size(); ++v19) {
                                                    int v21 = (int)(((Integer)arrayList0.get(v19)));
                                                    if(m.h(trackGroup0.getFormat(v21), s1, arr_v2[v21], v5, v8, v9, v10, v11)) {
                                                        ++v20;
                                                    }
                                                }
                                                if(v20 > v18) {
                                                    s = s1;
                                                    v18 = v20;
                                                }
                                            }
                                        }
                                        v22 = 0;
                                        arr2_v1 = arr2_v;
                                    }
                                    else {
                                        v22 = v6;
                                        arr2_v1 = arr2_v;
                                        s = null;
                                    }
                                    for(int v23 = arrayList0.size() - 1; v23 >= 0; --v23) {
                                        int v24 = (int)(((Integer)arrayList0.get(v23)));
                                        if(!m.h(trackGroup0.getFormat(v24), s, arr_v2[v24], v5, v8, v9, v10, v11)) {
                                            arrayList0.remove(v23);
                                        }
                                    }
                                    if(arrayList0.size() >= 2) {
                                        arr_v3 = Y.toArray(arrayList0);
                                        goto label_79;
                                    }
                                }
                                else {
                                    v22 = v6;
                                    arr2_v1 = arr2_v;
                                }
                            }
                            else {
                                v22 = v6;
                                arr2_v1 = arr2_v;
                            }
                            arr_v3 = arr_v1;
                        label_79:
                            if(arr_v3.length > 0) {
                                q0 = new q(trackGroup0, arr_v3);
                                break;
                            }
                            ++v7;
                            v1 = v12;
                            v3 = v14;
                            v2 = v16;
                            v6 = v22;
                            arr2_v = arr2_v1;
                        }
                    }
                    if(q0 == null) {
                        int v25 = -1;
                        int v26 = -1;
                        TrackGroup trackGroup1 = null;
                        int v27 = 0;
                        int v28 = 0;
                        int v29 = 0;
                        while(v27 < trackGroupArray0.length) {
                            TrackGroup trackGroup2 = trackGroupArray0.get(v27);
                            ArrayList arrayList1 = m.e(trackGroup2, defaultTrackSelector$Parameters0.viewportWidth, defaultTrackSelector$Parameters0.viewportHeight, defaultTrackSelector$Parameters0.viewportOrientationMayChange);
                            int[] arr_v4 = arr2_v1[v27];
                            int v30 = 0;
                            while(v30 < trackGroup2.length) {
                                Format format0 = trackGroup2.getFormat(v30);
                                if((format0.roleFlags & 0x4000) != 0 || !m.f(arr_v4[v30], defaultTrackSelector$Parameters0.exceedRendererCapabilitiesIfNecessary)) {
                                    trackGroup3 = trackGroup1;
                                    v33 = v28;
                                }
                                else {
                                    boolean z2 = arrayList1.contains(v30) && (format0.width == -1 || format0.width <= defaultTrackSelector$Parameters0.maxVideoWidth) && (format0.height == -1 || format0.height <= defaultTrackSelector$Parameters0.maxVideoHeight) && (format0.frameRate == -1.0f || format0.frameRate <= ((float)defaultTrackSelector$Parameters0.maxVideoFrameRate)) && (format0.bitrate == -1 || format0.bitrate <= defaultTrackSelector$Parameters0.maxVideoBitrate);
                                    if(!z2 && !defaultTrackSelector$Parameters0.exceedVideoConstraintsIfNecessary) {
                                        trackGroup3 = trackGroup1;
                                        v33 = v28;
                                    }
                                    else {
                                        int v31 = z2 ? 2 : 1;
                                        trackGroup3 = trackGroup1;
                                        boolean z3 = m.f(arr_v4[v30], false);
                                        if(z3) {
                                            v31 += 1000;
                                        }
                                        boolean z4 = v31 > v29;
                                        if(v31 == v29) {
                                            int v32 = m.c(format0.bitrate, v25);
                                            v33 = v28;
                                            if(!defaultTrackSelector$Parameters0.forceLowestBitrate || v32 == 0) {
                                                int v34 = format0.getPixelCount();
                                                int v35 = v34 == v26 ? m.c(format0.bitrate, v25) : m.c(v34, v26);
                                                if(!z3 || !z2) {
                                                    if(v35 < 0) {
                                                        z4 = true;
                                                        goto label_135;
                                                    }
                                                }
                                                else if(v35 > 0) {
                                                    z4 = true;
                                                    goto label_135;
                                                }
                                            }
                                            else if(v32 < 0) {
                                                z4 = true;
                                                goto label_135;
                                            }
                                            z4 = false;
                                        }
                                        else {
                                            v33 = v28;
                                        }
                                    label_135:
                                        if(z4) {
                                            v25 = format0.bitrate;
                                            v26 = format0.getPixelCount();
                                            trackGroup1 = trackGroup2;
                                            v28 = v30;
                                            v29 = v31;
                                            goto label_149;
                                        }
                                    }
                                }
                                trackGroup1 = trackGroup3;
                                v28 = v33;
                            label_149:
                                ++v30;
                            }
                            ++v27;
                        }
                        q0 = trackGroup1 == null ? null : new q(trackGroup1, new int[]{v28});
                    }
                    arr_q[v16] = q0;
                    z = q0 != null;
                    o2 = o0;
                    v36 = v16;
                }
                v3 = v14 | (o2.getTrackGroups(v36).length <= 0 ? 0 : 1);
            }
            else {
                o2 = o1;
                v12 = v1;
                v36 = v2;
            }
            v2 = v36 + 1;
            o1 = o2;
            v1 = v12;
        }
        o o3 = o1;
        int v37 = v1;
        int v38 = -1;
        int v39 = 0;
        h h0 = null;
        String s2 = null;
        while(v39 < v37) {
            if(1 == o3.getRendererType(v39)) {
                boolean z5 = this.f || v3 == 0;
                TrackGroupArray trackGroupArray1 = o3.getTrackGroups(v39);
                int[][] arr2_v2 = arr3_v[v39];
                int v40 = arr_v[v39];
                int v41 = -1;
                int v42 = -1;
                h h1 = null;
                int v43 = 0;
                while(v43 < trackGroupArray1.length) {
                    TrackGroup trackGroup4 = trackGroupArray1.get(v43);
                    int[] arr_v5 = arr2_v2[v43];
                    int v44 = v41;
                    int v45 = v42;
                    int v46 = 0;
                    while(v46 < trackGroup4.length) {
                        if(m.f(arr_v5[v46], defaultTrackSelector$Parameters0.exceedRendererCapabilitiesIfNecessary)) {
                            trackGroup5 = trackGroup4;
                            h h2 = new h(trackGroup4.getFormat(v46), defaultTrackSelector$Parameters0, arr_v5[v46]);
                            if((h2.isWithinConstraints || defaultTrackSelector$Parameters0.exceedAudioConstraintsIfNecessary) && (h1 == null || h2.compareTo(h1) > 0)) {
                                v45 = v46;
                                h1 = h2;
                                v44 = v43;
                            }
                        }
                        else {
                            trackGroup5 = trackGroup4;
                        }
                        ++v46;
                        trackGroup4 = trackGroup5;
                    }
                    ++v43;
                    v41 = v44;
                    v42 = v45;
                }
                if(v41 == -1) {
                    v47 = v38;
                    defaultTrackSelector$Parameters1 = defaultTrackSelector$Parameters0;
                    v48 = v39;
                    v49 = v37;
                    s3 = s2;
                    pair0 = null;
                }
                else {
                    TrackGroup trackGroup6 = trackGroupArray1.get(v41);
                    if(defaultTrackSelector$Parameters0.forceHighestSupportedBitrate || defaultTrackSelector$Parameters0.forceLowestBitrate || !z5) {
                        v47 = v38;
                        defaultTrackSelector$Parameters1 = defaultTrackSelector$Parameters0;
                        v48 = v39;
                        v49 = v37;
                        s3 = s2;
                    }
                    else {
                        int[] arr_v6 = arr2_v2[v41];
                        int v50 = defaultTrackSelector$Parameters0.maxAudioBitrate;
                        boolean z6 = defaultTrackSelector$Parameters0.allowAudioMixedMimeTypeAdaptiveness;
                        boolean z7 = defaultTrackSelector$Parameters0.allowAudioMixedSampleRateAdaptiveness;
                        boolean z8 = defaultTrackSelector$Parameters0.allowAudioMixedChannelCountAdaptiveness;
                        HashSet hashSet1 = new HashSet();
                        defaultTrackSelector$Parameters1 = defaultTrackSelector$Parameters0;
                        s3 = s2;
                        int v51 = 0;
                        Object object0 = null;
                        for(int v52 = 0; v52 < trackGroup6.length; ++v52) {
                            Format format1 = trackGroup6.getFormat(v52);
                            g g0 = new g(format1.channelCount, format1.sampleRate, format1.sampleMimeType);
                            if(hashSet1.add(g0)) {
                                int v54 = 0;
                                for(int v53 = 0; v53 < trackGroup6.length; ++v53) {
                                    if(m.g(trackGroup6.getFormat(v53), arr_v6[v53], g0, v50, z6, z7, z8)) {
                                        ++v54;
                                    }
                                }
                                if(v54 > v51) {
                                    v51 = v54;
                                    object0 = g0;
                                }
                            }
                        }
                        v47 = v38;
                        v48 = v39;
                        v49 = v37;
                        if(v51 > 1) {
                            a.checkNotNull(object0);
                            arr_v7 = new int[v51];
                            int v56 = 0;
                            for(int v55 = 0; v55 < trackGroup6.length; ++v55) {
                                if(m.g(trackGroup6.getFormat(v55), arr_v6[v55], ((g)object0), v50, z6, z7, z8)) {
                                    arr_v7[v56] = v55;
                                    ++v56;
                                }
                            }
                        }
                        else {
                            arr_v7 = arr_v1;
                        }
                        if(arr_v7.length > 0) {
                            q1 = new q(trackGroup6, arr_v7);
                            goto label_273;
                        }
                    }
                    q1 = null;
                label_273:
                    if(q1 == null) {
                        q1 = new q(trackGroup6, new int[]{v42});
                    }
                    pair0 = Pair.create(q1, a.checkNotNull(h1));
                }
                if(pair0 != null && (h0 == null || ((h)pair0.second).compareTo(h0) > 0)) {
                    if(v47 != -1) {
                        arr_q[v47] = null;
                    }
                    q q2 = (q)pair0.first;
                    arr_q[v48] = q2;
                    Format format2 = q2.group.getFormat(q2.tracks[0]);
                    h0 = (h)pair0.second;
                    s2 = format2.language;
                    v38 = v48;
                    goto label_295;
                }
                else {
                    v57 = v47;
                    goto label_293;
                }
                goto label_288;
            }
            else {
            label_288:
                defaultTrackSelector$Parameters1 = defaultTrackSelector$Parameters0;
                v48 = v39;
                v49 = v37;
                s3 = s2;
                v57 = v38;
            }
        label_293:
            v38 = v57;
            s2 = s3;
        label_295:
            v39 = v48 + 1;
            o3 = o0;
            defaultTrackSelector$Parameters0 = defaultTrackSelector$Parameters1;
            v37 = v49;
        }
        DefaultTrackSelector.Parameters defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters0;
        String s4 = s2;
        int v58 = v37;
        l l0 = null;
        int v59 = 0;
        int v60 = -1;
        while(v59 < v58) {
            switch(o0.getRendererType(v59)) {
                case 1: 
                case 2: {
                    s5 = s4;
                    defaultTrackSelector$Parameters3 = defaultTrackSelector$Parameters2;
                    v68 = v58;
                    break;
                }
                case 3: {
                    defaultTrackSelector$Parameters3 = defaultTrackSelector$Parameters2;
                    v68 = v58;
                    TrackGroupArray trackGroupArray4 = o0.getTrackGroups(v59);
                    int[][] arr2_v4 = arr3_v[v59];
                    int v69 = 0;
                    int v70 = -1;
                    TrackGroup trackGroup10 = null;
                    Object object1;
                    for(object1 = null; v69 < trackGroupArray4.length; object1 = object2) {
                        TrackGroup trackGroup11 = trackGroupArray4.get(v69);
                        int[] arr_v9 = arr2_v4[v69];
                        Object object2 = object1;
                        TrackGroup trackGroup12 = trackGroup10;
                        int v71 = v70;
                        int v72 = 0;
                        while(v72 < trackGroup11.length) {
                            if(m.f(arr_v9[v72], defaultTrackSelector$Parameters3.exceedRendererCapabilitiesIfNecessary)) {
                                trackGroupArray5 = trackGroupArray4;
                                arr2_v5 = arr2_v4;
                                s6 = s4;
                                l l1 = new l(trackGroup11.getFormat(v72), defaultTrackSelector$Parameters3, arr_v9[v72], s6);
                                if(l1.isWithinConstraints && (object2 == null || l1.compareTo(((l)object2)) > 0)) {
                                    v71 = v72;
                                    trackGroup12 = trackGroup11;
                                    object2 = l1;
                                }
                            }
                            else {
                                trackGroupArray5 = trackGroupArray4;
                                arr2_v5 = arr2_v4;
                                s6 = s4;
                            }
                            ++v72;
                            trackGroupArray4 = trackGroupArray5;
                            s4 = s6;
                            arr2_v4 = arr2_v5;
                        }
                        ++v69;
                        v70 = v71;
                        trackGroup10 = trackGroup12;
                    }
                    s5 = s4;
                    Pair pair1 = trackGroup10 == null ? null : Pair.create(new q(trackGroup10, new int[]{v70}), a.checkNotNull(object1));
                    if(pair1 != null && (l0 == null || ((l)pair1.second).compareTo(l0) > 0)) {
                        if(v60 != -1) {
                            arr_q[v60] = null;
                        }
                        arr_q[v59] = (q)pair1.first;
                        l0 = (l)pair1.second;
                        v60 = v59;
                    }
                    break;
                }
                default: {
                    TrackGroupArray trackGroupArray2 = o0.getTrackGroups(v59);
                    int[][] arr2_v3 = arr3_v[v59];
                    int v61 = 0;
                    int v62 = 0;
                    int v63 = 0;
                    TrackGroup trackGroup7;
                    for(trackGroup7 = null; v61 < trackGroupArray2.length; trackGroup7 = trackGroup9) {
                        TrackGroup trackGroup8 = trackGroupArray2.get(v61);
                        int[] arr_v8 = arr2_v3[v61];
                        TrackGroup trackGroup9 = trackGroup7;
                        int v64 = v63;
                        int v65 = v62;
                        int v66 = 0;
                        while(v66 < trackGroup8.length) {
                            if(m.f(arr_v8[v66], defaultTrackSelector$Parameters2.exceedRendererCapabilitiesIfNecessary)) {
                                int v67 = (trackGroup8.getFormat(v66).selectionFlags & 1) == 0 ? 1 : 2;
                                trackGroupArray3 = trackGroupArray2;
                                if(m.f(arr_v8[v66], false)) {
                                    v67 += 1000;
                                }
                                if(v67 > v64) {
                                    v64 = v67;
                                    v65 = v66;
                                    trackGroup9 = trackGroup8;
                                }
                            }
                            else {
                                trackGroupArray3 = trackGroupArray2;
                            }
                            ++v66;
                            trackGroupArray2 = trackGroupArray3;
                        }
                        ++v61;
                        v62 = v65;
                        v63 = v64;
                    }
                    defaultTrackSelector$Parameters3 = defaultTrackSelector$Parameters2;
                    v68 = v58;
                    arr_q[v59] = trackGroup7 == null ? null : new q(trackGroup7, new int[]{v62});
                    s5 = s4;
                }
            }
            ++v59;
            s4 = s5;
            v58 = v68;
            defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters3;
        }
        for(int v73 = 0; v73 < v; ++v73) {
            if(defaultTrackSelector$Parameters2.getRendererDisabled(v73)) {
                arr_q[v73] = null;
            }
            else {
                TrackGroupArray trackGroupArray6 = o0.getTrackGroups(v73);
                if(defaultTrackSelector$Parameters2.hasSelectionOverride(v73, trackGroupArray6)) {
                    DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0 = defaultTrackSelector$Parameters2.getSelectionOverride(v73, trackGroupArray6);
                    arr_q[v73] = defaultTrackSelector$SelectionOverride0 == null ? null : new q(trackGroupArray6.get(defaultTrackSelector$SelectionOverride0.groupIndex), defaultTrackSelector$SelectionOverride0.tracks, defaultTrackSelector$SelectionOverride0.reason, defaultTrackSelector$SelectionOverride0.data);
                }
            }
        }
        d d0 = (d)a.checkNotNull(this.b);
        s[] arr_s = this.d.createTrackSelections(arr_q, d0);
        Z[] arr_z = new Z[v];
        for(int v74 = 0; v74 < v; ++v74) {
            arr_z[v74] = defaultTrackSelector$Parameters2.getRendererDisabled(v74) || o0.getRendererType(v74) != 6 && arr_s[v74] == null ? null : Z.DEFAULT;
        }
        int v75 = defaultTrackSelector$Parameters2.tunnelingAudioSessionId;
        if(v75 != 0) {
            int v77 = -1;
            int v78 = -1;
        alab1:
            for(int v76 = 0; true; ++v76) {
                int v79 = 1;
                if(v76 >= o0.getRendererCount()) {
                    break;
                }
                int v80 = o0.getRendererType(v76);
                s s7 = arr_s[v76];
                if((v80 == 1 || v80 == 2) && s7 != null) {
                    int[][] arr2_v6 = arr3_v[v76];
                    int v81 = o0.getTrackGroups(v76).indexOf(s7.getTrackGroup());
                    int v82 = 0;
                    while(true) {
                        v83 = 1;
                        if(v82 >= s7.length()) {
                            break;
                        }
                        int[] arr_v10 = arr2_v6[v81];
                        if(r3.Y.getTunnelingSupport(arr_v10[s7.getIndexInTrackGroup(v82)]) != 0x20) {
                            continue alab1;
                        }
                        ++v82;
                    }
                    if(v80 != 1) {
                        if(v78 == -1) {
                            v78 = v76;
                            continue;
                        }
                    }
                    else if(v77 == -1) {
                        v77 = v76;
                        continue;
                    }
                    v79 = 0;
                    break;
                }
            }
            if(v77 == -1 || v78 == -1) {
                v83 = 0;
            }
            if((v79 & v83) != 0) {
                Z z9 = new Z(v75);
                arr_z[v77] = z9;
                arr_z[v78] = z9;
            }
        }
        return Pair.create(arr_z, arr_s);
    }

    public static int b(int v, int v1) {
        if(v > v1) {
            return 1;
        }
        return v1 <= v ? 0 : -1;
    }

    public j buildUponParameters() {
        return this.getParameters().buildUpon();
    }

    public static int c(int v, int v1) {
        if(v == -1) {
            return v1 == -1 ? 0 : -1;
        }
        return v1 == -1 ? 1 : v - v1;
    }

    @Deprecated
    public final void clearSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        this.setParameters(this.buildUponParameters().clearSelectionOverride(v, trackGroupArray0));
    }

    @Deprecated
    public final void clearSelectionOverrides() {
        this.setParameters(this.buildUponParameters().clearSelectionOverrides());
    }

    @Deprecated
    public final void clearSelectionOverrides(int v) {
        this.setParameters(this.buildUponParameters().clearSelectionOverrides(v));
    }

    public static int d(Format format0, String s, boolean z) {
        if(!TextUtils.isEmpty(s) && s.equals(format0.language)) {
            return 4;
        }
        String s1 = m.i(s);
        String s2 = m.i(format0.language);
        if(s2 != null && s1 != null) {
            if(!s2.startsWith(s1) && !s1.startsWith(s2)) {
                return Y.splitAtFirst(s2, "-")[0].equals(Y.splitAtFirst(s1, "-")[0]) ? 2 : 0;
            }
            return 3;
        }
        return !z || s2 != null ? 0 : 1;
    }

    public static ArrayList e(TrackGroup trackGroup0, int v, int v1, boolean z) {
        int v9;
        int v8;
        ArrayList arrayList0 = new ArrayList(trackGroup0.length);
        for(int v2 = 0; v2 < trackGroup0.length; ++v2) {
            arrayList0.add(v2);
        }
        if(v != 0x7FFFFFFF && v1 != 0x7FFFFFFF) {
            int v4 = 0x7FFFFFFF;
            for(int v3 = 0; true; ++v3) {
                int v5 = 1;
                if(v3 >= trackGroup0.length) {
                    break;
                }
                Format format0 = trackGroup0.getFormat(v3);
                int v6 = format0.width;
                if(v6 > 0) {
                    int v7 = format0.height;
                    if(v7 > 0) {
                        if(z) {
                            if(v <= v1) {
                                v5 = 0;
                            }
                            if((v6 <= v7 ? 0 : 1) != v5) {
                                v8 = v;
                                v9 = v1;
                            }
                        }
                        else {
                            v9 = v;
                            v8 = v1;
                        }
                        int v10 = v6 * v8;
                        int v11 = v7 * v9;
                        Point point0 = v10 < v11 ? new Point((v10 + v7 - 1) / v7, v8) : new Point(v9, (v11 + v6 - 1) / v6);
                        int v12 = format0.width * format0.height;
                        if(format0.width >= ((int)(((float)point0.x) * 0.98f)) && format0.height >= ((int)(((float)point0.y) * 0.98f)) && v12 < v4) {
                            v4 = v12;
                        }
                    }
                }
            }
            if(v4 != 0x7FFFFFFF) {
                for(int v13 = arrayList0.size() - 1; v13 >= 0; --v13) {
                    int v14 = trackGroup0.getFormat(((int)(((Integer)arrayList0.get(v13))))).getPixelCount();
                    if(v14 == -1 || v14 > v4) {
                        arrayList0.remove(v13);
                    }
                }
            }
        }
        return arrayList0;
    }

    public void experimental_allowMultipleAdaptiveSelections() {
        this.f = true;
    }

    public static boolean f(int v, boolean z) {
        return (v & 7) == 4 || z && (v & 7) == 3;
    }

    // 去混淆评级： 中等(60)
    public static boolean g(Format format0, int v, g g0, int v1, boolean z, boolean z1, boolean z2) {
        return m.f(v, false) && (format0.bitrate == -1 || format0.bitrate <= v1) && (z2 || format0.channelCount != -1 && format0.channelCount == g0.channelCount) && (z || format0.sampleMimeType != null && TextUtils.equals(format0.sampleMimeType, g0.mimeType)) && (z1 || format0.sampleRate != -1 && format0.sampleRate == g0.sampleRate);
    }

    public DefaultTrackSelector.Parameters getParameters() {
        return (DefaultTrackSelector.Parameters)this.e.get();
    }

    @Deprecated
    public final boolean getRendererDisabled(int v) {
        return this.getParameters().getRendererDisabled(v);
    }

    @Deprecated
    public final DefaultTrackSelector.SelectionOverride getSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        return this.getParameters().getSelectionOverride(v, trackGroupArray0);
    }

    // 去混淆评级： 中等(60)
    public static boolean h(Format format0, String s, int v, int v1, int v2, int v3, int v4, int v5) {
        return (format0.roleFlags & 0x4000) == 0 ? m.f(v, false) && (v & v1) != 0 && (s == null || Y.areEqual(format0.sampleMimeType, s)) && (format0.width == -1 || format0.width <= v2) && (format0.height == -1 || format0.height <= v3) && (format0.frameRate == -1.0f || format0.frameRate <= ((float)v4)) && (format0.bitrate == -1 || format0.bitrate <= v5) : false;
    }

    @Deprecated
    public final boolean hasSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        return this.getParameters().hasSelectionOverride(v, trackGroupArray0);
    }

    // 去混淆评级： 低(20)
    public static String i(String s) {
        return !TextUtils.isEmpty(s) && !TextUtils.equals(s, "und") ? s : null;
    }

    public void setParameters(DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0) {
        a.checkNotNull(defaultTrackSelector$Parameters0);
        if(!((DefaultTrackSelector.Parameters)this.e.getAndSet(defaultTrackSelector$Parameters0)).equals(defaultTrackSelector$Parameters0)) {
            w w0 = this.a;
            if(w0 != null) {
                ((C)w0).onTrackSelectionsInvalidated();
            }
        }
    }

    public void setParameters(j j0) {
        this.setParameters(j0.build());
    }

    @Deprecated
    public final void setRendererDisabled(int v, boolean z) {
        this.setParameters(this.buildUponParameters().setRendererDisabled(v, z));
    }

    @Deprecated
    public final void setSelectionOverride(int v, TrackGroupArray trackGroupArray0, DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0) {
        this.setParameters(this.buildUponParameters().setSelectionOverride(v, trackGroupArray0, defaultTrackSelector$SelectionOverride0));
    }

    @Deprecated
    public void setTunnelingAudioSessionId(int v) {
        this.setParameters(this.buildUponParameters().setTunnelingAudioSessionId(v));
    }
}

