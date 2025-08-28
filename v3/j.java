package V3;

import androidx.compose.animation.j0;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import java.util.List;

public final class j extends k {
    public static final int PLAYLIST_TYPE_EVENT = 2;
    public static final int PLAYLIST_TYPE_UNKNOWN = 0;
    public static final int PLAYLIST_TYPE_VOD = 1;
    public final int discontinuitySequence;
    public final long durationUs;
    public final boolean hasDiscontinuitySequence;
    public final boolean hasEndTag;
    public final boolean hasProgramDateTime;
    public final long mediaSequence;
    public final int playlistType;
    public final DrmInitData protectionSchemes;
    public final List segments;
    public final long startOffsetUs;
    public final long startTimeUs;
    public final long targetDurationUs;
    public final int version;

    public j(int v, String s, List list0, long v1, long v2, boolean z, int v3, long v4, int v5, long v6, boolean z1, boolean z2, boolean z3, DrmInitData drmInitData0, List list1) {
        super(s, list0, z1);
        long v7;
        this.playlistType = v;
        this.startTimeUs = v2;
        this.hasDiscontinuitySequence = z;
        this.discontinuitySequence = v3;
        this.mediaSequence = v4;
        this.version = v5;
        this.targetDurationUs = v6;
        this.hasEndTag = z2;
        this.hasProgramDateTime = z3;
        this.protectionSchemes = drmInitData0;
        this.segments = Collections.unmodifiableList(list1);
        if(list1.isEmpty()) {
            this.durationUs = 0L;
        }
        else {
            i i0 = (i)j0.l(1, list1);
            this.durationUs = i0.relativeStartTimeUs + i0.durationUs;
        }
        if(v1 == 0x8000000000000001L) {
            v7 = 0x8000000000000001L;
        }
        else {
            v7 = v1 < 0L ? this.durationUs + v1 : v1;
        }
        this.startOffsetUs = v7;
    }

    public j copy(List list0) [...] // Inlined contents

    @Override  // V3.k
    public Object copy(List list0) {
        return this;
    }

    public j copyWith(long v, int v1) {
        return new j(this.playlistType, this.baseUri, this.tags, this.startOffsetUs, v, true, v1, this.mediaSequence, this.version, this.targetDurationUs, this.hasIndependentSegments, this.hasEndTag, this.hasProgramDateTime, this.protectionSchemes, this.segments);
    }

    // 去混淆评级： 低(20)
    public j copyWithEndTag() {
        return this.hasEndTag ? this : new j(this.playlistType, this.baseUri, this.tags, this.startOffsetUs, this.startTimeUs, this.hasDiscontinuitySequence, this.discontinuitySequence, this.mediaSequence, this.version, this.targetDurationUs, this.hasIndependentSegments, true, this.hasProgramDateTime, this.protectionSchemes, this.segments);
    }

    public long getEndTimeUs() {
        return this.startTimeUs + this.durationUs;
    }

    public boolean isNewerThan(j j0) {
        if(j0 != null) {
            long v = this.mediaSequence;
            long v1 = j0.mediaSequence;
            if(v <= v1) {
                if(Long.compare(v, v1) < 0) {
                    return false;
                }
                int v2 = this.segments.size();
                int v3 = j0.segments.size();
                return v2 > v3 || v2 == v3 && this.hasEndTag && !j0.hasEndTag;
            }
        }
        return true;
    }
}

