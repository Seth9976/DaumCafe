package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class g0 {
    public static final g0 CLASS_DECLARATION;
    public static final e0 Companion;
    public static final g0 DEFAULT;
    public static final g0 DEFAULT_UAST;
    public static final g0 GENERIC_ARGUMENT;
    public static final g0 GENERIC_ARGUMENT_UAST;
    public static final g0 RETURN_TYPE_BOXED;
    public static final g0 SUPER_TYPE;
    public static final g0 SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    public static final g0 VALUE_FOR_ANNOTATION;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final g0 f;
    public final boolean g;
    public final g0 h;
    public final g0 i;
    public final boolean j;

    static {
        g0.Companion = new e0(null);
        g0 g00 = new g0(false, false, false, false, false, null, false, null, null, false, 0x3FF, null);
        g0.GENERIC_ARGUMENT = g00;
        g0 g01 = new g0(false, false, false, false, false, null, false, null, null, true, 0x1FF, null);
        g0.GENERIC_ARGUMENT_UAST = g01;
        g0.RETURN_TYPE_BOXED = new g0(false, true, false, false, false, null, false, null, null, false, 0x3FD, null);
        g0.DEFAULT = new g0(false, false, false, false, false, g00, false, null, null, false, 988, null);
        g0.DEFAULT_UAST = new g0(false, false, false, false, false, g01, false, null, null, true, 476, null);
        g0.CLASS_DECLARATION = new g0(false, true, false, false, false, g00, false, null, null, false, 988, null);
        g0.SUPER_TYPE = new g0(false, false, false, true, false, g00, false, null, null, false, 983, null);
        g0.SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new g0(false, false, false, true, false, g00, false, null, null, false, 919, null);
        g0.VALUE_FOR_ANNOTATION = new g0(false, false, true, false, false, g00, false, null, null, false, 984, null);
    }

    public g0() {
        this(false, false, false, false, false, null, false, null, null, false, 0x3FF, null);
    }

    public g0(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, g0 g00, boolean z5, g0 g01, g0 g02, boolean z6) {
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = g00;
        this.g = z5;
        this.h = g01;
        this.i = g02;
        this.j = z6;
    }

    public g0(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, g0 g00, boolean z5, g0 g01, g0 g02, boolean z6, int v, s s0) {
        boolean z7 = true;
        boolean z8 = false;
        g0 g03 = (v & 0x20) == 0 ? g00 : null;
        if((v & 0x40) == 0) {
            z7 = z5;
        }
        if((v & 0x200) == 0) {
            z8 = z6;
        }
        this(((v & 1) == 0 ? z : true), ((v & 2) == 0 ? z1 : true), ((v & 4) == 0 ? z2 : false), ((v & 8) == 0 ? z3 : false), ((v & 16) == 0 ? z4 : false), g03, z7, ((v & 0x80) == 0 ? g01 : g03), ((v & 0x100) == 0 ? g02 : g03), z8);
    }

    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.g;
    }

    public final boolean getMapTypeAliases() {
        return this.j;
    }

    public final boolean getNeedInlineClassWrapping() {
        return this.b;
    }

    public final boolean getNeedPrimitiveBoxing() {
        return this.a;
    }

    public final boolean isForAnnotationParameter() {
        return this.c;
    }

    public final g0 toGenericArgumentMode(Variance variance0, boolean z) {
        A.checkNotNullParameter(variance0, "effectiveVariance");
        if(!z || !this.c) {
            switch(f0.$EnumSwitchMapping$0[variance0.ordinal()]) {
                case 1: {
                    return this.h == null ? this : this.h;
                }
                case 2: {
                    return this.i == null ? this : this.i;
                }
                default: {
                    return this.f == null ? this : this.f;
                }
            }
        }
        return this;
    }

    public final g0 wrapInlineClassesMode() {
        return new g0(this.a, true, this.c, this.d, this.e, this.f, this.g, this.h, this.i, false, 0x200, null);
    }
}

