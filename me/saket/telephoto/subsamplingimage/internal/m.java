package me.saket.telephoto.subsamplingimage.internal;

import O.l;
import androidx.compose.ui.graphics.A0;
import g0.x;
import kotlin.jvm.internal.A;

public final class m {
    public final A0 a;
    public final h b;
    public final x c;
    public final boolean d;
    public final ExifMetadata.ImageOrientation e;

    public m(A0 a00, h h0, l l0, boolean z, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0) {
        A.checkNotNullParameter(h0, "bitmapRegion");
        A.checkNotNullParameter(l0, "bounds");
        A.checkNotNullParameter(exifMetadata$ImageOrientation0, "orientation");
        this(a00, h0, n.discardFractionalValues(l0), z, exifMetadata$ImageOrientation0);
    }

    public m(A0 a00, h h0, x x0, boolean z, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0) {
        A.checkNotNullParameter(h0, "bitmapRegion");
        A.checkNotNullParameter(x0, "bounds");
        A.checkNotNullParameter(exifMetadata$ImageOrientation0, "orientation");
        super();
        this.a = a00;
        this.b = h0;
        this.c = x0;
        this.d = z;
        this.e = exifMetadata$ImageOrientation0;
    }

    public final A0 component1() {
        return this.a;
    }

    public final h component2() {
        return this.b;
    }

    public final x component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final ExifMetadata.ImageOrientation component5() {
        return this.e;
    }

    public final m copy(A0 a00, h h0, x x0, boolean z, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0) {
        A.checkNotNullParameter(h0, "bitmapRegion");
        A.checkNotNullParameter(x0, "bounds");
        A.checkNotNullParameter(exifMetadata$ImageOrientation0, "orientation");
        return new m(a00, h0, x0, z, exifMetadata$ImageOrientation0);
    }

    public static m copy$default(m m0, A0 a00, h h0, x x0, boolean z, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0, int v, Object object0) {
        if((v & 1) != 0) {
            a00 = m0.a;
        }
        if((v & 2) != 0) {
            h0 = m0.b;
        }
        if((v & 4) != 0) {
            x0 = m0.c;
        }
        if((v & 8) != 0) {
            z = m0.d;
        }
        if((v & 16) != 0) {
            exifMetadata$ImageOrientation0 = m0.e;
        }
        return m0.copy(a00, h0, x0, z, exifMetadata$ImageOrientation0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(!A.areEqual(this.a, ((m)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((m)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((m)object0).c)) {
            return false;
        }
        return this.d == ((m)object0).d ? this.e == ((m)object0).e : false;
    }

    public final A0 getBitmap() {
        return this.a;
    }

    public final h getBitmapRegion() {
        return this.b;
    }

    public final x getBounds() {
        return this.c;
    }

    public final ExifMetadata.ImageOrientation getOrientation() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = this.a == null ? 0 : this.a.hashCode();
        int v1 = this.b.hashCode();
        int v2 = this.c.hashCode();
        int v3 = this.d;
        if(v3) {
            v3 = 1;
        }
        return this.e.hashCode() + ((v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + v3) * 0x1F;
    }

    public final boolean isBaseTile() {
        return this.d;
    }

    @Override
    public String toString() {
        return "CanvasRegionTile(bitmap=" + this.a + ", bitmapRegion=" + this.b + ", bounds=" + this.c + ", isBaseTile=" + this.d + ", orientation=" + this.e + ")";
    }
}

