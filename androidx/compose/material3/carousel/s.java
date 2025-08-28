package androidx.compose.material3.carousel;

import U7.l;
import i0.b;
import java.util.ArrayList;

public abstract class s {
    public static final r emptyKeylineList() {
        return r.Companion.getEmpty();
    }

    public static final r keylineListOf(float f, float f1, int v, float f2, l l0) {
        v v1 = new v();
        l0.invoke(v1);
        return v1.createWithPivot(f, f1, v, f2);
    }

    public static final r keylineListOf-WNYm7Xg(float f, float f1, int v, l l0) {
        v v1 = new v();
        l0.invoke(v1);
        return v1.createWithAlignment-waks0t8(f, f1, v);
    }

    public static final p lerp(p p0, p p1, float f) {
        float f1 = b.lerp(p0.getSize(), p1.getSize(), f);
        float f2 = f * p1.getOffset() + (1.0f - f) * p0.getOffset();
        float f3 = f * p1.getUnadjustedOffset() + (1.0f - f) * p0.getUnadjustedOffset();
        int v = Float.compare(f, 0.5f);
        boolean z = v >= 0 ? p1.isFocal() : p0.isFocal();
        boolean z1 = v >= 0 ? p1.isAnchor() : p0.isAnchor();
        return v >= 0 ? new p(f1, f2, f3, z, z1, p1.isPivot(), f * p1.getCutoff() + (1.0f - f) * p0.getCutoff()) : new p(f1, f2, f3, z, z1, p0.isPivot(), f * p1.getCutoff() + (1.0f - f) * p0.getCutoff());
    }

    public static final r lerp(r r0, r r1, float f) {
        ArrayList arrayList0 = new ArrayList(r0.size());
        int v = r0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(s.lerp(((p)r0.get(v1)), r1.get(v1), f));
        }
        return new r(arrayList0);
    }
}

