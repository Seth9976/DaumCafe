package kotlinx.serialization.json;

import kotlinx.serialization.modules.f;

public final class g {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;
    public boolean i;
    public String j;
    public ClassDiscriminatorMode k;
    public boolean l;
    public boolean m;
    public A n;
    public boolean o;
    public boolean p;
    public f q;

    public g(b b0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "json");
        super();
        this.a = b0.getConfiguration().getEncodeDefaults();
        this.b = b0.getConfiguration().getExplicitNulls();
        this.c = b0.getConfiguration().getIgnoreUnknownKeys();
        this.d = b0.getConfiguration().isLenient();
        this.e = b0.getConfiguration().getAllowStructuredMapKeys();
        this.f = b0.getConfiguration().getPrettyPrint();
        this.g = b0.getConfiguration().getPrettyPrintIndent();
        this.h = b0.getConfiguration().getCoerceInputValues();
        this.i = b0.getConfiguration().getUseArrayPolymorphism();
        this.j = b0.getConfiguration().getClassDiscriminator();
        this.k = b0.getConfiguration().getClassDiscriminatorMode();
        this.l = b0.getConfiguration().getAllowSpecialFloatingPointValues();
        this.m = b0.getConfiguration().getUseAlternativeNames();
        this.n = b0.getConfiguration().getNamingStrategy();
        this.o = b0.getConfiguration().getDecodeEnumsCaseInsensitive();
        this.p = b0.getConfiguration().getAllowTrailingComma();
        this.q = b0.getSerializersModule();
    }

    public final i build$kotlinx_serialization_json() {
        if(this.i) {
            if(!kotlin.jvm.internal.A.areEqual(this.j, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if(this.k != ClassDiscriminatorMode.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if(!this.f) {
            if(!kotlin.jvm.internal.A.areEqual(this.g, "    ")) {
                throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
            }
        }
        else if(!kotlin.jvm.internal.A.areEqual(this.g, "    ")) {
            String s = this.g;
            int v = 0;
            while(v < s.length()) {
                switch(s.charAt(v)) {
                    case 9: 
                    case 10: 
                    case 13: 
                    case 0x20: {
                        ++v;
                        continue;
                    }
                    default: {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.g).toString());
                    }
                }
            }
        }
        return new i(this.a, this.c, this.d, this.e, this.f, this.b, this.g, this.h, this.i, this.j, this.l, this.m, this.n, this.o, this.p, this.k);
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.l;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.e;
    }

    public final boolean getAllowTrailingComma() {
        return this.p;
    }

    public static void getAllowTrailingComma$annotations() {
    }

    public final String getClassDiscriminator() {
        return this.j;
    }

    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.k;
    }

    public final boolean getCoerceInputValues() {
        return this.h;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.o;
    }

    public static void getDecodeEnumsCaseInsensitive$annotations() {
    }

    public final boolean getEncodeDefaults() {
        return this.a;
    }

    public final boolean getExplicitNulls() {
        return this.b;
    }

    public static void getExplicitNulls$annotations() {
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.c;
    }

    public final A getNamingStrategy() {
        return this.n;
    }

    public static void getNamingStrategy$annotations() {
    }

    public final boolean getPrettyPrint() {
        return this.f;
    }

    public final String getPrettyPrintIndent() {
        return this.g;
    }

    public static void getPrettyPrintIndent$annotations() {
    }

    public final f getSerializersModule() {
        return this.q;
    }

    public final boolean getUseAlternativeNames() {
        return this.m;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.i;
    }

    public final boolean isLenient() {
        return this.d;
    }

    public final void setAllowSpecialFloatingPointValues(boolean z) {
        this.l = z;
    }

    public final void setAllowStructuredMapKeys(boolean z) {
        this.e = z;
    }

    public final void setAllowTrailingComma(boolean z) {
        this.p = z;
    }

    public final void setClassDiscriminator(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "<set-?>");
        this.j = s;
    }

    public final void setClassDiscriminatorMode(ClassDiscriminatorMode classDiscriminatorMode0) {
        kotlin.jvm.internal.A.checkNotNullParameter(classDiscriminatorMode0, "<set-?>");
        this.k = classDiscriminatorMode0;
    }

    public final void setCoerceInputValues(boolean z) {
        this.h = z;
    }

    public final void setDecodeEnumsCaseInsensitive(boolean z) {
        this.o = z;
    }

    public final void setEncodeDefaults(boolean z) {
        this.a = z;
    }

    public final void setExplicitNulls(boolean z) {
        this.b = z;
    }

    public final void setIgnoreUnknownKeys(boolean z) {
        this.c = z;
    }

    public final void setLenient(boolean z) {
        this.d = z;
    }

    public final void setNamingStrategy(A a0) {
        this.n = a0;
    }

    public final void setPrettyPrint(boolean z) {
        this.f = z;
    }

    public final void setPrettyPrintIndent(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "<set-?>");
        this.g = s;
    }

    public final void setSerializersModule(f f0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<set-?>");
        this.q = f0;
    }

    public final void setUseAlternativeNames(boolean z) {
        this.m = z;
    }

    public final void setUseArrayPolymorphism(boolean z) {
        this.i = z;
    }
}

