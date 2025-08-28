package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;

public final class n {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;

    public n() {
        super();
        this.c = -1;
        this.d = -1;
        this.e = -1;
    }

    public final p build() {
        return new p(this.a, this.b, this.c, -1, false, false, false, this.d, this.e, this.f, this.g, this.h, null, null);
    }

    public final n immutable() {
        this.h = true;
        return this;
    }

    public final n maxAge(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        if(v < 0) {
            throw new IllegalArgumentException(("maxAge < 0: " + v).toString());
        }
        long v1 = timeUnit0.toSeconds(((long)v));
        this.c = v1 <= 0x7FFFFFFFL ? ((int)v1) : 0x7FFFFFFF;
        return this;
    }

    public final n maxStale(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        if(v < 0) {
            throw new IllegalArgumentException(("maxStale < 0: " + v).toString());
        }
        long v1 = timeUnit0.toSeconds(((long)v));
        this.d = v1 <= 0x7FFFFFFFL ? ((int)v1) : 0x7FFFFFFF;
        return this;
    }

    public final n minFresh(int v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        if(v < 0) {
            throw new IllegalArgumentException(("minFresh < 0: " + v).toString());
        }
        long v1 = timeUnit0.toSeconds(((long)v));
        this.e = v1 <= 0x7FFFFFFFL ? ((int)v1) : 0x7FFFFFFF;
        return this;
    }

    public final n noCache() {
        this.a = true;
        return this;
    }

    public final n noStore() {
        this.b = true;
        return this;
    }

    public final n noTransform() {
        this.g = true;
        return this;
    }

    public final n onlyIfCached() {
        this.f = true;
        return this;
    }
}

