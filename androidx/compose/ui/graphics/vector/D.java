package androidx.compose.ui.graphics.vector;

import W.a;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class d {
    public static final int $stable = 8;
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final c j;
    public boolean k;

    public d(String s, float f, float f1, float f2, float f3, long v, int v1, int v2, s s1) {
        this(((v2 & 1) == 0 ? s : ""), f, f1, f2, f3, ((v2 & 0x20) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v2 & 0x40) == 0 ? v1 : K.Companion.getSrcIn-0nO6VwU()), null);
    }

    @f
    public d(String s, float f, float f1, float f2, float f3, long v, int v1, s s1) {
        this(s, f, f1, f2, f3, v, v1, false, null);
    }

    public d(String s, float f, float f1, float f2, float f3, long v, int v1, boolean z, int v2, s s1) {
        this(((v2 & 1) == 0 ? s : ""), f, f1, f2, f3, ((v2 & 0x20) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v2 & 0x40) == 0 ? v1 : K.Companion.getSrcIn-0nO6VwU()), ((v2 & 0x80) == 0 ? z : false), null);
    }

    public d(String s, float f, float f1, float f2, float f3, long v, int v1, boolean z, s s1) {
        super();
        this.a = s;
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        this.f = v;
        this.g = v1;
        this.h = z;
        ArrayList arrayList0 = new ArrayList();
        this.i = arrayList0;
        c c0 = new c(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0x3FF, null);
        this.j = c0;
        g.access$push(arrayList0, c0);
    }

    public static J a(c c0) {
        return new J(c0.getName(), c0.getRotate(), c0.getPivotX(), c0.getPivotY(), c0.getScaleX(), c0.getScaleY(), c0.getTranslationX(), c0.getTranslationY(), c0.getClipPathData(), c0.getChildren());
    }

    public final d addGroup(String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0) {
        if(this.k) {
            a.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        c c0 = new c(s, f, f1, f2, f3, f4, f5, f6, list0, null, 0x200, null);
        g.access$push(this.i, c0);
        return this;
    }

    public static d addGroup$default(d d0, String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, int v, Object object0) {
        String s1 = (v & 1) == 0 ? s : "";
        float f7 = 0.0f;
        float f8 = (v & 2) == 0 ? f : 0.0f;
        float f9 = (v & 4) == 0 ? f1 : 0.0f;
        float f10 = (v & 8) == 0 ? f2 : 0.0f;
        float f11 = 1.0f;
        float f12 = (v & 16) == 0 ? f3 : 1.0f;
        if((v & 0x20) == 0) {
            f11 = f4;
        }
        float f13 = (v & 0x40) == 0 ? f5 : 0.0f;
        if((v & 0x80) == 0) {
            f7 = f6;
        }
        return (v & 0x100) == 0 ? d0.addGroup(s1, f8, f9, f10, f12, f11, f13, f7, list0) : d0.addGroup(s1, f8, f9, f10, f12, f11, f13, f7, androidx.compose.ui.graphics.vector.K.getEmptyPath());
    }

    public final d addPath-oIyEayM(List list0, int v, String s, P p0, float f, P p1, float f1, float f2, int v1, int v2, float f3, float f4, float f5, float f6) {
        if(this.k) {
            a.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((c)g.access$peek(this.i)).getChildren().add(new O(s, list0, v, p0, f, p1, f1, f2, v1, v2, f3, f4, f5, f6, null));
        return this;
    }

    public static d addPath-oIyEayM$default(d d0, List list0, int v, String s, P p0, float f, P p1, float f1, float f2, int v1, int v2, float f3, float f4, float f5, float f6, int v3, Object object0) {
        int v4 = (v3 & 2) == 0 ? v : androidx.compose.ui.graphics.vector.K.getDefaultFillType();
        P p2 = null;
        float f7 = 1.0f;
        if((v3 & 0x20) == 0) {
            p2 = p1;
        }
        float f8 = 0.0f;
        int v5 = (v3 & 0x100) == 0 ? v1 : androidx.compose.ui.graphics.vector.K.getDefaultStrokeLineCap();
        int v6 = (v3 & 0x200) == 0 ? v2 : androidx.compose.ui.graphics.vector.K.getDefaultStrokeLineJoin();
        if((v3 & 0x1000) == 0) {
            f7 = f5;
        }
        if((v3 & 0x2000) == 0) {
            f8 = f6;
        }
        return d0.addPath-oIyEayM(list0, v4, ((v3 & 4) == 0 ? s : ""), ((v3 & 8) == 0 ? p0 : null), ((v3 & 16) == 0 ? f : 1.0f), p2, ((v3 & 0x40) == 0 ? f1 : 1.0f), ((v3 & 0x80) == 0 ? f2 : 0.0f), v5, v6, ((v3 & 0x400) == 0 ? f3 : 4.0f), ((v3 & 0x800) == 0 ? f4 : 0.0f), f7, f8);
    }

    public final androidx.compose.ui.graphics.vector.f build() {
        if(this.k) {
            a.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while(this.i.size() > 1) {
            this.clearGroup();
        }
        J j0 = d.a(this.j);
        androidx.compose.ui.graphics.vector.f f0 = new androidx.compose.ui.graphics.vector.f(this.a, this.b, this.c, this.d, this.e, j0, this.f, this.g, this.h, 0, 0x200, null);
        this.k = true;
        return f0;
    }

    public final d clearGroup() {
        if(this.k) {
            a.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        c c0 = (c)g.access$pop(this.i);
        ((c)g.access$peek(this.i)).getChildren().add(d.a(c0));
        return this;
    }
}

