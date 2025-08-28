package t2;

import androidx.compose.animation.j0;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import com.airbnb.lottie.model.layer.Layer.MatteType;
import java.util.List;
import java.util.Locale;
import r2.b;
import r2.k;
import r2.n;
import s2.a;

public final class g {
    public final List a;
    public final j b;
    public final String c;
    public final long d;
    public final Layer.LayerType e;
    public final long f;
    public final String g;
    public final List h;
    public final n i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final r2.j q;
    public final k r;
    public final b s;
    public final List t;
    public final Layer.MatteType u;
    public final boolean v;
    public final a w;
    public final v2.j x;
    public final LBlendMode y;

    public g(List list0, j j0, String s, long v, Layer.LayerType layer$LayerType0, long v1, String s1, List list1, n n0, int v2, int v3, int v4, float f, float f1, float f2, float f3, r2.j j1, k k0, List list2, Layer.MatteType layer$MatteType0, b b0, boolean z, a a0, v2.j j2, LBlendMode lBlendMode0) {
        super();
        this.a = list0;
        this.b = j0;
        this.c = s;
        this.d = v;
        this.e = layer$LayerType0;
        this.f = v1;
        this.g = s1;
        this.h = list1;
        this.i = n0;
        this.j = v2;
        this.k = v3;
        this.l = v4;
        this.m = f;
        this.n = f1;
        this.o = f2;
        this.p = f3;
        this.q = j1;
        this.r = k0;
        this.t = list2;
        this.u = layer$MatteType0;
        this.s = b0;
        this.v = z;
        this.w = a0;
        this.x = j2;
        this.y = lBlendMode0;
    }

    public LBlendMode getBlendMode() {
        return this.y;
    }

    public a getBlurEffect() {
        return this.w;
    }

    public v2.j getDropShadowEffect() {
        return this.x;
    }

    public long getId() {
        return this.d;
    }

    public Layer.LayerType getLayerType() {
        return this.e;
    }

    public String getName() {
        return this.c;
    }

    public String getRefId() {
        return this.g;
    }

    public boolean isHidden() {
        return this.v;
    }

    @Override
    public String toString() {
        return this.toString("");
    }

    public String toString(String s) {
        StringBuilder stringBuilder0 = j0.s(s);
        stringBuilder0.append(this.getName());
        stringBuilder0.append("\n");
        j j0 = this.b;
        g g0 = j0.layerModelForId(this.f);
        if(g0 != null) {
            stringBuilder0.append("\t\tParents: ");
            stringBuilder0.append(g0.getName());
            for(g g1 = j0.layerModelForId(g0.f); g1 != null; g1 = j0.layerModelForId(g1.f)) {
                stringBuilder0.append("->");
                stringBuilder0.append(g1.getName());
            }
            stringBuilder0.append(s);
            stringBuilder0.append("\n");
        }
        List list0 = this.h;
        if(!list0.isEmpty()) {
            stringBuilder0.append(s);
            stringBuilder0.append("\tMasks: ");
            stringBuilder0.append(list0.size());
            stringBuilder0.append("\n");
        }
        int v = this.j;
        if(v != 0) {
            int v1 = this.k;
            if(v1 != 0) {
                stringBuilder0.append(s);
                stringBuilder0.append("\tBackground: ");
                stringBuilder0.append(String.format(Locale.US, "%dx%d %X\n", v, v1, this.l));
            }
        }
        List list1 = this.a;
        if(!list1.isEmpty()) {
            stringBuilder0.append(s);
            stringBuilder0.append("\tShapes:\n");
            for(Object object0: list1) {
                stringBuilder0.append(s);
                stringBuilder0.append("\t\t");
                stringBuilder0.append(object0);
                stringBuilder0.append("\n");
            }
        }
        return stringBuilder0.toString();
    }
}

