package androidx.window.core;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final h startSpecification(Object object0, String s, SpecificationComputer.VerificationMode specificationComputer$VerificationMode0, f f0) {
        A.checkNotNullParameter(object0, "<this>");
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(specificationComputer$VerificationMode0, "verificationMode");
        A.checkNotNullParameter(f0, "logger");
        return new i(object0, s, specificationComputer$VerificationMode0, f0);
    }

    public static h startSpecification$default(g g0, Object object0, String s, SpecificationComputer.VerificationMode specificationComputer$VerificationMode0, f f0, int v, Object object1) {
        if((v & 2) != 0) {
            specificationComputer$VerificationMode0 = c.INSTANCE.getVerificationMode();
        }
        if((v & 4) != 0) {
            f0 = a.INSTANCE;
        }
        return g0.startSpecification(object0, s, specificationComputer$VerificationMode0, f0);
    }
}

