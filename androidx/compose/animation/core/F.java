package androidx.compose.animation.core;

import U7.l;

public abstract class f {
    public static final m access$convert(F0 f00, Object object0) {
        return object0 == null ? null : ((m)((G0)f00).getConvertToVector().invoke(object0));
    }

    public static final e delayed(e e0, long v) {
        return new m0(e0, v);
    }

    @kotlin.f
    public static final N infiniteRepeatable(C c0, RepeatMode repeatMode0) {
        return new N(c0, repeatMode0, o0.constructor-impl$default(0, 0, 2, null), null);
    }

    public static N infiniteRepeatable$default(C c0, RepeatMode repeatMode0, int v, Object object0) {
        if((v & 2) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        return f.infiniteRepeatable(c0, repeatMode0);
    }

    public static final N infiniteRepeatable-9IiC70o(C c0, RepeatMode repeatMode0, long v) {
        return new N(c0, repeatMode0, v, null);
    }

    public static N infiniteRepeatable-9IiC70o$default(C c0, RepeatMode repeatMode0, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        if((v1 & 4) != 0) {
            v = o0.constructor-impl$default(0, 0, 2, null);
        }
        return f.infiniteRepeatable-9IiC70o(c0, repeatMode0, v);
    }

    public static final V keyframes(l l0) {
        U u0 = new U();
        l0.invoke(u0);
        return new V(u0);
    }

    public static final Y keyframesWithSpline(float f, l l0) {
        X x0 = new X();
        l0.invoke(x0);
        return new Y(x0, f);
    }

    public static final Y keyframesWithSpline(l l0) {
        X x0 = new X();
        l0.invoke(x0);
        return new Y(x0);
    }

    @kotlin.f
    public static final e0 repeatable(int v, C c0, RepeatMode repeatMode0) {
        return new e0(v, c0, repeatMode0, o0.constructor-impl$default(0, 0, 2, null), null);
    }

    public static e0 repeatable$default(int v, C c0, RepeatMode repeatMode0, int v1, Object object0) {
        if((v1 & 4) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        return f.repeatable(v, c0, repeatMode0);
    }

    public static final e0 repeatable-91I0pcU(int v, C c0, RepeatMode repeatMode0, long v1) {
        return new e0(v, c0, repeatMode0, v1, null);
    }

    public static e0 repeatable-91I0pcU$default(int v, C c0, RepeatMode repeatMode0, long v1, int v2, Object object0) {
        if((v2 & 4) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        if((v2 & 8) != 0) {
            v1 = o0.constructor-impl$default(0, 0, 2, null);
        }
        return f.repeatable-91I0pcU(v, c0, repeatMode0, v1);
    }

    public static final h0 snap(int v) {
        return new h0(v);
    }

    public static h0 snap$default(int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        return f.snap(v);
    }

    public static final l0 spring(float f, float f1, Object object0) {
        return new l0(f, f1, object0);
    }

    public static l0 spring$default(float f, float f1, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        if((v & 2) != 0) {
            f1 = 1500.0f;
        }
        if((v & 4) != 0) {
            object0 = null;
        }
        return f.spring(f, f1, object0);
    }

    public static final E0 tween(int v, int v1, D d0) {
        return new E0(v, v1, d0);
    }

    public static E0 tween$default(int v, int v1, D d0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 300;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            d0 = G.getFastOutSlowInEasing();
        }
        return f.tween(v, v1, d0);
    }
}

