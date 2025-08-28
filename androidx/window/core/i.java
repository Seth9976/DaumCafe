package androidx.window.core;

import U7.l;
import kotlin.jvm.internal.A;

public final class i extends h {
    public final Object a;
    public final String b;
    public final SpecificationComputer.VerificationMode c;
    public final f d;

    public i(Object object0, String s, SpecificationComputer.VerificationMode specificationComputer$VerificationMode0, f f0) {
        A.checkNotNullParameter(object0, "value");
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(specificationComputer$VerificationMode0, "verificationMode");
        A.checkNotNullParameter(f0, "logger");
        super();
        this.a = object0;
        this.b = s;
        this.c = specificationComputer$VerificationMode0;
        this.d = f0;
    }

    @Override  // androidx.window.core.h
    public Object compute() {
        return this.a;
    }

    public final f getLogger() {
        return this.d;
    }

    public final String getTag() {
        return this.b;
    }

    public final Object getValue() {
        return this.a;
    }

    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return this.c;
    }

    @Override  // androidx.window.core.h
    public h require(String s, l l0) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(l0, "condition");
        return ((Boolean)l0.invoke(this.a)).booleanValue() ? this : new e(this.a, this.b, s, this.d, this.c);
    }
}

