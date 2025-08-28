package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke.LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke.LineJoinType;
import java.util.List;
import r2.b;
import r2.d;

public final class f implements c {
    public final String a;
    public final GradientType b;
    public final r2.c c;
    public final d d;
    public final r2.f e;
    public final r2.f f;
    public final b g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List k;
    public final b l;
    public final boolean m;

    public f(String s, GradientType gradientType0, r2.c c0, d d0, r2.f f0, r2.f f1, b b0, ShapeStroke.LineCapType shapeStroke$LineCapType0, ShapeStroke.LineJoinType shapeStroke$LineJoinType0, float f2, List list0, b b1, boolean z) {
        super();
        this.a = s;
        this.b = gradientType0;
        this.c = c0;
        this.d = d0;
        this.e = f0;
        this.f = f1;
        this.g = b0;
        this.h = shapeStroke$LineCapType0;
        this.i = shapeStroke$LineJoinType0;
        this.j = f2;
        this.k = list0;
        this.l = b1;
        this.m = z;
    }

    public ShapeStroke.LineCapType getCapType() {
        return this.h;
    }

    public b getDashOffset() {
        return this.l;
    }

    public r2.f getEndPoint() {
        return this.f;
    }

    public r2.c getGradientColor() {
        return this.c;
    }

    public GradientType getGradientType() {
        return this.b;
    }

    public ShapeStroke.LineJoinType getJoinType() {
        return this.i;
    }

    public List getLineDashPattern() {
        return this.k;
    }

    public float getMiterLimit() {
        return this.j;
    }

    public String getName() {
        return this.a;
    }

    public d getOpacity() {
        return this.d;
    }

    public r2.f getStartPoint() {
        return this.e;
    }

    public b getWidth() {
        return this.g;
    }

    public boolean isHidden() {
        return this.m;
    }

    @Override  // s2.c
    public n2.d toContent(C c0, j j0, t2.c c1) {
        return new n2.j(c0, c1, this);
    }
}

