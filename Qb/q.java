package Qb;

import android.os.Handler;
import android.os.Looper;
import java.util.WeakHashMap;
import kotlin.jvm.internal.A;
import okhttp3.d0;

public final class q implements u {
    public static final p Companion;
    public final Handler a;
    public static final WeakHashMap b;
    public static final WeakHashMap c;

    static {
        q.Companion = new p(null);
        q.b = new WeakHashMap();
        q.c = new WeakHashMap();
    }

    public q() {
        super();
        this.a = new Handler(Looper.getMainLooper());
    }

    public static final WeakHashMap access$getLISTENERS$cp() {
        return q.b;
    }

    public static final WeakHashMap access$getPROGRESSES$cp() {
        return q.c;
    }

    @Override  // Qb.u
    public void update(d0 d00, long v, long v1) {
        o o0;
        A.checkNotNullParameter(d00, "url");
        String s = d00.toString();
        Object object0 = q.b.get(s);
        if(((t)object0) == null) {
            return;
        }
        int v2 = Long.compare(v1, v);
        if(v2 <= 0) {
            q.Companion.unregister(s);
        }
        if(v == 0L || v2 == 0) {
            o0 = new o(((t)object0), v, v1);
            this.a.post(o0);
        }
        else {
            long v3 = (long)(((float)v) * 100.0f / ((float)v1));
            WeakHashMap weakHashMap0 = q.c;
            Long long0 = (Long)weakHashMap0.get(s);
            if(long0 == null || v3 != ((long)long0)) {
                weakHashMap0.put(s, v3);
                o0 = new o(((t)object0), v, v1);
                this.a.post(o0);
            }
        }
    }
}

