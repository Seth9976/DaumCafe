package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.source.TrackGroupArray;
import j4.Y;
import java.util.HashMap;
import java.util.Map;

public final class j extends v {
    public final SparseBooleanArray A;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public final SparseArray z;

    @Deprecated
    public j() {
        super();
        this.a();
        this.z = new SparseArray();
        this.A = new SparseBooleanArray();
    }

    public j(Context context0) {
        super(context0);
        this.a();
        this.z = new SparseArray();
        this.A = new SparseBooleanArray();
        this.setViewportSizeToPhysicalDisplaySize(context0, true);
    }

    public j(DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0) {
        super(defaultTrackSelector$Parameters0);
        this.f = defaultTrackSelector$Parameters0.maxVideoWidth;
        this.g = defaultTrackSelector$Parameters0.maxVideoHeight;
        this.h = defaultTrackSelector$Parameters0.maxVideoFrameRate;
        this.i = defaultTrackSelector$Parameters0.maxVideoBitrate;
        this.j = defaultTrackSelector$Parameters0.exceedVideoConstraintsIfNecessary;
        this.k = defaultTrackSelector$Parameters0.allowVideoMixedMimeTypeAdaptiveness;
        this.l = defaultTrackSelector$Parameters0.allowVideoNonSeamlessAdaptiveness;
        this.m = defaultTrackSelector$Parameters0.viewportWidth;
        this.n = defaultTrackSelector$Parameters0.viewportHeight;
        this.o = defaultTrackSelector$Parameters0.viewportOrientationMayChange;
        this.p = defaultTrackSelector$Parameters0.maxAudioChannelCount;
        this.q = defaultTrackSelector$Parameters0.maxAudioBitrate;
        this.r = defaultTrackSelector$Parameters0.exceedAudioConstraintsIfNecessary;
        this.s = defaultTrackSelector$Parameters0.allowAudioMixedMimeTypeAdaptiveness;
        this.t = defaultTrackSelector$Parameters0.allowAudioMixedSampleRateAdaptiveness;
        this.u = defaultTrackSelector$Parameters0.allowAudioMixedChannelCountAdaptiveness;
        this.v = defaultTrackSelector$Parameters0.forceLowestBitrate;
        this.w = defaultTrackSelector$Parameters0.forceHighestSupportedBitrate;
        this.x = defaultTrackSelector$Parameters0.exceedRendererCapabilitiesIfNecessary;
        this.y = defaultTrackSelector$Parameters0.tunnelingAudioSessionId;
        SparseArray sparseArray0 = new SparseArray();
        for(int v = 0; true; ++v) {
            SparseArray sparseArray1 = defaultTrackSelector$Parameters0.b;
            if(v >= sparseArray1.size()) {
                break;
            }
            sparseArray0.put(sparseArray1.keyAt(v), new HashMap(((Map)sparseArray1.valueAt(v))));
        }
        this.z = sparseArray0;
        this.A = defaultTrackSelector$Parameters0.c.clone();
    }

    public final void a() {
        this.f = 0x7FFFFFFF;
        this.g = 0x7FFFFFFF;
        this.h = 0x7FFFFFFF;
        this.i = 0x7FFFFFFF;
        this.j = true;
        this.k = false;
        this.l = true;
        this.m = 0x7FFFFFFF;
        this.n = 0x7FFFFFFF;
        this.o = true;
        this.p = 0x7FFFFFFF;
        this.q = 0x7FFFFFFF;
        this.r = true;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = 0;
    }

    public DefaultTrackSelector.Parameters build() {
        return new DefaultTrackSelector.Parameters(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.a, this.p, this.q, this.r, this.s, this.t, this.u, this.b, this.c, this.d, this.e, this.v, this.w, this.x, this.y, this.z, this.A);
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public TrackSelectionParameters build() {
        return this.build();
    }

    public final j clearSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        SparseArray sparseArray0 = this.z;
        Map map0 = (Map)sparseArray0.get(v);
        if(map0 != null && map0.containsKey(trackGroupArray0)) {
            map0.remove(trackGroupArray0);
            if(map0.isEmpty()) {
                sparseArray0.remove(v);
            }
        }
        return this;
    }

    public final j clearSelectionOverrides() {
        SparseArray sparseArray0 = this.z;
        if(sparseArray0.size() == 0) {
            return this;
        }
        sparseArray0.clear();
        return this;
    }

    public final j clearSelectionOverrides(int v) {
        SparseArray sparseArray0 = this.z;
        Map map0 = (Map)sparseArray0.get(v);
        if(map0 != null && !map0.isEmpty()) {
            sparseArray0.remove(v);
        }
        return this;
    }

    public j clearVideoSizeConstraints() {
        return this.setMaxVideoSize(0x7FFFFFFF, 0x7FFFFFFF);
    }

    public j clearViewportSizeConstraints() {
        return this.setViewportSize(0x7FFFFFFF, 0x7FFFFFFF, true);
    }

