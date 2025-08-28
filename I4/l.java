package i4;

import java.io.File;

public class l implements Comparable {
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastTouchTimestamp;
    public final long length;
    public final long position;

    public l(String s, long v, long v1) {
        this(s, v, v1, 0x8000000000000001L, null);
    }

    public l(String s, long v, long v1, long v2, File file0) {
        super();
        this.key = s;
        this.position = v;
        this.length = v1;
        this.isCached = file0 != null;
        this.file = file0;
        this.lastTouchTimestamp = v2;
    }

    public int compareTo(l l0) {
        if(!this.key.equals(l0.key)) {
            return this.key.compareTo(l0.key);
        }
        int v = Long.compare(this.position - l0.position, 0L);
        if(v == 0) {
            return 0;
        }
        return v >= 0 ? 1 : -1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((l)object0));
    }

    public boolean isHoleSpan() {
        return !this.isCached;
    }

    public boolean isOpenEnded() {
        return this.length == -1L;
    }
}

