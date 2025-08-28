package coil.decode;

import coil.fetch.v;
import coil.request.p;
import kotlin.f;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.sync.SemaphoreKt;

public final class d implements i {
    public final ExifOrientationPolicy a;
    public final kotlinx.coroutines.sync.d b;

    public d() {
        this(0, null, 3, null);
    }

    @f
    public d(int v) {
        this(v, null, 2, null);
    }

    public d(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 4;
        }
        this(v);
    }

    public d(int v, ExifOrientationPolicy exifOrientationPolicy0) {
        super();
        this.a = exifOrientationPolicy0;
        this.b = SemaphoreKt.Semaphore$default(v, 0, 2, null);
    }

    public d(int v, ExifOrientationPolicy exifOrientationPolicy0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 4;
        }
        if((v1 & 2) != 0) {
            exifOrientationPolicy0 = ExifOrientationPolicy.RESPECT_PERFORMANCE;
        }
        this(v, exifOrientationPolicy0);
    }

    @Override  // coil.decode.i
    public j create(v v0, p p0, coil.i i0) {
        return new BitmapFactoryDecoder(v0.getSource(), p0, this.b, this.a);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d;
    }

    @Override
    public int hashCode() {
        return d.class.hashCode();
    }
}

