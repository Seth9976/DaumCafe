package okhttp3.internal.cache;

import Zd.c;
import java.io.Closeable;
import java.util.List;
import kotlin.jvm.internal.A;
import okio.g0;

public final class k implements Closeable {
    public final String b;
    public final long c;
    public final List d;
    public final long[] e;
    public final n f;

    public k(n n0, String s, long v, List list0, long[] arr_v) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(list0, "sources");
        A.checkNotNullParameter(arr_v, "lengths");
        this.f = n0;
        super();
        this.b = s;
        this.c = v;
        this.d = list0;
        this.e = arr_v;
    }

    @Override
    public void close() {
        for(Object object0: this.d) {
            c.closeQuietly(((g0)object0));
        }
    }

    public final DiskLruCache.Editor edit() {
        return this.f.edit(this.b, this.c);
    }

    public final long getLength(int v) {
        return this.e[v];
    }

    public final g0 getSource(int v) {
        return (g0)this.d.get(v);
    }

    public final String key() {
        return this.b;
    }
}

