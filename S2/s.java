package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.ShapeStroke.LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke.LineJoinType;
import java.util.List;
import n2.w;
import r2.a;
import r2.b;
import r2.d;

public final class s implements c {
    public final String a;
    public final b b;
    public final List c;
    public final a d;
    public final d e;
    public final b f;
    public final ShapeStroke.LineCapType g;
    public final ShapeStroke.LineJoinType h;
    public final float i;
    public final boolean j;

    public s(String s, b b0, List list0, a a0, d d0, b b1, ShapeStroke.LineCapType shapeStroke$LineCapType0, ShapeStroke.LineJoinType shapeStroke$LineJoinType0, float f, boolean z) {
        super();
        this.a = s;
        this.b = b0;
        this.c = list0;
        this.d = a0;
        this.e = d0;
        this.f = b1;
        this.g = shapeStroke$LineCapType0;
        this.h = shapeStroke$LineJoinType0;
        this.i = f;
        this.j = z;
    }

    public ShapeStroke.LineCapType getCapType() {
        return this.g;
    }

    public a getColor() {
        return this.d;
    }

    public b getDashOffset() {
        return this.b;
    }

    public ShapeStroke.LineJoinType getJoinType() {
        return this.h;
    }

    public List getLineDashPattern() {
        return this.c;
    }

    public float getMiterLimit() {
        return this.i;
    }

    public String getName() {
        return this.a;
    }

    public d getOpacity() {
        return this.e;
    }

    public b getWidth() {
        return this.f;
    }

    public boolean isHidden() {
        return this.j;
    }

    @Override  // s2.c
    public n2.d toContent(C c0, j j0, t2.c c1) {
        return new w(c0, c1, this);
    }
}

