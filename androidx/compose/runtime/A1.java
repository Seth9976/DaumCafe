package androidx.compose.runtime;

import U7.l;
import kotlin.KotlinNothingValueException;

public final class a1 {
    public static final int $stable = 8;
    public final B a;
    public final boolean b;
    public final M1 c;
    public final D0 d;
    public final l e;
    public final boolean f;
    public final Object g;
    public boolean h;

    public a1(B b0, Object object0, boolean z, M1 m10, D0 d00, l l0, boolean z1) {
        super();
        this.a = b0;
        this.b = z;
        this.c = m10;
        this.d = d00;
        this.e = l0;
        this.f = z1;
        this.g = object0;
        this.h = true;
    }

    public final boolean getCanOverride() {
        return this.h;
    }

    public final B getCompositionLocal() {
        return this.a;
    }

    public final l getCompute$runtime_release() {
        return this.e;
    }

    public final Object getEffectiveValue$runtime_release() {
        if(this.b) {
            return null;
        }
        D0 d00 = this.d;
        if(d00 != null) {
            return d00.getValue();
        }
        Object object0 = this.g;
        if(object0 != null) {
            return object0;
        }
        t.composeRuntimeError("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public static void getEffectiveValue$runtime_release$annotations() {
    }

    public final M1 getMutationPolicy$runtime_release() {
        return this.c;
    }

    public final D0 getState$runtime_release() {
        return this.d;
    }

    public final Object getValue() {
        return this.g;
    }

    public static void getValue$annotations() {
    }

    public final a1 ifNotAlreadyProvided$runtime_release() {
        this.h = false;
        return this;
    }

    public final boolean isDynamic$runtime_release() {
        return this.f;
    }

    // 去混淆评级： 低(20)
    public final boolean isStatic$runtime_release() {
        return (this.b || this.getValue() != null) && !this.f;
    }
}

