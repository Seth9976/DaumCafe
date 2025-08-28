package me.saket.telephoto.subsamplingimage.internal;

import androidx.compose.ui.graphics.A0;
import kotlin.jvm.internal.A;

public final class d implements e {
    public static final int $stable = 8;
    public final A0 a;

    public d(A0 a00) {
        A.checkNotNullParameter(a00, "bitmap");
        super();
        this.a = a00;
    }

    public final A0 component1() {
        return this.a;
    }

    public final d copy(A0 a00) {
        A.checkNotNullParameter(a00, "bitmap");
        return new d(a00);
    }

    public static d copy$default(d d0, A0 a00, int v, Object object0) {
        if((v & 1) != 0) {
            a00 = d0.a;
        }
        return d0.copy(a00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
    }

    public final A0 getBitmap() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Loaded(bitmap=" + this.a + ")";
    }
}

