package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.source.TrackGroupArray;
import j4.Y;
import j4.a;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public final class DefaultTrackSelector.Parameters extends TrackSelectionParameters {
    public static final Parcelable.Creator CREATOR;
    @Deprecated
    public static final DefaultTrackSelector.Parameters DEFAULT;
    public static final DefaultTrackSelector.Parameters DEFAULT_WITHOUT_CONTEXT;
    @Deprecated
    public static final DefaultTrackSelector.Parameters DEFAULT_WITHOUT_VIEWPORT;
    public final boolean allowAudioMixedChannelCountAdaptiveness;
    public final boolean allowAudioMixedMimeTypeAdaptiveness;
    public final boolean allowAudioMixedSampleRateAdaptiveness;
    @Deprecated
    public final boolean allowMixedMimeAdaptiveness;
    @Deprecated
    public final boolean allowNonSeamlessAdaptiveness;
    public final boolean allowVideoMixedMimeTypeAdaptiveness;
    public final boolean allowVideoNonSeamlessAdaptiveness;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final boolean exceedAudioConstraintsIfNecessary;
    public final boolean exceedRendererCapabilitiesIfNecessary;
    public final boolean exceedVideoConstraintsIfNecessary;
    public final boolean forceHighestSupportedBitrate;
    public final boolean forceLowestBitrate;
    public final int maxAudioBitrate;
    public final int maxAudioChannelCount;
    public final int maxVideoBitrate;
    public final int maxVideoFrameRate;
    public final int maxVideoHeight;
    public final int maxVideoWidth;
    public final int tunnelingAudioSessionId;
    public final int viewportHeight;
    public final boolean viewportOrientationMayChange;
    public final int viewportWidth;

    static {
        DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0 = new j().build();
        DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT = defaultTrackSelector$Parameters0;
        DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_VIEWPORT = defaultTrackSelector$Parameters0;
        DefaultTrackSelector.Parameters.DEFAULT = defaultTrackSelector$Parameters0;
        DefaultTrackSelector.Parameters.CREATOR = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public DefaultTrackSelector.Parameters(int v, int v1, int v2, int v3, boolean z, boolean z1, boolean z2, int v4, int v5, boolean z3, String s, int v6, int v7, boolean z4, boolean z5, boolean z6, boolean z7, String s1, int v8, boolean z8, int v9, boolean z9, boolean z10, boolean z11, int v10, SparseArray sparseArray0, SparseBooleanArray sparseBooleanArray0) {
        super(s, s1, v8, z8, v9);
        this.maxVideoWidth = v;
        this.maxVideoHeight = v1;
        this.maxVideoFrameRate = v2;
        this.maxVideoBitrate = v3;
        this.exceedVideoConstraintsIfNecessary = z;
        this.allowVideoMixedMimeTypeAdaptiveness = z1;
        this.allowVideoNonSeamlessAdaptiveness = z2;
        this.viewportWidth = v4;
        this.viewportHeight = v5;
        this.viewportOrientationMayChange = z3;
        this.maxAudioChannelCount = v6;
        this.maxAudioBitrate = v7;
        this.exceedAudioConstraintsIfNecessary = z4;
        this.allowAudioMixedMimeTypeAdaptiveness = z5;
        this.allowAudioMixedSampleRateAdaptiveness = z6;
        this.allowAudioMixedChannelCountAdaptiveness = z7;
        this.forceLowestBitrate = z9;
        this.forceHighestSupportedBitrate = z10;
        this.exceedRendererCapabilitiesIfNecessary = z11;
        this.tunnelingAudioSessionId = v10;
        this.allowMixedMimeAdaptiveness = z1;
        this.allowNonSeamlessAdaptiveness = z2;
        this.b = sparseArray0;
        this.c = sparseBooleanArray0;
    }

    public DefaultTrackSelector.Parameters(Parcel parcel0) {
        super(parcel0);
        this.maxVideoWidth = parcel0.readInt();
        this.maxVideoHeight = parcel0.readInt();
        this.maxVideoFrameRate = parcel0.readInt();
        this.maxVideoBitrate = parcel0.readInt();
        this.exceedVideoConstraintsIfNecessary = Y.readBoolean(parcel0);
        this.allowVideoMixedMimeTypeAdaptiveness = Y.readBoolean(parcel0);
        this.allowVideoNonSeamlessAdaptiveness = Y.readBoolean(parcel0);
        this.viewportWidth = parcel0.readInt();
        this.viewportHeight = parcel0.readInt();
        this.viewportOrientationMayChange = Y.readBoolean(parcel0);
        this.maxAudioChannelCount = parcel0.readInt();
        this.maxAudioBitrate = parcel0.readInt();
        this.exceedAudioConstraintsIfNecessary = Y.readBoolean(parcel0);
        this.allowAudioMixedMimeTypeAdaptiveness = Y.readBoolean(parcel0);
        this.allowAudioMixedSampleRateAdaptiveness = Y.readBoolean(parcel0);
        this.allowAudioMixedChannelCountAdaptiveness = Y.readBoolean(parcel0);
        this.forceLowestBitrate = Y.readBoolean(parcel0);
        this.forceHighestSupportedBitrate = Y.readBoolean(parcel0);
        this.exceedRendererCapabilitiesIfNecessary = Y.readBoolean(parcel0);
        this.tunnelingAudioSessionId = parcel0.readInt();
        int v = parcel0.readInt();
        SparseArray sparseArray0 = new SparseArray(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = parcel0.readInt();
            int v3 = parcel0.readInt();
            HashMap hashMap0 = new HashMap(v3);
            for(int v4 = 0; v4 < v3; ++v4) {
                hashMap0.put(((TrackGroupArray)a.checkNotNull(parcel0.readParcelable(TrackGroupArray.class.getClassLoader()))), ((DefaultTrackSelector.SelectionOverride)parcel0.readParcelable(DefaultTrackSelector.SelectionOverride.class.getClassLoader())));
            }
            sparseArray0.put(v2, hashMap0);
        }
        this.b = sparseArray0;
        this.c = (SparseBooleanArray)Y.castNonNull(parcel0.readSparseBooleanArray());
        this.allowMixedMimeAdaptiveness = this.allowVideoMixedMimeTypeAdaptiveness;
        this.allowNonSeamlessAdaptiveness = this.allowVideoNonSeamlessAdaptiveness;
    }

    public j buildUpon() {
        return new j(this);
    }

    @Override  // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
    public v buildUpon() {
        return this.buildUpon();
    }

    @Override  // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
    public int describeContents() {
        return 0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(DefaultTrackSelector.Parameters.class == class0) {
                DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0 = (DefaultTrackSelector.Parameters)object0;
                if(super.equals(object0) && this.maxVideoWidth == defaultTrackSelector$Parameters0.maxVideoWidth && this.maxVideoHeight == defaultTrackSelector$Parameters0.maxVideoHeight && this.maxVideoFrameRate == defaultTrackSelector$Parameters0.maxVideoFrameRate && this.maxVideoBitrate == defaultTrackSelector$Parameters0.maxVideoBitrate && this.exceedVideoConstraintsIfNecessary == defaultTrackSelector$Parameters0.exceedVideoConstraintsIfNecessary && this.allowVideoMixedMimeTypeAdaptiveness == defaultTrackSelector$Parameters0.allowVideoMixedMimeTypeAdaptiveness && this.allowVideoNonSeamlessAdaptiveness == defaultTrackSelector$Parameters0.allowVideoNonSeamlessAdaptiveness && this.viewportOrientationMayChange == defaultTrackSelector$Parameters0.viewportOrientationMayChange && this.viewportWidth == defaultTrackSelector$Parameters0.viewportWidth && this.viewportHeight == defaultTrackSelector$Parameters0.viewportHeight && this.maxAudioChannelCount == defaultTrackSelector$Parameters0.maxAudioChannelCount && this.maxAudioBitrate == defaultTrackSelector$Parameters0.maxAudioBitrate && this.exceedAudioConstraintsIfNecessary == defaultTrackSelector$Parameters0.exceedAudioConstraintsIfNecessary && this.allowAudioMixedMimeTypeAdaptiveness == defaultTrackSelector$Parameters0.allowAudioMixedMimeTypeAdaptiveness && this.allowAudioMixedSampleRateAdaptiveness == defaultTrackSelector$Parameters0.allowAudioMixedSampleRateAdaptiveness && this.allowAudioMixedChannelCountAdaptiveness == defaultTrackSelector$Parameters0.allowAudioMixedChannelCountAdaptiveness && this.forceLowestBitrate == defaultTrackSelector$Parameters0.forceLowestBitrate && this.forceHighestSupportedBitrate == defaultTrackSelector$Parameters0.forceHighestSupportedBitrate && this.exceedRendererCapabilitiesIfNecessary == defaultTrackSelector$Parameters0.exceedRendererCapabilitiesIfNecessary && this.tunnelingAudioSessionId == defaultTrackSelector$Parameters0.tunnelingAudioSessionId) {
                    SparseBooleanArray sparseBooleanArray0 = this.c;
                    int v = sparseBooleanArray0.size();
                    SparseBooleanArray sparseBooleanArray1 = defaultTrackSelector$Parameters0.c;
                    if(sparseBooleanArray1.size() == v) {
                        for(int v1 = 0; v1 < v; ++v1) {
                            if(sparseBooleanArray1.indexOfKey(sparseBooleanArray0.keyAt(v1)) < 0) {
                                return false;
                            }
                        }
                        SparseArray sparseArray0 = this.b;
                        int v2 = sparseArray0.size();
                        SparseArray sparseArray1 = defaultTrackSelector$Parameters0.b;
                        if(sparseArray1.size() == v2) {
                            for(int v3 = 0; v3 < v2; ++v3) {
                                int v4 = sparseArray1.indexOfKey(sparseArray0.keyAt(v3));
                                if(v4 < 0) {
                                    return false;
                                }
                                Map map0 = (Map)sparseArray0.valueAt(v3);
                                Map map1 = (Map)sparseArray1.valueAt(v4);
                                if(map1.size() != map0.size()) {
                                    return false;
                                }
                                for(Object object1: map0.entrySet()) {
                                    TrackGroupArray trackGroupArray0 = (TrackGroupArray)((Map.Entry)object1).getKey();
                                    if(!map1.containsKey(trackGroupArray0) || !Y.areEqual(((Map.Entry)object1).getValue(), map1.get(trackGroupArray0))) {
                                        return false;
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                            }
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }

    public static DefaultTrackSelector.Parameters getDefaults(Context context0) {
        return new j(context0).build();
    }

    public final boolean getRendererDisabled(int v) {
        return this.c.get(v);
    }

    public final DefaultTrackSelector.SelectionOverride getSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        Map map0 = (Map)this.b.get(v);
        return map0 == null ? null : ((DefaultTrackSelector.SelectionOverride)map0.get(trackGroupArray0));
    }

    public final boolean hasSelectionOverride(int v, TrackGroupArray trackGroupArray0) {
        Map map0 = (Map)this.b.get(v);
        return map0 != null && map0.containsKey(trackGroupArray0);
    }

    @Override  // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
    public int hashCode() {
        return (((((((((((((((((((super.hashCode() * 0x1F + this.maxVideoWidth) * 0x1F + this.maxVideoHeight) * 0x1F + this.maxVideoFrameRate) * 0x1F + this.maxVideoBitrate) * 0x1F + this.exceedVideoConstraintsIfNecessary) * 0x1F + this.allowVideoMixedMimeTypeAdaptiveness) * 0x1F + this.allowVideoNonSeamlessAdaptiveness) * 0x1F + this.viewportOrientationMayChange) * 0x1F + this.viewportWidth) * 0x1F + this.viewportHeight) * 0x1F + this.maxAudioChannelCount) * 0x1F + this.maxAudioBitrate) * 0x1F + this.exceedAudioConstraintsIfNecessary) * 0x1F + this.allowAudioMixedMimeTypeAdaptiveness) * 0x1F + this.allowAudioMixedSampleRateAdaptiveness) * 0x1F + this.allowAudioMixedChannelCountAdaptiveness) * 0x1F + this.forceLowestBitrate) * 0x1F + this.forceHighestSupportedBitrate) * 0x1F + this.exceedRendererCapabilitiesIfNecessary) * 0x1F + this.tunnelingAudioSessionId;
    }

    @Override  // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeInt(this.maxVideoWidth);
        parcel0.writeInt(this.maxVideoHeight);
        parcel0.writeInt(this.maxVideoFrameRate);
        parcel0.writeInt(this.maxVideoBitrate);
        Y.writeBoolean(parcel0, this.exceedVideoConstraintsIfNecessary);
        Y.writeBoolean(parcel0, this.allowVideoMixedMimeTypeAdaptiveness);
        Y.writeBoolean(parcel0, this.allowVideoNonSeamlessAdaptiveness);
        parcel0.writeInt(this.viewportWidth);
        parcel0.writeInt(this.viewportHeight);
        Y.writeBoolean(parcel0, this.viewportOrientationMayChange);
        parcel0.writeInt(this.maxAudioChannelCount);
        parcel0.writeInt(this.maxAudioBitrate);
        Y.writeBoolean(parcel0, this.exceedAudioConstraintsIfNecessary);
        Y.writeBoolean(parcel0, this.allowAudioMixedMimeTypeAdaptiveness);
        Y.writeBoolean(parcel0, this.allowAudioMixedSampleRateAdaptiveness);
        Y.writeBoolean(parcel0, this.allowAudioMixedChannelCountAdaptiveness);
        Y.writeBoolean(parcel0, this.forceLowestBitrate);
        Y.writeBoolean(parcel0, this.forceHighestSupportedBitrate);
        Y.writeBoolean(parcel0, this.exceedRendererCapabilitiesIfNecessary);
        parcel0.writeInt(this.tunnelingAudioSessionId);
        SparseArray sparseArray0 = this.b;
        int v1 = sparseArray0.size();
        parcel0.writeInt(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            int v3 = sparseArray0.keyAt(v2);
            Map map0 = (Map)sparseArray0.valueAt(v2);
            parcel0.writeInt(v3);
            parcel0.writeInt(map0.size());
            for(Object object0: map0.entrySet()) {
                parcel0.writeParcelable(((Parcelable)((Map.Entry)object0).getKey()), 0);
                parcel0.writeParcelable(((Parcelable)((Map.Entry)object0).getValue()), 0);
            }
        }
        parcel0.writeSparseBooleanArray(this.c);
    }
}

