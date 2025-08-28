package kotlinx.serialization.json;

import kotlin.jvm.internal.s;

public final class i {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final A m;
    public final boolean n;
    public final boolean o;
    public ClassDiscriminatorMode p;

    public i() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, null, 0xFFFF, null);
    }

    public i(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, String s, boolean z6, boolean z7, String s1, boolean z8, boolean z9, A a0, boolean z10, boolean z11, ClassDiscriminatorMode classDiscriminatorMode0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "prettyPrintIndent");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "classDiscriminator");
        kotlin.jvm.internal.A.checkNotNullParameter(classDiscriminatorMode0, "classDiscriminatorMode");
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = s;
        this.h = z6;
        this.i = z7;
        this.j = s1;
        this.k = z8;
        this.l = z9;
        this.m = a0;
        this.n = z10;
        this.o = z11;
        this.p = classDiscriminatorMode0;
    }

    public i(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, String s, boolean z6, boolean z7, String s1, boolean z8, boolean z9, A a0, boolean z10, boolean z11, ClassDiscriminatorMode classDiscriminatorMode0, int v, s s2) {
        this(((v & 1) == 0 ? z : false), ((v & 2) == 0 ? z1 : false), ((v & 4) == 0 ? z2 : false), ((v & 8) == 0 ? z3 : false), ((v & 16) == 0 ? z4 : false), ((v & 0x20) == 0 ? z5 : true), ((v & 0x40) == 0 ? s : "    "), ((v & 0x80) == 0 ? z6 : false), ((v & 0x100) == 0 ? z7 : false), ((v & 0x200) == 0 ? s1 : "type"), ((v & 0x400) == 0 ? z8 : false), ((v & 0x800) == 0 ? z9 : true), ((v & 0x1000) == 0 ? a0 : null), ((v & 0x2000) == 0 ? z10 : false), ((v & 0x4000) == 0 ? z11 : false), ((v & 0x8000) == 0 ? classDiscriminatorMode0 : ClassDiscriminatorMode.POLYMORPHIC));
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.k;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.d;
    }

    public final boolean getAllowTrailingComma() {
        return this.o;
    }

    public static void getAllowTrailingComma$annotations() {
    }

    public final String getClassDiscriminator() {
        return this.j;
    }

    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.p;
    }

    public static void getClassDiscriminatorMode$annotations() {
    }

    public final boolean getCoerceInputValues() {
        return this.h;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.n;
    }

    public static void getDecodeEnumsCaseInsensitive$annotations() {
    }

    public final boolean getEncodeDefaults() {
        return this.a;
    }

    public final boolean getExplicitNulls() {
        return this.f;
    }

    public static void getExplicitNulls$annotations() {
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.b;
    }

    public final A getNamingStrategy() {
        return this.m;
    }

    public static void getNamingStrategy$annotations() {
    }

    public final boolean getPrettyPrint() {
        return this.e;
    }

    public final String getPrettyPrintIndent() {
        return this.g;
    }

    public static void getPrettyPrintIndent$annotations() {
    }

    public final boolean getUseAlternativeNames() {
        return this.l;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.i;
    }

    public final boolean isLenient() {
        return this.c;
    }

    public final void setClassDiscriminatorMode(ClassDiscriminatorMode classDiscriminatorMode0) {
        kotlin.jvm.internal.A.checkNotNullParameter(classDiscriminatorMode0, "<set-?>");
        this.p = classDiscriminatorMode0;
    }

    @Override
    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.a + ", ignoreUnknownKeys=" + this.b + ", isLenient=" + this.c + ", allowStructuredMapKeys=" + this.d + ", prettyPrint=" + this.e + ", explicitNulls=" + this.f + ", prettyPrintIndent=\'" + this.g + "\', coerceInputValues=" + this.h + ", useArrayPolymorphism=" + this.i + ", classDiscriminator=\'" + this.j + "\', allowSpecialFloatingPointValues=" + this.k + ", useAlternativeNames=" + this.l + ", namingStrategy=" + this.m + ", decodeEnumsCaseInsensitive=" + this.n + ", allowTrailingComma=" + this.o + ", classDiscriminatorMode=" + this.p + ')';
    }
}

