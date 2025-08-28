package me.saket.telephoto.subsamplingimage.internal;

import kotlin.jvm.internal.A;

public final class p {
    public static final ExifMetadata.Companion Companion;
    public final ExifMetadata.ImageOrientation a;

    static {
        p.Companion = new ExifMetadata.Companion(null);
    }

    public p(ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0) {
        A.checkNotNullParameter(exifMetadata$ImageOrientation0, "orientation");
        super();
        this.a = exifMetadata$ImageOrientation0;
    }

    public final ExifMetadata.ImageOrientation component1() {
        return this.a;
    }

    public final p copy(ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0) {
        A.checkNotNullParameter(exifMetadata$ImageOrientation0, "orientation");
        return new p(exifMetadata$ImageOrientation0);
    }

    public static p copy$default(p p0, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0, int v, Object object0) {
        if((v & 1) != 0) {
            exifMetadata$ImageOrientation0 = p0.a;
        }
        return p0.copy(exifMetadata$ImageOrientation0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? this.a == ((p)object0).a : false;
    }

    public final ExifMetadata.ImageOrientation getOrientation() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "ExifMetadata(orientation=" + this.a + ")";
    }
}

