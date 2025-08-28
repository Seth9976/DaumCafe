package s2;

import android.graphics.Path.FillType;
import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.GradientType;
import n2.i;
import r2.b;
import r2.d;
import r2.f;

public final class e implements c {
    public final GradientType a;
    public final Path.FillType b;
    public final r2.c c;
    public final d d;
    public final f e;
    public final f f;
    public final String g;
    public final boolean h;

    public e(String s, GradientType gradientType0, Path.FillType path$FillType0, r2.c c0, d d0, f f0, f f1, b b0, b b1, boolean z) {
        super();
        this.a = gradientType0;
        this.b = path$FillType0;
        this.c = c0;
        this.d = d0;
        this.e = f0;
        this.f = f1;
        this.g = s;
        this.h = z;
    }

    public f getEndPoint() {
        return this.f;
    }

    public Path.FillType getFillType() {
        return this.b;
    }

    public r2.c getGradientColor() {
        return this.c;
    }

    public GradientType getGradientType() {
        return this.a;
    }

    public String getName() {
        return this.g;
    }

    public d getOpacity() {
        return this.d;
    }

    public f getStartPoint() {
        return this.e;
    }

    public boolean isHidden() {
        return this.h;
    }

    @Override  // s2.c
    public n2.d toContent(C c0, j j0, t2.c c1) {
        return new i(c0, j0, c1, this);
    }
}

