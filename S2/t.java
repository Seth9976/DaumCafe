package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import n2.d;
import n2.x;
import r2.b;

public final class t implements c {
    public final String a;
    public final ShapeTrimPath.Type b;
    public final b c;
    public final b d;
    public final b e;
    public final boolean f;

    public t(String s, ShapeTrimPath.Type shapeTrimPath$Type0, b b0, b b1, b b2, boolean z) {
        super();
        this.a = s;
        this.b = shapeTrimPath$Type0;
        this.c = b0;
        this.d = b1;
        this.e = b2;
        this.f = z;
    }

    public b getEnd() {
        return this.d;
    }

    public String getName() {
        return this.a;
    }

    public b getOffset() {
        return this.e;
    }

    public b getStart() {
        return this.c;
    }

    public ShapeTrimPath.Type getType() {
        return this.b;
    }

    public boolean isHidden() {
        return this.f;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new x(c1, this);
    }

    @Override
    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}

