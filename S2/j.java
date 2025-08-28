package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.model.content.PolystarShape.Type;
import n2.d;
import n2.q;
import r2.b;
import r2.o;

public final class j implements c {
    public final String a;
    public final PolystarShape.Type b;
    public final b c;
    public final o d;
    public final b e;
    public final b f;
    public final b g;
    public final b h;
    public final b i;
    public final boolean j;
    public final boolean k;

    public j(String s, PolystarShape.Type polystarShape$Type0, b b0, o o0, b b1, b b2, b b3, b b4, b b5, boolean z, boolean z1) {
        super();
        this.a = s;
        this.b = polystarShape$Type0;
        this.c = b0;
        this.d = o0;
        this.e = b1;
        this.f = b2;
        this.g = b3;
        this.h = b4;
        this.i = b5;
        this.j = z;
        this.k = z1;
    }

    public b getInnerRadius() {
        return this.f;
    }

    public b getInnerRoundedness() {
        return this.h;
    }

    public String getName() {
        return this.a;
    }

    public b getOuterRadius() {
        return this.g;
    }

    public b getOuterRoundedness() {
        return this.i;
    }

    public b getPoints() {
        return this.c;
    }

    public o getPosition() {
        return this.d;
    }

    public b getRotation() {
        return this.e;
    }

    public PolystarShape.Type getType() {
        return this.b;
    }

    public boolean isHidden() {
        return this.j;
    }

    public boolean isReversed() {
        return this.k;
    }

    @Override  // s2.c
    public d toContent(C c0, com.airbnb.lottie.j j0, t2.c c1) {
        return new q(c0, c1, this);
    }
}

