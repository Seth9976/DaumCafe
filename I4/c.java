package i4;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink.CacheDataSinkException;
import h4.g;
import h4.k;
import j4.J;
import j4.Y;
import j4.a;
import j4.v;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class c implements g {
    public static final int DEFAULT_BUFFER_SIZE = 0x5000;
    public static final long DEFAULT_FRAGMENT_SIZE = 0x500000L;
    public final b a;
    public final long b;
    public final int c;
    public k d;
    public long e;
    public File f;
    public OutputStream g;
    public long h;
    public long i;
    public J j;

    public c(b b0, long v) {
        this(b0, v, 0x5000);
    }

    public c(b b0, long v, int v1) {
        super();
        a.checkState(Long.compare(v, 0L) > 0 || v == -1L, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int v2 = Long.compare(v, -1L);
        if(v2 != 0 && v < 0x200000L) {
            v.w("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.a = (b)a.checkNotNull(b0);
        if(v2 == 0) {
            v = 0x7FFFFFFFFFFFFFFFL;
        }
        this.b = v;
        this.c = v1;
    }

    public final void a() {
        OutputStream outputStream0 = this.g;
        if(outputStream0 == null) {
            return;
        }
        try {
            outputStream0.flush();
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.g);
            this.g = null;
            File file0 = this.f;
            this.f = null;
            file0.delete();
            throw throwable0;
        }
        Y.closeQuietly(this.g);
        this.g = null;
        File file1 = this.f;
        this.f = null;
        ((z)this.a).commitFile(file1, this.h);
    }

    public final void b() {
        long v = this.d.length;
        this.f = ((z)this.a).startFile(this.d.key, this.d.absoluteStreamPosition + this.i, (v == -1L ? -1L : Math.min(v - this.i, this.e)));
        FileOutputStream fileOutputStream0 = new FileOutputStream(this.f);
        int v1 = this.c;
        if(v1 > 0) {
            J j0 = this.j;
            if(j0 == null) {
                this.j = new J(fileOutputStream0, v1);
            }
            else {
                j0.reset(fileOutputStream0);
            }
            this.g = this.j;
        }
        else {
            this.g = fileOutputStream0;
        }
        this.h = 0L;
    }

    @Override  // h4.g
    public void close() {
        if(this.d == null) {
            return;
        }
        try {
            this.a();
        }
        catch(IOException iOException0) {
            throw new CacheDataSink.CacheDataSinkException(iOException0);
        }
    }

    @Override  // h4.g
    public void open(k k0) {
        if(k0.length == -1L && k0.isFlagSet(2)) {
            this.d = null;
            return;
        }
        this.d = k0;
        long v = k0.isFlagSet(4) ? this.b : 0x7FFFFFFFFFFFFFFFL;
        try {
            this.e = v;
            this.i = 0L;
            this.b();
        }
        catch(IOException iOException0) {
            throw new CacheDataSink.CacheDataSinkException(iOException0);
        }
    }

    @Override  // h4.g
    public void write(byte[] arr_b, int v, int v1) {
        if(this.d == null) {
            return;
        }
        int v2 = 0;
        while(v2 < v1) {
            try {
                if(this.h == this.e) {
                    this.a();
                    this.b();
                }
                int v3 = (int)Math.min(v1 - v2, this.e - this.h);
                this.g.write(arr_b, v + v2, v3);
                v2 += v3;
                this.h += (long)v3;
                this.i += (long)v3;
                continue;
            }
            catch(IOException iOException0) {
            }
            throw new CacheDataSink.CacheDataSinkException(iOException0);
        }
    }
}