    public j setAllowAudioMixedChannelCountAdaptiveness(boolean z) {
        this.u = z;
        return this;
    }

    public j setAllowAudioMixedMimeTypeAdaptiveness(boolean z) {
        this.s = z;
        return this;
    }

    public j setAllowAudioMixedSampleRateAdaptiveness(boolean z) {
        this.t = z;
        return this;
    }

    @Deprecated
    public j setAllowMixedMimeAdaptiveness(boolean z) {
        this.setAllowAudioMixedMimeTypeAdaptiveness(z);
        this.setAllowVideoMixedMimeTypeAdaptiveness(z);
        return this;
    }

    @Deprecated
    public j setAllowNonSeamlessAdaptiveness(boolean z) {
        return this.setAllowVideoNonSeamlessAdaptiveness(z);
    }

    public j setAllowVideoMixedMimeTypeAdaptiveness(boolean z) {
        this.k = z;
        return this;
    }

    public j setAllowVideoNonSeamlessAdaptiveness(boolean z) {
        this.l = z;
        return this;
    }

    public j setDisabledTextTrackSelectionFlags(int v) {
        super.setDisabledTextTrackSelectionFlags(v);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setDisabledTextTrackSelectionFlags(int v) {
        return this.setDisabledTextTrackSelectionFlags(v);
    }

    public j setExceedAudioConstraintsIfNecessary(boolean z) {
        this.r = z;
        return this;
    }

    public j setExceedRendererCapabilitiesIfNecessary(boolean z) {
        this.x = z;
        return this;
    }

    public j setExceedVideoConstraintsIfNecessary(boolean z) {
        this.j = z;
        return this;
    }

    public j setForceHighestSupportedBitrate(boolean z) {
        this.w = z;
        return this;
    }

    public j setForceLowestBitrate(boolean z) {
        this.v = z;
        return this;
    }

    public j setMaxAudioBitrate(int v) {
        this.q = v;
        return this;
    }

    public j setMaxAudioChannelCount(int v) {
        this.p = v;
        return this;
    }

    public j setMaxVideoBitrate(int v) {
        this.i = v;
        return this;
    }

    public j setMaxVideoFrameRate(int v) {
        this.h = v;
        return this;
    }

    public j setMaxVideoSize(int v, int v1) {
        this.f = v;
        this.g = v1;
        return this;
    }

    public j setMaxVideoSizeSd() {
        return this.setMaxVideoSize(0x4FF, 0x2CF);
    }

    public j setPreferredAudioLanguage(String s) {
        super.setPreferredAudioLanguage(s);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setPreferredAudioLanguage(String s) {
        return this.setPreferredAudioLanguage(s);
    }

    public j setPreferredTextLanguage(String s) {
        super.setPreferredTextLanguage(s);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setPreferredTextLanguage(String s) {
        return this.setPreferredTextLanguage(s);
    }

    public j setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context0) {
        super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context0);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context0) {
        return this.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context0);
    }

    public j setPreferredTextRoleFlags(int v) {
        super.setPreferredTextRoleFlags(v);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setPreferredTextRoleFlags(int v) {
        return this.setPreferredTextRoleFlags(v);
    }

    public final j setRendererDisabled(int v, boolean z) {
        SparseBooleanArray sparseBooleanArray0 = this.A;
        if(sparseBooleanArray0.get(v) == z) {
            return this;
        }
        if(z) {
            sparseBooleanArray0.put(v, true);
            return this;
        }
        sparseBooleanArray0.delete(v);
        return this;
    }

    public j setSelectUndeterminedTextLanguage(boolean z) {
        super.setSelectUndeterminedTextLanguage(z);
        return this;
    }

    @Override  // com.google.android.exoplayer2.trackselection.v
    public v setSelectUndeterminedTextLanguage(boolean z) {
        return this.setSelectUndeterminedTextLanguage(z);
    }

    public final j setSelectionOverride(int v, TrackGroupArray trackGroupArray0, DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0) {
        SparseArray sparseArray0 = this.z;
        Map map0 = (Map)sparseArray0.get(v);
        if(map0 == null) {
            map0 = new HashMap();
            sparseArray0.put(v, map0);
        }
        if(map0.containsKey(trackGroupArray0) && Y.areEqual(map0.get(trackGroupArray0), defaultTrackSelector$SelectionOverride0)) {
            return this;
        }
        map0.put(trackGroupArray0, defaultTrackSelector$SelectionOverride0);
        return this;
    }

    public j setTunnelingAudioSessionId(int v) {
        this.y = v;
        return this;
    }

    public j setViewportSize(int v, int v1, boolean z) {
        this.m = v;
        this.n = v1;
        this.o = z;
        return this;
    }

    public j setViewportSizeToPhysicalDisplaySize(Context context0, boolean z) {
        Point point0 = Y.getCurrentDisplayModeSize(context0);
        return this.setViewportSize(point0.x, point0.y, z);
    }
}

