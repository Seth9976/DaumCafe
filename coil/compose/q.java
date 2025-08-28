package coil.compose;

import B.e;
import androidx.compose.foundation.layout.C;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;

public final class q implements C, s {
    public final C a;
    public final AsyncImagePainter b;
    public final String c;
    public final g d;
    public final B e;
    public final float f;
    public final d0 g;

    public q(C c0, AsyncImagePainter asyncImagePainter0, String s, g g0, B b0, float f, d0 d00) {
        super();
        this.a = c0;
        this.b = asyncImagePainter0;
        this.c = s;
        this.d = g0;
        this.e = b0;
        this.f = f;
        this.g = d00;
    }

    @Override  // coil.compose.s, androidx.compose.foundation.layout.C
    public w align(w w0, g g0) {
        return this.a.align(w0, g0);
    }

    public final AsyncImagePainter component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final g component4() {
        return this.d;
    }

    public final B component5() {
        return this.e;
    }

    public final float component6() {
        return this.f;
    }

    public final d0 component7() {
        return this.g;
    }

    public final q copy(C c0, AsyncImagePainter asyncImagePainter0, String s, g g0, B b0, float f, d0 d00) {
        return new q(c0, asyncImagePainter0, s, g0, b0, f, d00);
    }

    public static q copy$default(q q0, C c0, AsyncImagePainter asyncImagePainter0, String s, g g0, B b0, float f, d0 d00, int v, Object object0) {
        if((v & 1) != 0) {
            c0 = q0.a;
        }
        if((v & 2) != 0) {
            asyncImagePainter0 = q0.b;
        }
        if((v & 4) != 0) {
            s = q0.c;
        }
        if((v & 8) != 0) {
            g0 = q0.d;
        }
        if((v & 16) != 0) {
            b0 = q0.e;
        }
        if((v & 0x20) != 0) {
            f = q0.f;
        }
        if((v & 0x40) != 0) {
            d00 = q0.g;
        }
        return q0.copy(c0, asyncImagePainter0, s, g0, b0, f, d00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(!A.areEqual(this.a, ((q)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((q)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((q)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((q)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((q)object0).e)) {
            return false;
        }
        return Float.compare(this.f, ((q)object0).f) == 0 ? A.areEqual(this.g, ((q)object0).g) : false;
    }

    @Override  // coil.compose.s
    public g getAlignment() {
        return this.d;
    }

    @Override  // coil.compose.s
    public float getAlpha() {
        return this.f;
    }

    @Override  // coil.compose.s
    public d0 getColorFilter() {
        return this.g;
    }

    @Override  // coil.compose.s
    public String getContentDescription() {
        return this.c;
    }

    @Override  // coil.compose.s
    public B getContentScale() {
        return this.e;
    }

    @Override  // coil.compose.s
    public AsyncImagePainter getPainter() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = e.a(this.f, (this.e.hashCode() + (this.d.hashCode() + ((this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F + (this.c == null ? 0 : this.c.hashCode())) * 0x1F) * 0x1F) * 0x1F, 0x1F);
        d0 d00 = this.g;
        if(d00 != null) {
            v = d00.hashCode();
        }
        return v1 + v;
    }

    @Override  // coil.compose.s, androidx.compose.foundation.layout.C
    public w matchParentSize(w w0) {
        return this.a.matchParentSize(w0);
    }

    @Override
    public String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.a + ", painter=" + this.b + ", contentDescription=" + this.c + ", alignment=" + this.d + ", contentScale=" + this.e + ", alpha=" + this.f + ", colorFilter=" + this.g + ')';
    }
}

