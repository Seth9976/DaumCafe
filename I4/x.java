package i4;

import D0.d;
import com.google.android.exoplayer2.upstream.cache.Cache.CacheException;
import java.util.TreeSet;

public final class x implements h {
    public final long a;
    public final TreeSet b;
    public long c;

    public x(long v) {
        super();
        this.a = v;
        this.b = new TreeSet(new d(9));
    }

    public final void a(b b0, long v) {
        while(this.c + v > this.a) {
            TreeSet treeSet0 = this.b;
            if(treeSet0.isEmpty()) {
                break;
            }
            try {
                ((z)b0).removeSpan(((l)treeSet0.first()));
            }
            catch(Cache.CacheException unused_ex) {
            }
        }
    }

    @Override  // i4.h
    public void onCacheInitialized() {
    }

    @Override  // i4.h
    public void onSpanAdded(b b0, l l0) {
        this.b.add(l0);
        this.c += l0.length;
        this.a(b0, 0L);
    }

    @Override  // i4.h
    public void onSpanRemoved(b b0, l l0) {
        this.b.remove(l0);
        this.c -= l0.length;
    }

    @Override  // i4.h
    public void onSpanTouched(b b0, l l0, l l1) {
        this.onSpanRemoved(b0, l0);
        this.onSpanAdded(b0, l1);
    }

    @Override  // i4.h
    public void onStartFile(b b0, String s, long v, long v1) {
        if(v1 != -1L) {
            this.a(b0, v1);
        }
    }

    @Override  // i4.h
    public boolean requiresCacheSpanTouches() {
        return true;
    }
}

