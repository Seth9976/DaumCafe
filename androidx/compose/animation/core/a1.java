package androidx.compose.animation.core;

import O.h;
import O.i;
import O.l;
import O.q;
import O.r;
import O.s;
import g0.A;
import g0.B;
import g0.j;
import g0.k;
import g0.m;
import g0.u;
import g0.v;
import g0.z;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.y;
import kotlin.t;

public abstract class a1 {
    public static final l a;
    public static final Map b;

    static {
        a1.a = new l(0.5f, 0.5f, 0.5f, 0.5f);
        a1.b = G0.mapOf(new Pair[]{t.to(H0.getVectorConverter(y.INSTANCE), 1.0f), t.to(H0.getVectorConverter(A.Companion), 1.0f), t.to(H0.getVectorConverter(u.Companion), 1.0f), t.to(H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), 0.01f), t.to(H0.getVectorConverter(l.Companion), 0.5f), t.to(H0.getVectorConverter(r.Companion), 0.5f), t.to(H0.getVectorConverter(i.Companion), 0.5f), t.to(H0.getVectorConverter(j.Companion), 0.1f), t.to(H0.getVectorConverter(m.Companion), 0.1f)});
    }

    public static final float getVisibilityThreshold(g0.i i0) {
        return 0.1f;
    }

    public static final int getVisibilityThreshold(y y0) [...] // Inlined contents

    public static final long getVisibilityThreshold(h h0) {
        return O.j.Offset(0.5f, 0.5f);
    }

    public static final long getVisibilityThreshold(q q0) {
        return s.Size(0.5f, 0.5f);
    }

    public static final long getVisibilityThreshold(g0.l l0) {
        return k.DpOffset-YgX7TsA(a1.getVisibilityThreshold(j.Companion), a1.getVisibilityThreshold(j.Companion));
    }

    public static final long getVisibilityThreshold(g0.t t0) {
        return v.IntOffset(1, 1);
    }

    public static final long getVisibilityThreshold(z z0) {
        return B.IntSize(1, 1);
    }

    public static final l getVisibilityThreshold(O.k k0) {
        return a1.a;
    }

    public static final Map getVisibilityThresholdMap() {
        return a1.b;
    }
}

