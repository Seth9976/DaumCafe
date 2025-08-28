package coil.util;

import coil.decode.ExifOrientationPolicy;
import kotlin.jvm.internal.s;

public final class u {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final ExifOrientationPolicy e;

    public u() {
        this(false, false, false, 0, null, 0x1F, null);
    }

    public u(boolean z, boolean z1, boolean z2, int v, ExifOrientationPolicy exifOrientationPolicy0) {
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = v;
        this.e = exifOrientationPolicy0;
    }

    public u(boolean z, boolean z1, boolean z2, int v, ExifOrientationPolicy exifOrientationPolicy0, int v1, s s0) {
        if((v1 & 8) != 0) {
            v = 4;
        }
        if((v1 & 16) != 0) {
            exifOrientationPolicy0 = ExifOrientationPolicy.RESPECT_PERFORMANCE;
        }
        this(((v1 & 1) == 0 ? z : true), ((v1 & 2) == 0 ? z1 : true), ((v1 & 4) == 0 ? z2 : true), v, exifOrientationPolicy0);
    }

    public final u copy(boolean z, boolean z1, boolean z2, int v, ExifOrientationPolicy exifOrientationPolicy0) {
        return new u(z, z1, z2, v, exifOrientationPolicy0);
    }

    public static u copy$default(u u0, boolean z, boolean z1, boolean z2, int v, ExifOrientationPolicy exifOrientationPolicy0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = u0.a;
        }
        if((v1 & 2) != 0) {
            z1 = u0.b;
        }
        if((v1 & 4) != 0) {
            z2 = u0.c;
        }
        if((v1 & 8) != 0) {
            v = u0.d;
        }
        if((v1 & 16) != 0) {
            exifOrientationPolicy0 = u0.e;
        }
        return u0.copy(z, z1, z2, v, exifOrientationPolicy0);
    }

    public final boolean getAddLastModifiedToFileCacheKey() {
        return this.a;
    }

    public final ExifOrientationPolicy getBitmapFactoryExifOrientationPolicy() {
        return this.e;
    }

    public final int getBitmapFactoryMaxParallelism() {
        return this.d;
    }

    public final boolean getNetworkObserverEnabled() {
        return this.b;
    }

    public final boolean getRespectCacheHeaders() {
        return this.c;
    }
}

