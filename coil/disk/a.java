package coil.disk;

import Z7.B;
import android.os.StatFs;
import java.io.File;
import kotlinx.coroutines.L;
import kotlinx.coroutines.j0;
import okio.U;
import okio.V;
import okio.x;

public final class a {
    public V a;
    public x b;
    public double c;
    public long d;
    public long e;
    public long f;
    public L g;

    public a() {
        super();
        this.b = x.SYSTEM;
        this.c = 0.02;
        this.d = 0xA00000L;
        this.e = 0xFA00000L;
        this.g = j0.getIO();
    }

    public final d build() {
        V v0 = this.a;
        if(v0 == null) {
            throw new IllegalStateException("directory == null");
        }
        if(this.c > 0.0) {
            try {
                File file0 = v0.toFile();
                file0.mkdir();
                StatFs statFs0 = new StatFs(file0.getAbsolutePath());
                return new o(B.coerceIn(((long)(this.c * ((double)statFs0.getBlockCountLong()) * ((double)statFs0.getBlockSizeLong()))), this.d, this.e), v0, this.b, this.g);
            }
            catch(Exception unused_ex) {
                return new o(this.d, v0, this.b, this.g);
            }
        }
        return new o(this.f, v0, this.b, this.g);
    }

    public final a cleanupDispatcher(L l0) {
        this.g = l0;
        return this;
    }

    public final a directory(File file0) {
        return this.directory(U.get$default(V.Companion, file0, false, 1, null));
    }

    public final a directory(V v0) {
        this.a = v0;
        return this;
    }

    public final a fileSystem(x x0) {
        this.b = x0;
        return this;
    }

    public final a maxSizeBytes(long v) {
        if(v <= 0L) {
            throw new IllegalArgumentException("size must be > 0.");
        }
        this.c = 0.0;
        this.f = v;
        return this;
    }

    public final a maxSizePercent(double f) {
        if(0.0 > f || f > 1.0) {
            throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
        }
        this.f = 0L;
        this.c = f;
        return this;
    }

    public final a maximumMaxSizeBytes(long v) {
        if(v <= 0L) {
            throw new IllegalArgumentException("size must be > 0.");
        }
        this.e = v;
        return this;
    }

    public final a minimumMaxSizeBytes(long v) {
        if(v <= 0L) {
            throw new IllegalArgumentException("size must be > 0.");
        }
        this.d = v;
        return this;
    }
}

