package U3;

import T3.o;
import android.net.Uri;
import com.google.android.exoplayer2.Format;
import java.util.List;

public final class k extends l {
    public final String b;
    public final i c;
    public final long contentLength;
    public final s d;
    public final Uri uri;

    public k(long v, Format format0, String s, q q0, List list0, String s1, long v1) {
        super(v, format0, s, q0, list0);
        this.uri = Uri.parse(s);
        i i0 = q0.getIndex();
        this.c = i0;
        this.b = s1;
        this.contentLength = v1;
        this.d = i0 == null ? new s(new i(null, 0L, v1)) : null;
    }

    @Override  // U3.l
    public String getCacheKey() {
        return this.b;
    }

    @Override  // U3.l
    public o getIndex() {
        return this.d;
    }

    @Override  // U3.l
    public i getIndexUri() {
        return this.c;
    }

    public static k newInstance(long v, Format format0, String s, long v1, long v2, long v3, long v4, List list0, String s1, long v5) {
        return new k(v, format0, s, new q(new i(null, v1, v2 - v1 + 1L), 1L, 0L, v3, v4 - v3 + 1L), list0, s1, v5);
    }
}

