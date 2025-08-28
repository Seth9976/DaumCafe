package U3;

import T3.o;
import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

public abstract class l {
    public static final long REVISION_ID_DEFAULT = -1L;
    public final i a;
    public final String baseUrl;
    public final Format format;
    public final List inbandEventStreams;
    public final long presentationTimeOffsetUs;
    public final long revisionId;

    public l(long v, Format format0, String s, r r0, List list0) {
        super();
        this.revisionId = v;
        this.format = format0;
        this.baseUrl = s;
        this.inbandEventStreams = list0 == null ? Collections.emptyList() : Collections.unmodifiableList(list0);
        this.a = r0.getInitialization(this);
        this.presentationTimeOffsetUs = r0.getPresentationTimeOffsetUs();
    }

    public abstract String getCacheKey();

    public abstract o getIndex();

    public abstract i getIndexUri();

    public i getInitializationUri() {
        return this.a;
    }

    public static l newInstance(long v, Format format0, String s, r r0) {
        return l.newInstance(v, format0, s, r0, null);
    }

    public static l newInstance(long v, Format format0, String s, r r0, List list0) {
        return l.newInstance(v, format0, s, r0, list0, null);
    }

    public static l newInstance(long v, Format format0, String s, r r0, List list0, String s1) {
        if(r0 instanceof q) {
            return new k(v, format0, s, ((q)r0), list0, s1, -1L);
        }
        if(!(r0 instanceof m)) {
            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
        }
        return new j(v, format0, s, ((m)r0), list0);
    }
}

