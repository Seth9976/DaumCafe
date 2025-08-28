package com.kakao.tv.player.utils;

import Z7.B;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.m;
import com.google.android.exoplayer2.trackselection.o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.A0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import r3.T;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001E\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001A\u00020\u0006*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\u0007\u0010\b\"\u0018\u0010\r\u001A\u00020\u0006*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\f¨\u0006\u000E"}, d2 = {"Lr3/T;", "", "", "getSubtitleList", "(Lr3/T;)Ljava/util/List;", "subtitleList", "", "getSubtitleRendererIndex", "(Lr3/T;)I", "subtitleRendererIndex", "Lcom/google/android/exoplayer2/trackselection/m;", "getVideoRendererIndex", "(Lcom/google/android/exoplayer2/trackselection/m;)I", "videoRendererIndex", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class ExoPlayerUtils {
    public static final List getSubtitleList(T t0) {
        boolean z;
        A.checkNotNullParameter(t0, "$this$subtitleList");
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        TrackGroupArray trackGroupArray0 = t0.getCurrentTrackGroups();
        A.checkNotNullExpressionValue(trackGroupArray0, "currentTrackGroups");
        Iterator iterator0 = B.until(0, trackGroupArray0.length).iterator();
        while(iterator0.hasNext()) {
            int v = ((A0)iterator0).nextInt();
            Iterator iterator1 = B.until(0, trackGroupArray0.get(v).length).iterator();
            while(iterator1.hasNext()) {
                Format format0 = trackGroupArray0.get(v).getFormat(((A0)iterator1).nextInt());
                String s = format0.sampleMimeType;
                if(s == null) {
                    z = false;
                }
                else {
                    switch(s) {
                        case "application/ttml+xml": 
                        case "application/x-subrip": 
                        case "text/vtt": 
                        case "text/x-ssa": {
                            z = true;
                        }
                    }
                }
                String s1 = format0.language;
                if(z && s1 != null && s1.length() != 0) {
                    linkedHashSet0.add(s1);
                }
            }
        }
        return s0.toList(linkedHashSet0);
    }

    public static final int getSubtitleRendererIndex(T t0) {
        A.checkNotNullParameter(t0, "$this$subtitleRendererIndex");
        Iterator iterator0 = B.until(0, t0.getRendererCount()).iterator();
        while(iterator0.hasNext()) {
            int v = ((A0)iterator0).nextInt();
            if(t0.getRendererType(v) == 3) {
                return v;
            }
            if(false) {
                break;
            }
        }
        return -1;
    }

    public static final int getVideoRendererIndex(m m0) {
        A.checkNotNullParameter(m0, "$this$videoRendererIndex");
        o o0 = m0.getCurrentMappedTrackInfo();
        if(o0 != null) {
            A.checkNotNullExpressionValue(o0, "currentMappedTrackInfo ?: return -1");
            int v = o0.getRendererCount();
            for(int v1 = 0; v1 < v; ++v1) {
                if(o0.getRendererType(v1) == 2) {
                    return v1;
                }
            }
        }
        return -1;
    }
}

