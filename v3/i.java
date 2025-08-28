package V3;

import com.google.android.exoplayer2.drm.DrmInitData;

public final class i implements Comparable {
    public final long byterangeLength;
    public final long byterangeOffset;
    public final DrmInitData drmInitData;
    public final long durationUs;
    public final String encryptionIV;
    public final String fullSegmentEncryptionKeyUri;
    public final boolean hasGapTag;
    public final i initializationSegment;
    public final int relativeDiscontinuitySequence;
    public final long relativeStartTimeUs;
    public final String title;
    public final String url;

    public i(String s, long v, long v1, String s1, String s2) {
        this(s, null, "", 0L, -1, 0x8000000000000001L, null, s1, s2, v, v1, false);
    }

    public i(String s, i i0, String s1, long v, int v1, long v2, DrmInitData drmInitData0, String s2, String s3, long v3, long v4, boolean z) {
        super();
        this.url = s;
        this.initializationSegment = i0;
        this.title = s1;
        this.durationUs = v;
        this.relativeDiscontinuitySequence = v1;
        this.relativeStartTimeUs = v2;
        this.drmInitData = drmInitData0;
        this.fullSegmentEncryptionKeyUri = s2;
        this.encryptionIV = s3;
        this.byterangeOffset = v3;
        this.byterangeLength = v4;
        this.hasGapTag = z;
    }

    public int compareTo(Long long0) {
        if(this.relativeStartTimeUs > ((long)long0)) {
            return 1;
        }
        return this.relativeStartTimeUs >= ((long)long0) ? 0 : -1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Long)object0));
    }
}

