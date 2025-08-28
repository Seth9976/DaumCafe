package i2;

import android.content.Context;
import coil.util.q;

public final class c {
    public final Context a;
    public double b;
    public int c;
    public boolean d;
    public boolean e;

    public c(Context context0) {
        super();
        this.a = context0;
        this.b = q.defaultMemoryCacheSizePercent(context0);
        this.d = true;
        this.e = true;
    }

    public final g build() {
        p p0 = this.e ? new p() : new b();
        if(this.d) {
            int v = this.b > 0.0 ? q.calculateMemoryCacheSize(this.a, this.b) : this.c;
            return v <= 0 ? new j(new a(p0), p0) : new j(new m(v, p0), p0);
        }
        return new j(new a(p0), p0);
    }

    public final c maxSizeBytes(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("size must be >= 0.");
        }
        this.b = 0.0;
        this.c = v;
        return this;
    }

    public final c maxSizePercent(double f) {
        if(0.0 > f || f > 1.0) {
            throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
        }
        this.c = 0;
        this.b = f;
        return this;
    }

    public final c strongReferencesEnabled(boolean z) {
        this.d = z;
        return this;
    }

    public final c weakReferencesEnabled(boolean z) {
        this.e = z;
        return this;
    }
}

