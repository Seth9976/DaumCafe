package com.google.android.exoplayer2.source.hls;

import Q3.g0;
import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import h4.b;
import java.util.Map;
import w3.p;

public final class t extends g0 {
    public final Map F;
    public DrmInitData G;

    public t(b b0, Looper looper0, p p0, Map map0) {
        super(b0, looper0, p0);
        this.F = map0;
    }

    @Override  // Q3.g0
    public Format getAdjustedUpstreamFormat(Format format0) {
        DrmInitData drmInitData0 = this.G == null ? format0.drmInitData : this.G;
        if(drmInitData0 != null) {
            DrmInitData drmInitData1 = (DrmInitData)this.F.get(drmInitData0.schemeType);
            if(drmInitData1 != null) {
                drmInitData0 = drmInitData1;
            }
        }
        Metadata metadata0 = format0.metadata;
        if(metadata0 != null) {
            int v = metadata0.length();
            int v2;
            for(v2 = 0; true; ++v2) {
                if(v2 >= v) {
                    v2 = -1;
                    break;
                }
                Entry metadata$Entry0 = metadata0.get(v2);
                if(metadata$Entry0 instanceof PrivFrame && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame)metadata$Entry0).owner)) {
                    break;
                }
            }
            boolean z = false;
            if(v2 == -1) {
                z = true;
            }
            else if(v != 1) {
                z = true;
                Entry[] arr_metadata$Entry = new Entry[v - 1];
                for(int v1 = 0; v1 < v; ++v1) {
                    if(v1 != v2) {
                        arr_metadata$Entry[(v1 >= v2 ? v1 - 1 : v1)] = metadata0.get(v1);
                    }
                }
                metadata0 = new Metadata(arr_metadata$Entry);
            }
            if(z) {
                return super.getAdjustedUpstreamFormat(format0.copyWithAdjustments(drmInitData0, metadata0));
            }
        }
        return super.getAdjustedUpstreamFormat(format0.copyWithAdjustments(drmInitData0, null));
    }

    public void setDrmInitData(DrmInitData drmInitData0) {
        this.G = drmInitData0;
        this.B = true;
    }
}

