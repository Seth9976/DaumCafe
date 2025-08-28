package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.w0;
import x8.g;

public final class v extends w0 {
    public final w j;

    public v(boolean z, boolean z1, w w0, KotlinTypePreparator kotlinTypePreparator0, k k0) {
        this.j = w0;
        super(z, z1, true, w0, kotlinTypePreparator0, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.w0
    public boolean customIsSubtypeOf(g g0, g g1) {
        A.checkNotNullParameter(g0, "subType");
        A.checkNotNullParameter(g1, "superType");
        if(!(g0 instanceof L) || !(g1 instanceof L)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return ((Boolean)w.access$getCustomSubtype$p(this.j).invoke(g0, g1)).booleanValue();
    }
}

