package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.s;

public final class h {
    public static final g Companion;
    public final NullabilityQualifier a;
    public final MutabilityQualifier b;
    public final boolean c;
    public final boolean d;
    public static final h e;

    static {
        h.Companion = new g(null);
        h.e = new h(null, null, false, false, 8, null);
    }

    public h(NullabilityQualifier nullabilityQualifier0, MutabilityQualifier mutabilityQualifier0, boolean z, boolean z1) {
        super();
        this.a = nullabilityQualifier0;
        this.b = mutabilityQualifier0;
        this.c = z;
        this.d = z1;
    }

    public h(NullabilityQualifier nullabilityQualifier0, MutabilityQualifier mutabilityQualifier0, boolean z, boolean z1, int v, s s0) {
        if((v & 8) != 0) {
            z1 = false;
        }
        this(nullabilityQualifier0, mutabilityQualifier0, z, z1);
    }

    public static final h access$getNONE$cp() {
        return h.e;
    }

    public final boolean getDefinitelyNotNull() {
        return this.c;
    }

    public final MutabilityQualifier getMutability() {
        return this.b;
    }

    public final NullabilityQualifier getNullability() {
        return this.a;
    }

    public final boolean isNullabilityQualifierForWarning() {
        return this.d;
    }
}

