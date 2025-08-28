package x3;

import B3.h;
import C3.c;
import D3.p;
import D3.t;
import G3.A;
import G3.K;
import G3.a;
import G3.e;
import H3.d;
import java.lang.reflect.Constructor;
import y3.b;

public final class k implements q {
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static final Constructor k;

    static {
        Constructor constructor0 = null;
        try {
            Object object0 = Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null);
            if(Boolean.TRUE.equals(object0)) {
                constructor0 = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(m.class).getConstructor(null);
            }
            k.k = constructor0;
            return;
        }
        catch(ClassNotFoundException unused_ex) {
            k.k = constructor0;
            return;
        }
        catch(Exception exception0) {
        }
        throw new RuntimeException("Error instantiating FLAC extension", exception0);
    }

    public k() {
        super();
        this.i = 1;
    }

    @Override  // x3.q
    public m[] createExtractors() {
        m[] arr_m;
        __monitor_enter(this);
        try {
            arr_m = new m[]{new h(this.e), new p(this.g), new t(this.f), new c(this.h | this.b), new e(this.c | this.b), new a(), new K(this.i, this.j), new A3.c(), new E3.e(), new A(), new d(), new b(this.d | this.b), new G3.c(), null};
            Constructor constructor0 = k.k;
            if(constructor0 == null) {
                arr_m[13] = new z3.c();
            }
            else {
                try {
                    arr_m[13] = (m)constructor0.newInstance(null);
                }
                catch(Exception exception0) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", exception0);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_m;
    }

    public k setAdtsExtractorFlags(int v) {
        __monitor_enter(this);
        this.c = v;
        __monitor_exit(this);
        return this;
    }

    public k setAmrExtractorFlags(int v) {
        __monitor_enter(this);
        this.d = v;
        __monitor_exit(this);
        return this;
    }

    public k setConstantBitrateSeekingEnabled(boolean z) {
        __monitor_enter(this);
        this.b = z;
        __monitor_exit(this);
        return this;
    }

    public k setFragmentedMp4ExtractorFlags(int v) {
        __monitor_enter(this);
        this.g = v;
        __monitor_exit(this);
        return this;
    }

    public k setMatroskaExtractorFlags(int v) {
        __monitor_enter(this);
        this.e = v;
        __monitor_exit(this);
        return this;
    }

    public k setMp3ExtractorFlags(int v) {
        __monitor_enter(this);
        this.h = v;
        __monitor_exit(this);
        return this;
    }

    public k setMp4ExtractorFlags(int v) {
        __monitor_enter(this);
        this.f = v;
        __monitor_exit(this);
        return this;
    }

    public k setTsExtractorFlags(int v) {
        __monitor_enter(this);
        this.j = v;
        __monitor_exit(this);
        return this;
    }

    public k setTsExtractorMode(int v) {
        __monitor_enter(this);
        this.i = v;
        __monitor_exit(this);
        return this;
    }
}

