package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.h;
import kotlin.reflect.jvm.internal.impl.types.w0;

public final class q implements p {
    public final k a;
    public final KotlinTypePreparator b;
    public final u c;

    public q(k k0, KotlinTypePreparator kotlinTypePreparator0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        A.checkNotNullParameter(kotlinTypePreparator0, "kotlinTypePreparator");
        super();
        this.a = k0;
        this.b = kotlinTypePreparator0;
        u u0 = u.createWithTypeRefiner(this.getKotlinTypeRefiner());
        A.checkNotNullExpressionValue(u0, "createWithTypeRefiner(kotlinTypeRefiner)");
        this.c = u0;
    }

    public q(k k0, KotlinTypePreparator kotlinTypePreparator0, int v, s s0) {
        if((v & 2) != 0) {
            kotlinTypePreparator0 = i.INSTANCE;
        }
        this(k0, kotlinTypePreparator0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.p
    public boolean equalTypes(L l0, L l1) {
        A.checkNotNullParameter(l0, "a");
        A.checkNotNullParameter(l1, "b");
        return this.equalTypes(a.createClassicTypeCheckerState$default(false, false, null, this.getKotlinTypePreparator(), this.getKotlinTypeRefiner(), 6, null), l0.unwrap(), l1.unwrap());
    }

    public final boolean equalTypes(w0 w00, U0 u00, U0 u01) {
        A.checkNotNullParameter(w00, "<this>");
        A.checkNotNullParameter(u00, "a");
        A.checkNotNullParameter(u01, "b");
        return h.INSTANCE.equalTypes(w00, u00, u01);
    }

    public KotlinTypePreparator getKotlinTypePreparator() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.p
    public k getKotlinTypeRefiner() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.p
    public u getOverridingUtil() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.p
    public boolean isSubtypeOf(L l0, L l1) {
        A.checkNotNullParameter(l0, "subtype");
        A.checkNotNullParameter(l1, "supertype");
        return this.isSubtypeOf(a.createClassicTypeCheckerState$default(true, false, null, this.getKotlinTypePreparator(), this.getKotlinTypeRefiner(), 6, null), l0.unwrap(), l1.unwrap());
    }

    public final boolean isSubtypeOf(w0 w00, U0 u00, U0 u01) {
        A.checkNotNullParameter(w00, "<this>");
        A.checkNotNullParameter(u00, "subType");
        A.checkNotNullParameter(u01, "superType");
        return h.isSubtypeOf$default(h.INSTANCE, w00, u00, u01, false, 8, null);
    }
}

